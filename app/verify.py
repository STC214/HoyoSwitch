"""Run all offline regressions, Java tests, resource compilation and syntax checks."""

import ast
import os
import shutil
import subprocess
import sys
import tempfile
import xml.etree.ElementTree as ET
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SDK = Path(os.environ.get('ANDROID_SDK_ROOT') or os.environ.get('ANDROID_HOME')
           or r'F:\Android\Sdk')


def run(*args):
    print('+ ' + ' '.join(map(str, args)), flush=True)
    subprocess.run([str(arg) for arg in args], cwd=ROOT, check=True)


def main():
    aapt = SDK / 'build-tools' / '36.0.0' / 'aapt2.exe'
    android = SDK / 'platforms' / 'android-36' / 'android.jar'
    with tempfile.TemporaryDirectory(prefix='hoyoswitch-verify-') as temporary:
        work = Path(temporary)
        resources = work / 'res'
        shutil.copytree(ROOT / 'app' / 'res', resources)
        images = resources / 'drawable-nodpi'
        images.mkdir(exist_ok=True)
        for source, target in (
            ('0i.png', 'app_icon.png'),
            ('QRcode/mm_reward_qrcode_1794446017527.png', 'donation_wechat.png'),
            ('QRcode/1794446392439.jpg', 'donation_alipay.jpg'),
        ):
            shutil.copyfile(ROOT / source, images / target)
        generated = work / 'gen'
        generated.mkdir()
        run(aapt, 'compile', '--no-crunch', '--dir', resources, '-o', work / 'res.zip')
        run(aapt, 'link', '-I', android, '--manifest', ROOT / 'app' / 'AndroidManifest.xml',
            '--java', generated, '-o', work / 'resources.apk', work / 'res.zip')
        tests = sorted((ROOT / 'app' / 'tests').glob('*Test.java'))
        if not tests:
            raise RuntimeError('No Java regression tests discovered')
        run('javac', '--release', '8', '-encoding', 'UTF-8', '-Xlint:-options',
            '-classpath', android, '-d', work / 'classes',
            *sorted((ROOT / 'app' / 'src').rglob('*.java')),
            *generated.rglob('R.java'), *tests)
        classpath = os.pathsep.join(map(str, (work / 'classes', android)))
        password_dir = work / 'password-test'
        password_dir.mkdir()
        for test in tests:
            extra = [password_dir] if test.stem == 'LocalPasswordCryptoTest' else []
            run('java', '-cp', classpath, 'dev.hoyoswitch.app.' + test.stem, *extra)
        print(f'Java regression groups: {len(tests)} PASS', flush=True)
    for directory, pattern in (
        ('app', 'test_*.py'), ('tools/starrail', 'test_*.py'),
        ('tools', 'test_ui_tab_smoke.py'), ('prototype', 'test_*.py'),
    ):
        run(sys.executable, '-B', '-m', 'unittest', 'discover', '-s', directory, '-p', pattern)
    paths = subprocess.check_output(
        ['git', 'ls-files', '-z', '--cached', '--others', '--exclude-standard'],
        cwd=ROOT).decode('utf-8').split('\0')
    for name in paths:
        path = ROOT / name
        if name.endswith('.py'):
            ast.parse(path.read_text(encoding='utf-8-sig'), filename=name)
        elif name.endswith('.xml'):
            ET.parse(path)
    run('git', 'diff', '--check')
    print('Offline verification: PASS (no real game data was read or written)', flush=True)


if __name__ == '__main__':
    main()
