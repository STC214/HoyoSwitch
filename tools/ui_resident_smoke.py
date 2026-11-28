"""Check resident tabs and restart/rotation without touching account actions."""

import argparse
import json
import re
import shlex
import time
from pathlib import Path

from ui_tab_smoke import PACKAGE, TABS, adb, tree


def timing_lines():
    # Timestamped identities survive log-buffer eviction; list length is not a cursor.
    return [line for line in adb('logcat', '-d', '-v', 'epoch', '-s', 'HoyoUiTiming').decode(
        'utf-8', errors='replace').splitlines() if 'frame_callback_ms=' in line]


def root(command):
    return adb('shell', 'su -c ' + shlex.quote(command))


def selected_page():
    nodes = tree()
    selected = [n.get('text') for n in nodes.iter('node') if n.get('package') == PACKAGE
                and n.get('class') == 'android.widget.Button' and n.get('text') in TABS
                and n.get('selected') == 'true']
    if len(selected) != 1:
        raise RuntimeError('Invalid selected tab state')
    return selected[0], sum(n.get('text') == '账号与密码' for n in nodes.iter('node'))


def tap_tab(label):
    nodes = [n for n in tree().iter('node') if n.get('package') == PACKAGE
             and n.get('class') == 'android.widget.Button' and n.get('text') == label]
    if len(nodes) != 1:
        raise RuntimeError('Cannot identify a unique tab')
    rect = list(map(int, re.findall(r'\d+', nodes[0].get('bounds', ''))))
    if len(rect) != 4:
        raise RuntimeError('Invalid input coordinates')
    root(f'input tap {(rect[0] + rect[2]) // 2} {(rect[1] + rect[3]) // 2}')


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--output', type=Path, required=True)
    args = parser.parse_args()
    result = {'switches': []}
    counters = {}
    for label in TABS * 2:
        if selected_page()[0] == label:
            continue
        old = timing_lines()
        tap_tab(label)
        time.sleep(.3)
        actual, count = selected_page()
        if actual != label:
            raise RuntimeError('Resident tab selection mismatch')
        messages = [line for line in timing_lines() if line not in set(old)]
        found = [re.search(r'tab=(\S+) phase=page cards=(\d+) frame_callback_ms=(\d+) '
                           r'views=(\d+) binds=(\d+) pages=3', s) for s in messages]
        found = [m for m in found if m]
        if not found:
            raise RuntimeError('No resident-page frame event')
        event = found[-1]
        values = event.groups()
        expected_package = ('com.miHoYo.Yuanshen', 'com.miHoYo.hkrpg', 'com.miHoYo.Nap')[TABS.index(label)]
        if values[0] != expected_package or int(values[1]) != count:
            raise RuntimeError('Frame event belongs to a different page')
        pair = tuple(map(int, values[3:]))
        if label in counters and counters[label] != pair:
            raise RuntimeError('Switching tabs created or rebound a card')
        counters[label] = pair
        result['switches'].append({'tab': label, 'visible_cards': count,
                                   'frame_callback_ms': int(values[2]),
                                   'created_views': pair[0], 'bind_updates': pair[1]})
    before = selected_page()
    root(f'am force-stop {PACKAGE}')
    started = root(f'am start -W -n {PACKAGE}/.MainActivity')
    if b'Status: ok' not in started:
        raise RuntimeError('Restart failed')
    time.sleep(1.5)
    if selected_page() != before:
        raise RuntimeError('Restart lost selected page or card count')
    result['restart_restored'] = True
    old_auto = adb('shell', 'settings', 'get', 'system', 'accelerometer_rotation').decode().strip()
    old_rotation = adb('shell', 'settings', 'get', 'system', 'user_rotation').decode().strip()
    try:
        root('settings put system accelerometer_rotation 0')
        root('settings put system user_rotation 1')
        time.sleep(1.5)
        if selected_page() != before:
            raise RuntimeError('Rotation lost page data')
        target = next(label for label in TABS if label != before[0])
        tap_tab(target)
        time.sleep(.3)
        if selected_page()[0] != target:
            raise RuntimeError('Landscape tab selection failed')
        result['landscape_passed'] = True
    finally:
        for key, original in (('user_rotation', old_rotation), ('accelerometer_rotation', old_auto)):
            command = f'settings delete system {key}' if original == 'null' else (
                f'settings put system {key} {int(original)}')
            root(command)
    time.sleep(1)
    tap_tab(before[0])
    result['orientation_restored'] = True
    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_text(json.dumps(result, ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps(result, ensure_ascii=True))


if __name__ == '__main__':
    main()
