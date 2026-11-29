# 项目进度与续接记录

文档同步日期：2026-11-29（Asia/Shanghai）。2026-11-18 起的快照、三方对比和各轮记录继续保留，不重复采集。项目文档放入 `docs/`，根目录保留 `README.md` 和 `AGENTS.md`。

**交接入口**：当前实现与后续安排见 [README](../README.md) 和 [App 说明](app/账号切换App原型.md)；各游戏点位报告保留对应版本的实测证据，下方各轮记录按发生时间保留。

## 发布与待发布状态

- **v2.0.2：** [发布页](https://github.com/STC214/HoyoSwitch/releases/tag/v2.0.2)（versionCode 71）。操作行随各游戏页面滚动，保留常驻页面与卡片复用；新增操作行高度下的滚动锚点回归。连续两轮全量审查无新发现，每轮 68 项 Python、14 组 Java 通过；[详细记录](reviews/2026-11-29-v2.0.2-全量审查与发布.md)。
- **v2.0.1：** [发布页](https://github.com/STC214/HoyoSwitch/releases/tag/v2.0.1)（versionCode 70）。修复成功提示遗漏、单张损坏清单阻断整栏、拖动取消后补绘丢失、主线程等待快照锁，以及滚动恢复早于布局。新增完整离线验证入口 `python -B app/verify.py`；全量审查及验证边界见 [本轮记录](reviews/2026-11-29-全量审查与修复.md)。
- **v2.0.0：** [发布页](https://github.com/STC214/HoyoSwitch/releases/tag/v2.0.0)（versionCode 69）。三个常驻游戏页面，启动预载、稳定卡片视图与增量绑定、各页排序和滚动隔离、展示缓存原子保存；启动检查不隐式恢复游戏文件。流程及验证边界见 [实施记录](app/常驻分栏与启动恢复实施方案.md) 和 App 发布记录。
- **v1.8.2：** [发布页](https://github.com/STC214/HoyoSwitch/releases/tag/v1.8.2)（versionCode 68）。全源码复审取消原排除项，修复快照清单文件白名单/重复项检查、自动合并的密码备注继承与落盘失败保护，并修复测试假阳性和临时 UI 文件清理。修复后同一份代码连续两轮检查无新发现，每轮 68 项 Python 测试与 11 组 Java 回归通过；真实游戏切换/恢复不在手机上主动执行，详见 App 发布记录。
- **v1.8.1：** [发布页](https://github.com/STC214/HoyoSwitch/releases/tag/v1.8.1)（versionCode 67）。分栏只读预览、版本及界面可读性缓存、快速请求合并和过期结果拦截；卡片元数据局部更新，内容未变时复用视图。优化代码在手机 `54084396` 上完成 9 次分栏切换及快速切换验证：预览帧回调 10–21 ms，完整检查 509–964 ms。原神无卡片，另两款各 1 张卡；不是大量卡片测试，也不是显示面板延迟测试。详细边界见 App 发布记录，未重新测试游戏抓取、覆盖和恢复。
- **v1.7.5：** [正式发布页](https://github.com/STC214/HoyoSwitch/releases/tag/v1.7.5)（versionCode 65）。失效快照可保留卡片就地更新（名称/备注/账号密码/顺序不变，确认后用当前登录状态覆盖）；固定排序下新卡追加到最底部；切换确认框在页面重建时正确复位 `busy`；聚焦期间真正锁定账号区滚动；PC 工具区分 `adb shell`（可见退出码）与 `exec-out`（二进制读取），写入改两阶段、恢复中断自动回滚。验证边界：49 项 starrail + 15 项 app Python 测试、Java 回归（SnapshotSafety/CredentialEdit/DialogWidth/LocalPasswordCrypto/UiSettings）与 debug/release 构建、证书指纹校验通过；真机验证安装升级、当前账号识别、快照写入全字节往返与 `snapshot.py diff`，未重做真机切换或失效卡更新验证。
- **v1.7.4：** [正式发布页](https://github.com/STC214/HoyoSwitch/releases/tag/v1.7.4)（versionCode 64）。快照卡片支持长按手柄拖动，换位后切到固定顺序，并按游戏保存。模拟器验证上下拖动、边缘滚动、取消拖放、重启保序及跨游戏隔离。
- **v1.7.3：** [正式发布页](https://github.com/STC214/HoyoSwitch/releases/tag/v1.7.3)（versionCode 63）。操作日志和悬浮按钮记住开关状态；悬浮按钮在权限仍有效时随 App 恢复，并保留原游戏绑定。设置写入成功后才应用；尚未做真机强杀重启或撤销权限测试。
- **v1.7.2：** [正式发布页](https://github.com/STC214/HoyoSwitch/releases/tag/v1.7.2)（versionCode 62）。账号卡片分开显示状态与操作，底部保留「账号与密码」直达入口；窄屏或大字体时按钮按可用宽度换行。包含 v1.7.1 的免费和免责声明文案更新。
- **v1.7.1：** 源码版本（versionCode 61）。README 与 App 捐赠页明确工具免费、捐赠自愿且不影响功能；关于页同步更新知识产权声明，两处均加粗重点文案。
- **v1.7.0：** [正式发布页](https://github.com/STC214/HoyoSwitch/releases/tag/v1.7.0)（versionCode 60）。更多工具增加捐赠和关于页；README 置顶两张捐赠二维码，紧接与 App 一致的知识产权声明。
- **v1.7.0 验证边界：** 51 项 Python 测试、3 项 Java 回归及 Android 资源链接通过；确认二维码与原文件字节一致。真机验证两页和横屏滚动，未扫码、付款或切换游戏账号。
- **v1.6.6：** [正式发布页](https://github.com/STC214/HoyoSwitch/releases/tag/v1.6.6)（versionCode 59）。「更多工具 → 主题」支持跟随系统、暗色和亮色，并保存选择。
- **v1.6.6 验证边界：** 50 项 Python 测试、3 项 Java 回归及两套主题资源的编译和链接通过。真机验证了三种主题、系统亮暗变化和重启后保留选择，测试结束后恢复手机原设置。未授予悬浮窗权限或测试游戏账号切换。
- **v1.6.5：** [正式发布页](https://github.com/STC214/HoyoSwitch/releases/tag/v1.6.5)（versionCode 58）。调整首屏和账号卡片，保留「账号与密码」直达入口，精简状态显示；签名校验通过后统一将本地 APK 放入 `dist/`。
- **v1.6.5 验证边界：** 48 项 Python 测试、2 项 Java 回归及 Java 内存编译通过。真机横竖屏验证了分栏、拍摄弹窗的取消、运行详情、卡片和账号密码入口；未实际切换账号或执行真机杀进程测试。
- **v1.6.4：** [正式发布页](https://github.com/STC214/HoyoSwitch/releases/tag/v1.6.4)（versionCode 57）。统一历史裁剪与列表排序，允许迁移失败后重试；快照目录交换和多文件账号切换增加进程中断恢复；PC 登录状态写入增加 Ctrl+C 回滚。
- **v1.6.4 验证边界：** 47 项 Python 测试、2 项 Java 回归、Java 内存编译和正式 APK 签名校验。夹具覆盖交换中断、回滚中途再次失败及历史清理重试；未重新执行真机切换或真机杀进程测试。
- **v1.6.3：** [正式发布页](https://github.com/STC214/HoyoSwitch/releases/tag/v1.6.3)（versionCode 56，提交 `bbccb49`）。发布时通过 47 项 Python 测试、2 项 Java 回归并验证原证书签名，未做真机安装或重新切换验收。

## 2026-11-20 状态归档

- App **1.4.6**，`versionCode 44`，本轮代码复核基于 `536992c`；本轮未发现新的可确认问题。
- 上轮两组离线回退样本复验通过：空表加删除残留不识别为有效账号；有效 B 加较新的删除残留 A、且仅 B 有 token 时，设备与快照均识别为 B。
- 29 项单元测试通过；App Java 内存编译、10 个 Python 文件 AST 与 9 个 XML 文件解析通过。内存编译只保存内存 class 输出，未生成 APK。
- 本轮代码复核未操作手机；离线夹具固定进入 SQLite 回退路径，不证明当前手机存在相同数据，也不证明真机已触发该回退。历史真机验证仍以各轮原始记录为准。
- 按用户确认的运行约束，不再把依赖识别／采集期间切号的竞态列入审查结果；已实现的 WAL 拒绝保护不因缺少真机注入覆盖而列为缺陷。

### 按需事项

- ○ 最近删除回收站
- ○ 游戏大版本更新后的兼容性复核

备注：○（空心圆点）表示：有必要的时候再进行。

## 2026-11-19 第九轮：账号切换 App 原型跑通

- 新增 `app/`：包名 `dev.hoyoswitch.app`（临时），Java 实现，沿用 aapt2 → javac → d8 → zipalign → apksigner 的无 Gradle 构建（`python .\app\build.py`）。
- 功能：Root 检测（多候选路径）、星铁版本与进程状态、拍摄 10 文件快照并记录权限与上下文、账号卡片、4 文件切换（自动安全快照、逐文件读回校验、失败回滚）、自动启动游戏。
- 关键实现点：App 处于 per-app mount namespace，直接读 `/data/user/0/<游戏包>` 会 `No such file or directory`；改为所有 root 命令包一层 `nsenter -t 1 -m -- sh -c` 后恢复正常。
- 本机验证（14:18–14:25）：App 内拍摄 A `20261119-142037`、B `20261119-142236`，均 10/10 文件；在 App 内切到 A，自动生成安全快照 `20261119-142313`，切换后账号库与 A2 一致、界面已登录，用户目视确认为 A。
- 限制：快照未加密、仅星铁、无重命名/删除、UI 未设计、回滚路径未做故障注入。详见[账号切换 App 原型](app/账号切换App原型.md)。
- 补充（14:32）：新增「当前账号识别」与「切换前确认」。状态行显示当前快照名，对应卡片标注「当前登录」；点切换会先停游戏、读取当前账号，再弹出「当前账号 → 目标账号」确认框，取消不写入任何文件。识别采用 `login_status` + `combo_widget.account` 的账号标识，不用文件哈希——客户端每次启动都会重写令牌与数据库时间戳。
- 补充（14:39–14:43）：更新快照改为手动触发，放在每张卡片上，并另外提供常驻悬浮按钮（需悬浮窗权限）。更新前先停游戏保证一致读取，只允许更新「当前登录的那个账号」的卡片，其他卡片会被拒绝；悬浮按钮用于切换并加载完成后在游戏里直接刷新当前账号。已实测：错误卡片被拒绝、正确卡片更新成功、悬浮按钮更新成功。
- 补充（14:45–14:47）：改为按游戏分栏。顶部「原神／星穹铁道／绝区零」三个分栏，快照按包名存到 `files/snapshots/<包名>/`，清单记录 `package` 并校验归属；旧版快照在启动时自动迁入星铁目录。原神、绝区零仅登记包名与入口，分栏显示「尚未适配」，拍摄与切换禁用。已实测分栏切换与旧快照迁移。
- 补充（14:49–14:51）：快照加密与历史版本。payload 用 Android Keystore 的 AES-256-GCM 加密，存为 `.enc`（`HSN1` + IV + 密文），清单只存明文哈希；更新前把旧目录归档到 `.history/`，保留最近 3 份。已实测：新快照 10/10 且文件为 `.enc`、首字节 `HSN1`；更新成功并生成归档 `20261119-144942-1795071060220`。
- 补充（14:53–14:54）：回滚自检通过。通过 `am start --ez selftest true` 注入写后校验失败，切换在写入第一个文件后中止并自动回滚，日志 `SELFTEST PASS`；设备仍是 A（`login_status=true`，账号库与 A2 一致、与 B2 不一致）。同时修正一处错误处理缺陷：成功回滚的提示被同一 try 的 catch 捕获，曾显示成「回滚失败」。自检会留下两份「回滚自检基线」快照。
- 补充（14:58–14:59）：卡片菜单（重命名／删除快照／历史版本与回滚）与 `--es selftest cardops` 命令式自检；结果 `CARDOPS PASS rename=true delete=true history_entries=1`。此前用模拟点击点对话框验证失败（点空，重命名未生效），改为命令式自检；并确立「拉游戏只用 am start、不点桌面图标」的约定（`6630c24`）。
- 补充（15:02–15:11）：UI 打磨与四轮审查修复。明暗两套主题（`res/values`、`values-night`）、卡片圆角描边、分栏选中态、日志折叠与 200 行上限；构建改为 aapt2 生成 `R.java` 后编译。审查共修四轮：对话框取消未复位 `busy`、未适配分栏仍能开悬浮按钮、更新先停游戏后校验、`su` 探测超时崩溃、stdin 提前关闭抛错、安全快照无限堆积、并发 `refresh` 覆盖新分栏、回滚历史时裁剪误删待回滚版本、悬浮按钮连点并发、两处死代码。每轮修完重建并复跑自检：`CARDOPS PASS (rename/delete/history_restore)`、`SELFTEST PASS`。版本 0.5。
- 补充（16:40–16:45）：用户改版界面后整合并发布 0.6。新配色为紫色系（浅色 `#5735AC` / 深色 `#D2BAFF`），头部与分栏改为卡片/分段控件样式，账号卡片当前项用强调色描边，操作按钮与「⋯」符合 48dp 触控，提示文字移入滚动区，标题与状态行增加无障碍标记。整合后重建、安装到真机并复跑自检：`CARDOPS PASS`、`SELFTEST PASS`，设备仍在 A；明暗截图已更新到文档。
- 补充（16:50–16:57）：按「轻控」风格重做界面并发布 0.7。改为固定暗色（`values` 与 `values-night` 同一套暗色调色板，主题 `Theme.Material.NoActionBar`，主按钮文字用 `on_accent`）；结构改为头像＋应用名＋版本胶囊、大标题、状态胶囊、编号小节与胶囊按钮；页面左右留白 24dp、卡片内边距 20dp、间距 14dp、按钮间隔 6–8dp。修复 `setFitsSystemWindows(true)` 覆盖左右内边距导致贴边的问题，并用 `OnApplyWindowInsetsListener` 处理 `targetSdk 36` 的边到边，内容不再钻到状态栏下；分栏去掉「（未适配）」后缀改为半透明，避免换行。复跑自检：`CARDOPS PASS`、`SELFTEST PASS`。
- 补充（17:00–17:05）：界面代码三轮审查并发布 0.8。修复：`values-night` 与默认重复导致配置漂移（删除夜间副本，固定暗色）；头像 1650px 图标直接解码约占 11MB（改为 `inSampleSize=8` 采样，并处理解码返回 null）；禁用态按钮仍显示强调色（补 alpha 0.45）；日志折叠后「04 / 操作日志」小节仍留在页面上（一起隐藏）；空态与未适配提示用 px 而非 dp；分栏与卡片按钮缺 Ripple 反馈（`renderTabs` 重建背景时覆盖了胶囊的 Ripple，统一抽 `ripple()`）；账号名过长无截断（最多两行省略）；删掉未使用的 `weightWrap(float)` 与两个无引用颜色。真机验证：`隐藏日志` 点击后按钮变为 `显示日志` 且「04 / 操作日志」消失，重开应用恢复默认显示。
- 补充（17:07–17:12）：横屏排版并发布 0.9。横屏改为左右两栏（左：页头/状态/分栏/拍摄切换控件；右：账号卡片/日志），两栏各自滚动；横屏隐藏大标题与副标题、收紧小节内边距以腾出纵向空间。实现上先构建竖屏单列树，再重排为两栏，避免复制整套布局代码。修复首帧右栏被焦点顶到下方的偏移（两栏 `scrollTo(0,0)`）。旋转测试：竖屏↔横屏切换无崩溃，所选分栏、日志内容与折叠状态经 `onSaveInstanceState` 保留。横屏下复跑 `CARDOPS PASS`、`SELFTEST PASS`。
- 补充（17:12–17:18）：修复「点⋯没反应」并发布 0.9.1。根因是账号卡片重写时 `moreButton` 的 `setOnClickListener` 被漏掉，按钮可点击但无处理；已补上，并把整张卡片也设为可点（打开同一菜单，带 Ripple 反馈）。同时新增列表清理：`refresh()` 前删除 10 分钟以上仍未写出清单的残留目录（中断的拍摄），并把「回滚自检基线」保留 1 份、「切换前自动备份」保留 2 份；快照数从 20 份降到 6 份。验证：点⋯弹出菜单、点卡片弹出菜单、更新快照成功（`createdAt` 更新并归档历史），`CARDOPS PASS`、`SELFTEST PASS`。
- 补充（17:19–17:25）：弹窗视觉统一并发布 0.10。移除全部系统 `AlertDialog`，改为自绘圆角深色卡片弹窗：加粗标题、次要色说明、带 Ripple 的行项、底部「取消（tonal）／确认（强调色）」胶囊按钮，宽度取屏宽减 48dp 与 520dp 的较小值，蒙层 55%。覆盖卡片「⋯」菜单、重命名、删除确认、历史版本与切换确认。新增 `visibleDialog` 统一管理并加 `onDismissListener`，旋转或销毁时主动关闭；实测带弹窗旋转无 `WindowLeaked`、无崩溃。三种弹窗均已截图核对。复跑 `CARDOPS PASS`、`SELFTEST PASS`。
- 补充（17:26–17:30）：菜单视觉细化并发布 0.10.1。「⋯」菜单与历史版本列表改为带图标与说明的操作行：圆形淡色底图标（铅笔/垃圾桶/时钟，`ic_rename`、`ic_delete`、`ic_history` 矢量图）、主标题＋12sp 说明文字；删除项用红色（`danger`/`danger_tonal`）并在删除确认里改用红色确认按钮；行区最高 280dp，超出可滚动；标题过长两行省略。逐项截图核对：卡片菜单、历史版本、删除确认；`CARDOPS PASS`、`SELFTEST PASS`。
- 补充（17:32–17:46）：一个账号一张卡并发布 0.11。按 `combo_widget` 的账号标识归并快照：`captureAccount` 与切换前的安全快照都改为原地更新当前账号已有卡片（同 id、同名字，旧内容进 `.history`），不再每次新建；`dedupeAccounts` 在刷新时把同账号的旧卡并入保留卡的历史后删除；安全快照不再覆盖卡片名；加密密钥失效、无法恢复的旧卡在创建 10 分钟后自动移除（设备上从 6 张降到 2 张，正好两个账号）。顺带修两处边界：切换到当前已登录账号直接短路不写文件；`RootShell` 改为后台线程读管道再 `waitFor(90s)`，修掉命令卡死导致「点了没反应」的隐患。验证：拍摄/切换后卡数保持 2、id 与名字稳定；`CARDOPS PASS`；`SELFTEST` 需要两个账号快照才能跑（当时有 A/B 两张）。
- 补充（18:20–18:26）：修正「点拍摄快照没反应」并发布 0.11.1。原因是游戏运行中按钮被禁用，而禁用态点击没有任何提示；按用户要求改为**拍摄不需要停游戏**——`SnapshotStore.capture` 去掉运行中拦截，`capture()` 直接拍摄（仅未适配/无 Root 时 toast 说明），`AccountUpdater` 的更新也不再停游戏；只有切换账号仍会先停游戏。界面提示同步改为「拍摄快照可直接进行，不需要停止游戏」。真机验证：游戏运行中（pid 19020）点拍摄，游戏未退出、快照 `createdAt` 更新；再点「更新此快照」同样不打断游戏；`CARDOPS PASS`。注意：设备上现只剩当前账号 A 的一张卡（`20261119-182045`），B 的旧卡已被删除，需要在 B 登录状态下重新拍摄才能恢复切换。
- 补充（18:28–18:31）：运行中拍摄的一致性加固并发布 0.11.2。`forceStop()` 改为发完命令后轮询 `pidof`（最多 4 秒）确认真退出，消除切换前误判「游戏正在运行」的竞态；`captureOne` 在游戏运行时对每个文件做两次读取比对（最多 3 轮、间隔 150ms），避免归档半写文件；拍摄命名改为先更新内容再改名，减少失败时的副作用。验证：游戏运行中拍摄成功且进程未退出（pid 32255 → 快照 `createdAt` 更新，无 unstable 日志）；游戏运行中点「切换到此账号」→ 停游戏等待生效 → 识别为当前账号短路 → 重新拉起（新 pid 1461），会话仍有效、卡数不变；`CARDOPS PASS`。
- 补充（18:31–18:33）：悬浮按钮与错误提示打磨，发布 0.11.3。悬浮按钮改为主界面同一配色（强调色圆角胶囊、白字、加粗、内容描述），拖动限制在屏幕内；通知标题随所选游戏更新（`onStartCommand` 里 `notify`）；`runOp` 的异常信息为空时回退到异常类名。真机验证：用 root 启动服务后按钮出现在 (146,629)，点击成功更新当前快照（`createdAt` 刷新、日志「已用当前状态更新快照 20261119-182045」），随后正常停止服务；`CARDOPS PASS`。
- 补充（18:33–18:34）：并发保护，发布 0.11.4。`refresh()` 只在没有操作进行时执行 `cleanup()`/去重，避免刷新线程重命名或删除正在被拍摄/切换使用的快照目录；启动验证无崩溃、列表正常、`CARDOPS PASS`。
- 补充（18:40–18:47）：修「拍完/更新完界面归位」与拍摄耗时，发布 0.11.5。列表重建（`renderCards`）前后记录并恢复所在 `ScrollView` 的滚动位置，横屏右栏同样生效；同时不再在操作开始时改写状态胶囊文案（文案变短会导致高度变化、把列表顶下去）。拍摄改为 5 线程并行读 10 个文件，稳定性双读只作用于 4 个易变文件、间隔 100ms。真机验证：横屏右栏滚动后拍摄，拍摄前后卡片位置完全一致（`切换到此账号` 140、`更新此快照` 279、`04 / 操作日志` 488 不变）；拍摄耗时 1917ms → 1001ms，游戏保持运行；`CARDOPS PASS`。
- 补充（18:48–18:50）：并行拍摄的失败清理与会话细节，发布 0.11.6。拍摄失败时先取消所有 worker 并等待线程池结束（最多 2 秒）再删临时目录，避免其它线程继续写文件留下半成品；`capture()` 不再在 UI 线程调用 `RootShell.isRooted()`（首次 su 探测可能阻塞），root 状态由按钮可用性体现。实测停止状态下拍摄 835ms、运行中约 1.0s，均原地更新当前账号卡片；`CARDOPS PASS`。
- 补充（18:50–18:52）：历史版本按账号裁剪，发布 0.11.7。`.history` 是两个账号共用的目录，原实现按全局 3 份裁剪，更新 A 可能删掉 B 的历史；改为按快照 id 前缀各保留最近 3 份，回滚时正在使用的版本不会被裁掉；`updateSnapshot` 替换目录失败时补删残留临时目录。设备上 `.history` 现为当前账号的 2 份；`CARDOPS PASS`（含历史回滚）。
- 补充（18:52–18:55）：回滚历史后名称回退的问题，发布 0.11.8。历史目录里的清单带着旧名字，回滚后卡片名会变回去；`restoreHistory` 现保留当前 id 与名称、只替换内容与时间。真机流程验证：把卡片从 180 重命名为 A → 更新两次 → 回滚到较早版本 → 卡片仍显示「A（当前登录）」，时间变成该历史版本的 18:44；`CARDOPS PASS`。
- 补充（18:55–18:56）：快照存储的并发收口，发布 0.11.9。`SnapshotStore.list` 与 `cleanup`（含去重、历史裁剪）改为 `synchronized`，避免两次 `refresh()` 并行时一边遍历一边重命名/删除目录；锁可重入，`cleanup` 内部调用 `list` 不会死锁。`CARDOPS PASS`，启动无崩溃。
- 补充（18:57）：A/B 两张卡都在的情况下跑完整切号回滚自检：安全快照 885ms、原地更新「A」、注入故障后回滚并 `SELFTEST PASS`，卡数保持 2。
- 补充（19:07–19:12）：切换停游戏确认与「解密失败不再删卡」，发布 0.11.10。19:07:21 日志显示旧卡 `20261119-183830`、`20261119-183616` 因解密失败被清理逻辑自动删除——这是上一版的破坏性策略，已彻底移除：无法解密的卡片现在标红「无法解密（密钥已失效）」并禁用切换/更新，只允许手动删除。`SnapshotCrypto` 不再在 `containsAlias` 为假时重建密钥（只在 `getKey` 返回 null 时创建，取不到直接报错），避免静默换钥导致旧快照全部失效。切换逻辑确认：切到**其他账号**会先 `am force-stop` 并轮询 `pidof` 直到进程退出，再写文件、校验、重新拉起；切到**当前已登录账号**直接提示「当前已经是这个账号，无需切换」，不再关游戏再重开（此前表现为“点切换像没反应”）。实测：游戏运行中（pid 5867）点当前账号的切换 → 游戏未被关闭、未重启；`CARDOPS PASS`。注意：B 账号的卡片已在 19:07 被删除且不可恢复，需要在 B 登录状态下重新拍摄。
- 补充（19:46–20:20）：接入原神，发布 0.12.0。对「完全登出」与「登录 A（mid 已脱敏）」两种状态做全量 SHA-256 差分，确认原神没有 `combo_widget`：token 在登录后才出现的 `porte_sdk_token_PRODUCT.xml`（key 为 `<mid>_mhy_porte_cookie_token_key`），账号行在 `PORTE_ACCOUNT_PRODUCT.db` 的 `porte_account_table`，`login_status` 登出时仍为 `true` 不可用。`GameProfile` 增加 `loginPrefs/identityPrefs/tokenPrefs` 三种账号来源，原神按 token key 识别；拍摄清单 10 个文件、切换清单暂定 3 个（token prefs、SDK 偏好、账号库）。真机验证：原神 A 拍摄成功（970ms、10/10），卡片显示「当前登录」，状态行识别账号；记录见 `docs/research/原神账号状态点位与验证记录.md`。
- 补充（20:21–20:28）：原神双账号切换验证，发布 0.12.1。登录 B 后发现 token prefs 同时保留 A、B 两个 key，「取第一个 key」会误判当前账号；改为扫描 `PORTE_ACCOUNT_PRODUCT.db` 每行 `<mid><aid><type><13 位时间戳><blob>`，取时间戳最大的 mid（`GameProfile.accountDb`），拿不到再退回 token。真机双向验证：B→A 后游戏内 **UID-A**、A→B 后 **UID-B**，卡片的「当前登录」随切换正确变化；切换时自动停原神、写 3 个文件、校验、重新拉起。顺带把切换确认里写死的「4 个账号文件」改为按 `switchFiles.size()` 显示（原神显示 3）。
- 补充（20:29–20:40）：SDK 账号上限核查 + 卡片账号密码区，发布 0.13.0。反汇编两款游戏的 `classes*.dex` 确认：`PorteAccountManager` 默认上限 10，游戏 `PorteCustomModule.init()` 调 `setAccountNumberLimit(50)`，满额时 `saveAccount` 走 `deleteOldestOne()`（按 timestamp 淘汰最旧），并非 3 个。卡片新增「账号 / 密码」面板：两行各自带「复制」按钮（分别复制、互不影响），「编辑账号密码」弹窗可改；密码用 Keystore 加密后以 `passwordEnc` 写入清单，明文不落盘（实测清单无明文密码）。切换成功时记录 `lastUsedAt` 并在卡片显示「上次使用」；同游戏账号数 ≥45 时列表顶部红色提示 SDK 上限 50。真机验证：账号复制粘贴回原值、密码复制粘贴回原值，互不串；测试数据已清除。
- 补充（21:03–21:08）：密码默认打码，发布 0.13.1。编辑弹窗的密码框改为 `TYPE_TEXT_VARIATION_PASSWORD` 默认打码，右侧加眼睛图标（`ic_eye` / `ic_eye_off` 矢量图），点一下切换明文/掩码并更新无障碍描述。真机验证：打开弹窗时字段显示 `•••••••••`，点眼睛后显示明文、图标描述变「隐藏密码」，保存后卡片仍显示 `密码：••••••••`；测试密码已清除。
- 补充（21:09–21:14）：绝区零接入拍摄、切换待验证，发布 0.14.0。`GameProfile` 增加 `switchVerified` 标记；绝区零（3.3.0，入口与星铁相同的 ComboSDK）登记为可拍摄但切换未验证：卡片标「切换待验证（当前只能拍摄）」、切换按钮置灰，点切换会提示先做基准。真机验证：未登录状态下拍摄基准空快照成功（`20261119-211109`，479ms，11 个条目中只有 playerprefs 存在），状态行显示「未登录」。另修 `accountMid`：登录前快照缺少 combo_widget/token 时返回空而不是抛「文件缺失」，避免清理日志误报。
- 补充（21:54–21:58）：绝区零登录后结构确认，发布 0.14.1。登录 A（mid 已脱敏）后文件从 3 个涨到 73 个，出现 `porte_sdk_account_PRODUCT.xml`、`porte_sdk_token_PRODUCT.xml`、`PORTE_ACCOUNT_PRODUCT.db`（`porte_account_table` 一行 mid/aid/timestamp）与 `mihoyo_account`，但**没有 `combo_widget.xml`**——与同原神同构。`GameProfile.ZZZ` 改为 `tokenPrefs + accountDb` 识别（`identityPrefs=null`），切换集合暂定 token prefs + SDK 偏好 + 账号库 3 个文件。真机验证：状态行识别为「已登录，但不在任何快照中」，账号 A 拍摄成功（`20261119-215539`，10/10，981ms，卡片标当前登录）。待登录 B 后做切换验证。
- 补充（22:00–22:06）：绝区零双向切换验证，发布 0.15.0。登录 B 后拍摄 `20261119-220027`（10/10，971ms），随后把 `switchVerified` 打开做真机切换：B→A 后游戏内 **UID-A**、A→B 后 **UID-B**，确认 3 个切换文件足够；切换确认框显示「3 个账号文件」。三个游戏现在都完成双向验证。切号后首次进游戏会弹「资源下载」，属账号内容差异，与切换无关。剩余：绝区零分栏的 `CARDOPS` 与注入回滚自检未单独跑。
- 补充（22:29–22:33）：记住上次分栏并发布 0.15.1。分栏选择写入 `SharedPreferences("ui").game`（`onPause` 与切栏时保存），启动时在 `setContentView` 之前恢复，`--es selftest` 也随之在最后使用的分栏上跑。真机验证：切到原神 → `am force-stop` → 重启后直接落在原神；切到绝区零 → 重启后落在绝区零。绝区零分栏补跑自检：`CARDOPS PASS`（.history 落在 `com.miHoYo.Nap`）、`SELFTEST PASS`（注入失败后回滚，卡数保持）。
- 补充（22:35）：启动高亮修正，发布 0.15.2。恢复分栏后立刻调用 `renderTabs()`，启动 1 秒内检查 uiautomator 即可看到目标分栏 `selected=true`，不再等 `refresh()` 的异步回调；删除旋转恢复路径里重复的调用。`CARDOPS PASS`。
- 补充（22:43–22:50）：正式签名并发布 1.0.0。`app/build.py` 新增 `--release`：首次运行生成 RSA-4096、有效期 10000 天的 `app/build/release/hoyoswitch-release.p12`，随机 storepass 写入 `keystore.txt`，产物 `account-switch-release.apk` 并用 `apksigner verify --print-certs` 打印证书；调试构建保持原样。正式证书 DN=CN=HoyoSwitch, O=STC, C=CN，SHA-256 `81a5fc64…f9079`。密钥与口令已备份到 `%USERPROFILE%\HoyoSwitch-release\`。注意正式包与调试包签名不同：要安装需先卸载，卸载会清掉 App 数据与快照加密密钥，已有快照需重新拍摄；设备当前仍保留调试包 1.0.0（versionCode 33）以便继续使用。
- 补充（23:12）：清理重复产物。正式包之前被复制成三份（`account-switch-release.apk`、`account-switch-1.0.0-release.apk`、`app/build/release/account-switch-release.apk`），现只保留构建输出 `app/build/account-switch-release.apk` 一份；`build.py --release` 不再向 `release/` 复制 APK（该目录只放密钥与口令），并删除旧的 0.15.1/0.15.2 版本化副本。
- 补充（23:14）：构建目录收口。签名关闭 v4（不再生成 `.idsig`），构建结束后自动删除 `res.zip`/`unsigned.apk`/`aligned.apk` 中间产物；`app/build/` 现在只剩 `account-switch.apk`（调试、手机在用）与 `account-switch-release.apk`（唯一正式包）两个 APK。
- 补充（23:20）：密钥回归项目目录。正式密钥与口令从 `app/build/release/` 移到 `app/keystore/`（`hoyoswitch-release.p12`、`keystore.txt`），`build.py` 改读该路径，`.gitignore` 增加 `/app/keystore/` 避免密钥进仓库；同时删除用户目录下的外部备份 `%USERPROFILE%\HoyoSwitch-release\`。重新构建正式包验证签名不变（SHA-256 `81a5fc64…f9079`）。

## 2026-11-19 第八轮：新数据代复验，4 文件切换可复现

- 用户清空数据后重新登录 A、B，得到新数据代：A2 `20261119-140540`（1 行）、B2 `20261119-140719`（2 行），均通过 `verify --remote`。
- A2／B2 的差异仍是同样 4 个文件；本代内 `mhy_plat_porte_crypto.xml` 两份相同（`3d2bd255…`），但与旧代的 `fa15f6eb…` 不同——旧代快照不能与新代混用。
- B → A（14:07:44，安全快照 `20261119-140744`）：只写 4 文件，账号库 1 行与 A2 一致、`combo_widget` 与 A2 一致，用户目视确认为 A。
- A → B（14:09:37，安全快照 `20261119-140937`）：只写 4 文件，账号库 2 行与 B2 一致、`combo_widget` 与 B2 一致，用户目视确认为 B。
- 回到 A（14:11:24，安全快照 `20261119-141124`）：再次只写 4 文件，文件层与 A2 一致。
- 结论：4 文件切换在另一份全新会话上可复现，不是 13 点那组特例；`login_status` 在两份快照中仍同为 `true`，仍不是区分点。
- 限制：会话都是登录后 1–4 分钟内使用；长效令牌、进入角色后的行为、版本更新兼容性仍未验证。详见[点位报告](research/星铁登录状态点位与验证记录.md)第 11 节。

## 2026-11-19 第七轮：删除账号后快照无法恢复登录（失败结论）

- 用户在游戏内删除两个已保存账号后，拍得干净未登录基线 `20261119-135041`（`login_status=false`、令牌 65 B、账号库 0 行、`combo_widget` 无 `account` 键）。
- 从该基线只恢复 A 的 4 个文件（`login_status` 仍为 `false`）：停在记住手机号的快捷登录页，未登录。
- 再补 A 的 `login_status=true`：空登录页；客户端把 `login_status` 改回 `false`、账号库清成 0 行。
- 改为恢复 A 的完整 10 文件快照：结果相同，`login_status` 被改回 `false`、账号库 0 行、空登录页。
- 结论：游戏内删除账号会使会话失效，本地文件恢复无法复活，客户端会拒绝并清除该状态。原因可能是服务端作废或存在未纳入快照的本地标记，本次未能区分。
- 13:59 判别实验：用户清空游戏全部本地数据后（账号库 0 行、无令牌文件），再恢复 A 的完整 10 文件快照，仍被拒绝（`login_status` 改回 `false`、0 行、停在登录页），排除了「旧本地残留」这一解释。剩余可能：会话本身失效，或令牌与 `files/` 中的设备绑定数据相关（该目录不在快照内），未区分。
- 产品含义：快照只在会话有效期内可用；用户删除账号或清空数据到会话失效后，旧快照失效，只能重新登录。需写入需求文档的已知限制。
- 现状：设备为空登录状态；A、B 两份快照的会话已失效，需重新登录后重新采集才能继续切换实验。详见[点位报告](research/星铁登录状态点位与验证记录.md)第 10 节与[账号状态快照](tools/账号状态快照.md)5.3。

## 2026-11-19 第六轮：最小集合验证（4 个文件）

- 新增 `snapshot.py --only`：只恢复指定文件，未在清单内的名字直接拒绝；离线测试增至 20 项。
- 只恢复 A／B 之间实际不同的 4 个文件：`porte_sdk_token_PRODUCT.xml`、`mihoyo_sdk_preference.xml`、`combo_widget.xml`、`PORTE_ACCOUNT_PRODUCT.db`。
- A → B（13:43:23，安全快照 `20261119-134323`）：冷启动后数据库 2 行与 B 一致、`combo_widget` 与 B 一致，用户目视确认为 B。
- B → A（13:44:50，安全快照 `20261119-134450`）：冷启动后数据库 1 行与 A 一致、`combo_widget` 与 A 一致，用户目视确认为 A。
- 结论：这 4 个文件就是 A／B 切换所需集合；另外 6 个在两份快照之间本来就相同，不参与区分。
- 限制：两份快照 `login_status` 都是 `true`，未验证从「未登录状态」用这 4 个文件恢复；也未继续拆分更小集合。恢复后首次启动客户端会重写其中 3 个文件，属正常刷新。
- 详细过程见[账号状态快照](tools/账号状态快照.md)5.2 与[点位报告](research/星铁登录状态点位与验证记录.md)第 9 节。

## 2026-11-19 第五轮：双向文件级切换验证通过

- 准备：A 于 13:29 登录后拍快照 `20261119-133030`；B 于 13:32 登录后拍快照 `20261119-133352`。两份快照均通过 `verify --remote`。
- A 与 B 的差异只有 4 个文件：令牌、SDK 偏好、组件缓存、账号库；`login_status` 两份都是 `true`，不是区分点。
- B → A（13:34:14）：写入 4 个、跳过 6 个，自动保存 B 的安全快照 `20261119-133414`，14 项一致；冷启动后界面为「点击进入」＋「登出」，无重新登录或验证提示，用户目视确认为 A。文件层核对：数据库 1 行且 `mid`／`aid` 与 A 一致（`timestamp` 刷新为 13:34:45），`combo_widget.account` 与 A 一致，B 的记录消失。
- A → B（13:37:39）：恢复 B 快照，自动保存 A 的安全快照 `20261119-133739`；冷启动 45 秒后为已登录态，用户目视确认为 B。
- 回到 A（13:38:53）：再次恢复 A 快照，自动保存 B 的安全快照 `20261119-133853`；冷启动后数据库与 `combo_widget` 均与 A 一致，用户目视确认为 A。
- 结论：本机与当前版本下，「恢复这 10 个候选文件」双向都能让客户端以目标账号登录。仍不是最小集合（实际变化 4 个），也未验证放置较久的令牌、进入角色后的行为、服务端风控介入、其他版本与两款游戏。
- 详细过程见[星铁登录状态点位与验证记录](research/星铁登录状态点位与验证记录.md)第 8 节与[账号状态快照](tools/账号状态快照.md)5.1。

## 2026-11-19 第四轮：工具箱备份对比与排除边界

- 对照工具箱在手机内的两份星铁备份（23:28、23:47，各 140 个文件）与本项目候选集：`shared_prefs` 37、`databases` 22（含边车）、`files` 33、`app_webview` 37、`app_telemetry` 11；我们需要的 10 个候选文件全部在内，属超集。
- 工具箱方式：备份前 `am force-stop`，root 下用自带 tar + zstd 打包 CE 与 DE，排除 `cache/` 与 `no_backup/`；元数据仅 `!BackupInfo!` 的包名、版本与时间，无逐文件哈希、无 SELinux 标签；恢复为整包解压后 `chown -R` + `restorecon -RF`（对游戏数据的恢复路径未实测）。
- 结论：文件层面不缺；缺的是逐文件清单/哈希、SELinux 上下文、账号粒度、恢复前落点与版本／渠道校验。因此工具箱备份只作整包保险，不用于切换。
- `user_de` 只读核对：`move_to_de_records.xml` 仅 `push_client_self_info=true`，`push_client_self_info.xml` 仅 `push_kit_auto_init_enabled=false`，均为推送开关，与账号无关；外部存储 3.1 GB 为游戏资源，也不需要。
- 文档：账号状态快照新增「明确不参与切换的文件」与「与工具箱整包备份的关系」两节，详见[账号状态快照](tools/账号状态快照.md)。

## 2026-11-19 第三轮：账号状态快照与恢复

- 新增 `tools/starrail/snapshot.py`：`capture` / `verify` / `diff` / `restore`，覆盖 6 个偏好文件与 2 套数据库（连同 `-journal`／`-wal`／`-shm` 成套处理），说明见[账号状态快照](tools/账号状态快照.md)。
- 采集要求游戏已停止；每个文件读两次比对摘要后才落盘，清单记录大小、SHA-256、属主、权限、SELinux 上下文与 mtime。
- 真机验证：采集 10/14 个存在文件；`verify --remote` 通过；`diff` 全一致。用登录状态工具把 `login_status` 改为 `true` 制造差异后，`diff` 报 1 处不同；`restore --apply` 写入 1 个、跳过 9 个，自动安全快照，最终 14 项一致。
- 最终设备状态与实验前相同：`login_status=false`，`a089179d…`，属主/权限/上下文未变。
- 这只走通「文件级备份与恢复」，不等于切换成功：恢复后能否登录目标账号仍取决于令牌与服务端会话，尚未验证。
- 离线测试：`python -m unittest discover -s tools/starrail -p "test_*.py"`，16 项通过。

## 2026-11-19 第二轮：登录状态开关实验

- 新增 PC 端可逆工具 `tools/starrail/login_state.py`：默认 dry-run，写前检查游戏已停止、逐字节备份、写后读回校验、失败自动还原；说明见[登录状态开关](tools/登录状态开关.md)。
- 写入前 Porte 生产环境偏好 `login_status=false`（120 字节，`a089179d…`）；写入 `true` 成功（119 字节，`ee1d6073…`），属主、权限与 SELinux 上下文均未变。
- 游戏冷启动并等待 14 秒：标志仍为 `true` 且未被客户端改写，界面仍停在手机号登录页，未出现「登出」「点击进入」。
- 已停游戏并从备份还原为 `false`（读回 `a089179d…`，属主／权限／上下文复核一致）。
- 结论：当前账号数据状态下，仅翻转该布尔值不足以恢复已登录界面；不否认证件有效且有已保存账号时它是必要条件。数据库、令牌文件与 SDK 同名标志均未改动。
- 副作用：该偏好文件修改时间由 11:49:31 变为 13:14:42，此后该文件的 mtime 基线作废，布尔值语义不变。
- 离线测试：`python -m unittest discover -s tools/starrail -p "test_*.py"`，10 项通过。

## 最新进展：2026-11-19 第一轮 APK 静态分析

- ADB 已连接，Root 返回 `uid=0`；本轮未启动、停止或切换游戏，未读取实时账号凭据。
- 已核对星铁 APK SHA-256 与昨日一致，使用 REA/JADX 保存 26 项观测。
- 重要修正：`combo_widget.account` 是 `WidgetModule.refreshInternal(ACCOUNT_IN)` 从账号模块取得身份及令牌后写入的桌面组件缓存。昨天的身份匹配仍成立，但它不应被当作登录控制入口。
- 已找到 `com.mihoyo.platform.account.sdk.login.LoginManager.loginSwitch(Activity, aid, callback)`：查账号、服务端校验／刷新、保存账号及回调；静态上层为 `Porte.loginSwitch`。
- `PorteAccountManager` 优先读取内存当前账号；内存为空且登录状态有效时，从数据库按 `timestamp` 选最近账号并解密。`data` 写库和读库经过 `CryptoUtils`，不是明文账号 JSON。
- `PorteAccountManager` 的登录状态属于 `porte_sdk_account_<环境>`；不得与其他偏好文件中的同名字段混淆。
- 另追到 `AccountModule.setAccount → MDKCNModule → MiHoYoSDKProxy → setOldAutoLogin` 的旧接口路径，尚未证明它是当前原生切换所用路径。
- 下一步：追 `Porte.loginSwitch` 上层 UI／桥接调用，再补令牌映射、加密及初始化依赖；之后才设计写入验证。不先改组件缓存或数据库时间戳。
- 详细结论：[星铁账号切换调用链](research/星铁账号切换调用链-20261119.md)。原始投影：[26 项静态证据](research/starrail-static-20261119.json)。

## 真机观察：通过官方界面切回已保存账号 A

- 10:43:18（北京时间）：ADB 确认星铁在前台，用户报告位于登录界面，准备从 B 切回 A。
- 10:44:20（北京时间）：ADB 确认切换前后仍是同一个前台 Activity 实例。用户报告已在原生账号列表中选回 A，未出现需要手动操作的验证提示，仍停留在登录界面。
- 用户补充：登录界面本身已确认当前账号切换为 A，无需点击「进入游戏」来确认切换。本轮以登录界面确认为验收点，未进入角色。
- ADB 仅证实前台 Activity 未变；账号切换结果由用户在界面确认。未出现手动验证提示不等于没有后台校验。
- 冷启动复验（10:47:33，北京时间）：ADB 强行停止后已确认原主进程退出，未清除数据或缓存。用户手动重开后报告正常登录状态为 A；ADB 确认星铁新进程已启动并处于前台。本次 B → A 切换结果在重启后保留；账号身份以用户界面核对为准，未检查角色进入或后台校验。
- 反向复验（10:49:30–10:50:21，北京时间）：用户在官方登录界面确认 A → B 切换成功，未出现手动验证提示。ADB 强行停止星铁并确认原进程退出，未清除数据或缓存。用户手动重开后确认 B 正常登录，仍未出现手动验证提示；ADB 也确认新进程在前台。
- 双向结果：本次星铁 B → A 与 A → B 均通过官方界面完成，冷启动后均保留目标账号。账号身份以用户核对为准，不代表后台未校验，也未验证其他客户端或程序化切换。

## 星铁登录状态的判定口径

- Root/ADB 只读复核：星铁进程仍在前台，前台 Activity 与此前冷启动复验一致。进程和 Activity 只说明游戏在运行，不能区分待登录、登录中或已登录。
- 已登录的界面标识：右侧显示「登出」，底部显示「点击进入」，且没有阻断登录的弹窗。此前已观察到这组标识；账号 B 由用户手动确认，不需要进入角色。
- 待登录：界面要求选择账号、登录或完成验证；登录中：已发起登录，界面明确显示处理中或正在验证，尚未显示已登录标识。这两类本轮未触发，具体文案待自然出现时由用户核对。仅有加载动画时记为未知。
- 本轮不切换、不退出、不截图、不读取账号文件；界面状态继续以用户手动确认作为依据。

### 文件与数据库层补充

- 2026-11-19，用户确认 B 已登录时，通过 Root 在设备端只筛选布尔字段：Porte 生产环境偏好与米哈游 SDK 偏好的 `login_status` 均为 `true`；未采集整份文件或凭据值。
- 静态证据确认：Porte 的该布尔值为 `false` 时，不返回已登录账号；`true` 仅表示本地 SDK 保存的登录状态，不单独证明服务端会话仍有效。
- 已检查的账号表结构没有独立登录状态列，已有账号记录也不等于已登录。尚未找到可从文件或数据库独立判定「登录中」的标识；本次未触发待登录或登录中。

### 后续可对比的辅助点位

- 2026-11-19 11:29（北京时间）只读采集文件修改时间：Porte 状态偏好为 11:20:50，米哈游 SDK 状态偏好为 10:42:40，`h5log_db_porte_login` 为 11:21:00。两个布尔值此前均为 `true`，但文件修改时间不同；偏好和日志库的时间只用于关联事件，不能当作登录成功时间。不读取日志库内容。
- APK 中密码、短信、扫码各有独立阶段枚举，包含打开登录页、提交操作、验证和成功／失败等事件。示例：`PWD_LOGIN_SUCCEED`、`PHONE_LOGIN_SUCCEED`、`QR_LOGIN_SUCCESS` 与各自的失败事件；`RISK_VERIFY_SUCCEED` 是验证环节事件，不等同整个登录流程成功。对应 REA 证据前缀：`ev_d0e21529`、`ev_57729bfe`、`ev_41748610`。尚未证实这些事件具体落入本机哪个文件或表。
- 下一次采样记录三个时刻：用户发起操作前、已发起但无结果时、用户确认成功或失败后。各次只记录两个布尔值和三个文件的修改时间，不因布尔值未变就判为「未发起」，也不因日志库更新就判为「已登录」。

### B → A 后只读复测（11:48:37，北京时间）

- 用户手动确认已登录 A。Porte 与米哈游 SDK 的 `login_status` 均仍为 `true`。这两个布尔值无法区分已登录的 A 和 B，也未采到切换中的瞬时值。
- 对比 11:29 的基线，Porte 状态偏好最后修改时间从 11:20:50 变为 11:47:51；米哈游 SDK 状态偏好仍为 10:42:40；H5 登录日志库从 11:21:00 变为 11:47:52。
- 本次 Porte 偏好和 H5 日志库在相邻秒内更新，适合做辅助时间线，但不能据此把修改时间视为会话确认时间。仅筛选布尔值与文件时间，未读取日志库内容、未截图、未修改手机数据。

### 用户移除所有已登录账号后的复测（11:50:43，北京时间）

- 与 11:48:37 的 A 已登录读数比较：Porte 状态偏好的 `login_status` 从 `true` 变为 `false`，文件修改时间从 11:47:51 变为 11:49:31。
- 米哈游 SDK 偏好的同名字段仍为 `true`，虽然文件修改时间从 10:42:40 变为 11:49:59；H5 登录日志库修改时间从 11:47:52 变为 11:50:19。
- 本次两处同名布尔值实际分歧。就已观察样本而言，Porte 布尔值与用户报告的已登录／待登录状态一致，另一处同名值与日志库时间均不能单独用于判定。未采集「登录中」瞬态；未读取其他字段、日志库内容或凭据。

### 未登录重开复测（11:52:02，北京时间）

- 用户手动重开后确认仍未登录；ADB 确认星铁进程在运行。Porte 的 `login_status` 仍为 `false`，文件修改时间仍是 11:49:31。
- 米哈游 SDK 的同名字段仍为 `true`，文件修改时间从 11:49:59 更新至 11:51:32；H5 登录日志库从 11:50:19 更新至 11:51:42。两处文件在未登录的情况下仍会更新，不可把更新当成登录成功。
- 全程只读筛选布尔值与文件修改时间；未修改手机数据、未截图、未读取日志库内容或凭据。

### 登录事件与日志数据库的边界

- `PorteReportUtils` 确实有分别记录「登录开始」「登录成功／失败」「登出成功」的入口，而不是一个三态值：`reportLoginStart`、`reportLoginFinish`、`reportLogoutFinishSucceed`（REA：`ev_08d0d0d7`、`ev_6a7a201e`、`ev_9c696b67`）。暂未证明这些入口与下面的 H5 队列一一对应。
- 另一路 H5 上报已证实会经过 `report → Handler → saveData` 异步写入按别名命名的本地日志库；上传成功回调中有删除已上传记录的路径，保存逻辑也会在达到容量阈值时清理旧记录（REA：`ev_70faa2b7`、`ev_6dee3e81`、`ev_6b24ecf6`、`ev_e3176ba7`、`ev_d38350fc`）。因此 `h5log_db_porte_login` 按诊断队列归类，不以文件更新、记录缺失或旧成功事件推断当前会话。未读取本机日志内容，也未确认每种结果事件都进入该库。

## 自有测试 App 原型

- 已构建并安装「账户切换测试」，使用根目录的 `0i.png` 作为启动器图标，包内图标与原文件字节一致。
- 真机通过：自动停止测试进程；A → B 后独立重开；B → A 后自动重开；拒绝非法暂存配置；模拟发布后校验失败并回退到 A。各场景均核对测试 App 首屏。
- 详见 [原型使用和验收](prototype.md)。原型不读写星铁或其他游戏的数据。

## 已确定的需求

- Root 安卓 App，管理和切换原神、星穹铁道、绝区零的大陆版账号。
- 支持备注、编辑、删除和美观界面；详细要求见 [需求文档](需求文档.md)。
- 仅采集账号相关数据；不备份、修改游戏 APK 或大型资源。
- 可使用已连接手机开展后续分析与运行观察；具体实验按当前任务执行，不自动恢复数据或切换账号。
- 优先定位原生切换方法、接口及调用链，再确定最小状态集合和实现方式。

## 当前环境

- 项目内三个客户端已通过 Root 安装并核验版本：原神 7.2.0、星铁 4.7.0、绝区零 3.3.0。
- APK 位于 `game-clients/`。星铁已开展第一轮只读代码分析；原神、绝区零未开展。
- 手机 ADB 和 Root 在本次采集时正常；明天续接时只需核对连接及 Root，不要重复安装或重建基线。
- 备份工具箱项目：`F:\Project\07_Androd\16_bakup_tool`。
- 从工具箱实际配置读到的备份根目录：`/storage/emulated/0/Download/backup0`。
- 星铁备份目录：`/storage/emulated/0/Download/backup0/AppBackup/com.miHoYo.hkrpg/`。
- 手机端同时保留两组备份 ID：`1795015706475`（换号前）、`1795016829812`（换号后）。各有 `user.tar.zst` 和 `user_de.tar.zst`。

## 已保存的本机证据

全部位于 Git 忽略目录 `account-snapshots/`，不是 Git 仓库附件。

| 目录 | 内容 |
| --- | --- |
| `unlogged-baseline-20261118-223249/` | 刚安装、用户声明未登录的目录及版本元数据；没有账号载荷，不是可恢复备份 |
| `starrail-logged-in-20261118-232301/` | 第一个账号登录后采集的 43 个候选文件与对比清单 |
| `toolbox-comparison-20261118-233338/` | 换号前工具箱原始两份归档、备份说明和对比记录 |
| `starrail-account-switch-20261118-234931/` | 换号后两份原始归档、43 个实时候选文件、三方对比、身份交叉验证和中文结论 |

最新目录中的入口：`分析结论.md`、`comparison.json`、`cross-validation.json` 及各自适用的 SHA-256 校验文件。

原始候选文件和归档含敏感凭据，当前是本机原始调查材料，不宣称已实现产品级加密。不要上传、提交、在对话中输出凭据值或当成公开测试数据。

## 星铁已确认的关键事实

路径根：`/data/user/0/com.miHoYo.hkrpg/`；Android 主用户 0。

1. `shared_prefs/combo_widget.xml` 中 `account` 为 JSON，包含 `aid`、`mid`、`cookieToken`；换号后三个字段均变化。
2. `databases/PORTE_ACCOUNT_PRODUCT.db` 的 `porte_account_table` 从 1 条增加到 2 条，旧行全部字段值原样保留。
3. 换号前当前账号对象匹配旧数据库账号；换号后当前账号对象匹配新增数据库账号。身份匹配已在本机核对，没有输出身份或凭据值。
4. `shared_prefs/porte_sdk_token_PRODUCT.xml` 保留旧键并新增令牌条目；键生成和读取规则尚未确定。
5. `shared_prefs/mihoyo_sdk_preference.xml` 新增 `login_status`；必要性未知。
6. `mhy_plat_porte_crypto.xml`、`mdk_passport_sp.xml`、`porte_sdk_account_PRODUCT.xml`、旧 `mihoyo_account` 数据库本次均未变化。不变不等于没有依赖作用。
7. 两次备份都有相同的 142 个普通文件路径，119 个内容相同、23 个不同。新备份与采集时实时文件有 132 个相同、10 个不同；上述核心账号文件均一致。
8. 工具箱 `user` 备份还含 WebView、遥测、推送等数据，不是最小账号集合；`user_de` 中两个偏好文件本次不变。

当前结论：已区分“当前账号对象”“已保存账号列表”“多条目令牌存储”。尚未证明只替换这些文件即可切换，更未验证最小可恢复集合或独立 App 可调用接口。

## 2026-11-18 结束时的续接计划（保留）

1. 先读取本文件及最新 `分析结论.md`，复用已有归档与差异，不重新要求用户重复登录或备份。
2. 核对 ADB、Root 和手机当前账号状态；不假定重启后或用户手动操作后状态仍相同。
3. 以星铁为当前调查对象，结合手机观察与 APK 分析，追踪 `combo_widget.account` 的读写、清除及刷新调用。
4. 继续追踪 `porte_account_table` 的查询／选中逻辑、令牌键映射、加密上下文、`login_status` 和内存会话依赖。
5. 在调用链与必要条件明确后设计最小验证。恢复或写入实验前保留当前状态，明确目标与回退方式；不直接用完整旧备份覆盖现状。
6. 原神和绝区零仍待机制调查，不将星铁结论自动套用到另外两款游戏。

## 本轮没有做的事

- 没有主动启动、停止游戏，没有恢复、删除或改写手机游戏数据。
- 没有实现账号切换代码，也没有验证账号恢复或切换成功。
- 没有完成备份工具箱完整实现分析；已实际读取并核对其输出归档范围，不能称为完全复现其逻辑。
- 采集是在线只读观察，单文件摘要校验通过不代表跨文件全局事务一致。
- 不改动用户已有 `0i.png`、其他改动或备份工具箱项目。

- 补充（23:22–23:35）：文档总更新与脱敏，并发布 1.0.0 Release。README 重写为最终状态（三款游戏、构建/安装、Release 链接、密钥位置与签名迁移代价）；App 说明文档更新到 1.0.0（三款游戏验证表、已知限制、发布记录）；需求文档加实现状态说明；早期 prototype 文档标注「已被正式 App 取代」；两份 tools 文档与星铁研究文档补「已在 App 落地」说明；原神/绝区零点位记录更新为最终结构并脱敏。文中账号 mid、aid、游戏 UID、设备型号统一替换为 <mid-A>、<aid-A>、UID-A/UID-B、Xiaomi（型号已脱敏）。GitHub Release v1.0.0 已创建并上传 HoyoSwitch-1.0.0.apk。

- 补充（23:25–23:40）：按审查报告修复 8 项 P1 与 2 项 P2，发布 1.1.0，应用名改为「米游账号切换」。P1：① 带名称重复拍摄时先更新内存对象再 rename，清单不再写回旧哈希；② `archive()` 返回空时中止更新，不再删原快照；③ 读取用 [ -e ] && cat，退出码 3 才算缺失，其他失败抛错；④ `restoreAll` 删除快照中 present=false 的多余文件；⑤ SnapshotCrypto.key() 加锁并缓存，避免并行拍摄重复建钥；⑥ 快照写操作统一走进程级 SnapshotStore.LOCK；⑦ 发布包忽略 selftest 附加参数；⑧ --release 生成 debuggable=false 的清单。P2：login_state.py 补 PACKAGE、校验异常也回滚，并新增 2 个回归测试（22 个全部通过）。真机验证：CARDOPS PASS、SELFTEST PASS；带名称拍摄后清单 sha256 与设备文件一致。

- 补充（23:36–23:40）：正式包真机覆盖验证（用户已卸载旧版）。安装 `account-switch-release.apk` 后：版本 1.1.0、名称「米游账号切换」；`run-as` 报 package not debuggable；带 --es selftest cardops 启动不产生任何自检日志与快照（发布包忽略自检参数）；星铁分栏拍摄成功（846ms，10/10），卡片显示当前登录，载荷为 HSN1 加密文件。数据已随卸载清空，需重新登录各游戏拍摄。

- 补充（23:39–23:44）：复核 1.1.0 审查修复时发现三处同类残留，发布 1.1.1。① `readDevice` 改为 [ -e ] && cat：退出码 3 才是缺失，其他读取失败抛错（原先把权限/IO 错误当空内容）；② `restoreHistory` 纳入进程级 LOCK，`archive()` 失败时中止回滚；③ 回滚后同步 snapshot.entries，避免之后重命名写回旧哈希。验证：调试包 CARDOPS PASS；正式包 1.1.1 安装后 `run-as` 被拒、拍摄 833ms 成功。

- 补充（23:47–00:00）：按第二轮审查修复 12 项，发布 1.2.0。P1：① 新增 updateCurrentAccount/updateAccountIfCurrent，识别与更新同锁；② `rename/setCredentials`/切换收尾改为磁盘重读后再写，旧对象不再覆盖新哈希；③ stableRead 持续不一致时抛错，不再保存混合状态；④ 账号库改用 SQLite 查询最新行（临时库文件 + 只读打开），删除残留不会被误判；⑤ 切换时同步 DB 的 journal/WAL/SHM，目标没有就删除；⑥ 必要文件缺失直接拒绝切换。P2：⑦ 回滚删除检查退出码并确认消失；⑧ 加密载荷长度校验；⑨ RootShell stdin 写入移到线程，超时覆盖写；⑩ 内容一致也恢复属主/权限/上下文；⑪ login_state.py 恢复命令参数顺序；⑫ `build.py` 先清空 `build/res`。单测 23 个通过。注：重装正式包后 Root 授权丢失，真机验证待用户重新授权。

- 补充（23:56–00:00）：正式包 1.2.0 真机验证（签名 81a5fc64…，Root 正常）。星铁拍摄 845ms；绝区零分栏识别为「已登录，但不在任何快照中」（SQLite 查询生效）；绝区零连续拍摄两次（793/818ms，同卡更新并生成历史）；历史版本回滚成功——恢复旧清单 createdAt=1795103838946，当前版本归档为 .history/20261119-235718-1795103930837（createdAt=1795103847389）。

- 补充（00:05–00:20）：按第三轮审查修复 10 项，发布 1.3.0。P1：① SQLite 查询成功但空表时返回空，不再回退正则（避免误读删除残留）；② 采集加入 DB 的 -wal/-shm，目标无 WAL 而设备有则拒绝切换；③ 运行中拍摄前后比对账号 mid，变化则整组作废（游戏停止时跳过以保持约 0.9 秒）。P2：④ Device.info() 用 exit 3 表示不存在，权限错误抛错；⑤ PC 恢复先检查残留边车再判断「已匹配」；⑥ chcon 失败抛错，最终校验含 context；⑦ 历史目录用 <id>-<纯数字> 匹配，避免 id 前缀串卡；⑧ 回滚先验证历史清单，保存失败撤回目录交换；⑨ 自检要求注入触发+有写入+报告回滚+字节一致；⑩ 悬浮服务从偏好恢复游戏。验证：单测 23 通过；1.3.0 正式包覆盖安装后 Root 保留，停止状态拍摄 901ms、10/12 文件。

- 补充（00:25–00:40）：按第四轮审查修复 10 项，发布 1.4.0。P1：① updateSnapshotLocked(target, expectedMid) 把待更新账号 mid 绑定进采集前后校验，防「切到 B 后把 B 写进 A 卡」；② 账号库主文件与 journal/WAL/SHM 单命令连读、运行中稳定重读，规避 checkpoint 竞态；③ SQLite 空表即「未登录」，不再回退 token 键。P2：④ PC 边车校验覆盖 mihoyo_account、--only 未选 WAL、`verify --remote`；⑤ Device.info() 解析失败抛错；⑥ 悬浮服务独立 `floating_game` 偏好；⑦ 去重合并迁移被合并卡历史；⑧ command_restore 校验备份哈希；⑨ Activity 销毁后不弹切换框；⑩ 复制账号改布尔标记。验证：单测 24 通过；1.4.0 正式包覆盖安装 Root 保留，绝区零拍摄 1441ms、清单 12 项（journal 存在、WAL/SHM 缺失）。

- 补充（00:43–00:50）：按第五轮审查修复 5 项，发布 1.4.1。P1：① 数据库连读命令改为 `f=0 … cat || f=1 … exit $f`，中途读取失败不再被吞；② 分组采集不再依赖 `accountDb`，所有 .db 与 mihoyo_account 均与边车连读（星铁主库纳入）。P2：③ 历史迁移重名时用纯数字时间戳，isHistoryOf 仍识别；④ PC 恢复先拒绝边车冲突再写入，避免「新主库+旧 WAL」；⑤ 分组读取加显式存在标志，零字节存在文件不再当缺失。验证：单测 26 通过；1.4.1 正式包覆盖安装 Root 保留，星铁拍摄 2017ms、清单 12 项（PORTE db+journal 存在、WAL/SHM 缺失、mihoyo_account 已分组）。

- 补充（00:50–01:00）：按第六轮审查修复 3 项并修复真机发现的 UTF-16 账号库问题，发布 1.4.2。① PC 边车预检跳过「已纳入恢复范围」的边车，完整恢复不再误拦截本应恢复的 journal（新增 2 个测试）；② migrateHistory 返回布尔，迁移失败不再 delete 旧历史；③ 分组协议改长度前缀帧，二进制含分隔符不再截断。真机验证 #3 时发现：账号库是 UTF-16 编码，Android SQLite 读不了（一直报 READONLY_ROLLBACK / no such table），`regexMid` 增加 UTF-16LE/BE 解码，SQLite 失败时按编码扫描恢复账号识别；验证绝区零识别为具体卡片而非 token 回退。

- 补充（01:04–01:10）：按第七轮审查修复 3 项，发布 1.4.3。① 分组分帧去掉 stat -c %s 后多余的 printf '\\n'，内容不再错位；② PC sidecar_issues 只跳过「在恢复范围且 present」的边车，present=false 的旧边车仍检测（新增测试）；③ UTF-16 编码判定改用 SQLite 头 56–59 的 text-encoding 字段，BOM 仅回退。验证：单测 29 通过；绝区零拍摄后快照 DB sha256 与设备一致（20480 字节），分帧无错位。

- 补充（01:10–01:25）：按第八轮审查修复 #2/#3，发布 1.4.4。#2 `regexMid` 改字节级扫描（不再整文件按偶对齐解码），奇数偏移账号可识别；#3 分组命令传播 stat 失败、分帧解析失败/截断抛错不再当缺失。#1 有残余：账号库是非标准 UTF-16 SQLite（UTF-16 魔数头），Android/Python SQLite 均打不开，无法读有效行区分删除残留；现仍以最新时间戳字节扫描回退，库清空但有删除残留时可能误判，彻底修复需内嵌 UTF-16 支持或自写 b-tree 遍历。验证：单测 29 通过；绝区零识别正常无回归。

- 补充（01:20–01:30）：#1 采用工作量小的缓解方案，发布 1.4.5。DB 识别结果要求活动 token 佐证：删除账号无 token，字节扫描出的删除残留不再误判为当前；修正 token 键名（\<mid>_porte_cookie_token_key\，mid 已含 \_mhy\）与 \	okenMid\（返回完整 mid）。真机验证绝区零识别正常无回归，单测 29 通过。彻底区分删除残留与活动行仍需 UTF-16 SQLite 读取器，已记录为已知限制。

- 补充（01:30–01:40）：修复第九轮 P1/P2，发布 1.4.6。字节扫描改返回按时间戳降序候选列表；设备识别与快照识别均改为遍历候选选第一个有 token 的（`hasLiveToken`/`hasSnapshotToken`），删除残留即使时间戳更大也不选中；`readAccountMid` 接入 token 交叉校验，去重/匹配不再把已删除账号当有效。真机验证绝区零识别正常无回归，单测 29 通过。

- 补充（12:28–12:40）：卡片/日志交互重构，发布 1.5.0。① 切号后自动滚动到当前登录卡片；② hero 文案（切号轻一点+副标题）移入滚动区随内容滚动，横屏重排同步修正；③ 卡片操作时日志移到当前卡片下方并锁定滚动，结束后动效回到底部解锁；④ 操作时一屏内上卡片下日志；⑤ 固定排序模式下卡片 ↑↓ 手动调序并持久化；⑥ 排序默认按最后操作时间、可选固定顺序（持久化）；⑦ 排序/位置不影响操作聚焦。真机验证通过。

- 补充（13:00–13:10）：修复 1.5.0 交互 7 项，发布 1.5.1。① 日志回位改用 `logHome`（竖屏 content / 横屏右列），横屏操作后日志不再消失；② 切分栏重新加载固定顺序；③ `focusCard` 滚动到目标卡；④ `ensureFixedOrder` 清理删除 ID；⑤ `activityTime` 取 max(lastUsedAt, createdAt)；⑥ `seedFixedOrder` 按操作时间降序；⑦ 启动同步排序按钮文案。真机验证重启后固定模式按钮文案正确。

- 补充（13:00–13:20）：修复 1.5.1 复审 3 项，发布 1.5.2。① 固定顺序排序/维护移到主线程 main.post（受 generation 守卫），迟到后台刷新不再覆盖新分栏顺序；② restoreLogToBottom 空父容器空判，刷新重建列表后聚焦态重新插回日志，避免 NPE；③ 横屏左右 ScrollView 也挂滚动拦截。真机验证基本 UI 正常。

- 补充（13:10–13:20）：修复 1.5.2 复审 2 项，发布 1.5.3。① `refresh()` 的目标游戏与刷新序号改在主线程捕获（`main.post` 包裹），后台操作触发的刷新不再用旧游戏/迟到序号覆盖新分栏卡片列表与固定顺序；② 聚焦期间重排后视口按目标卡 ID 重新定位，不再恢复重排前像素位置。真机验证基本 UI 正常。

- 补充（13:40–13:50）：修复分栏切换竞态，发布 1.5.4。结果回调在校验刷新序号之外，同时校验「结果所属分栏 == 当前分栏」（\selected != game\ 即丢弃），消除旧刷新覆盖新手动排序的窗口；\game\/\selected\ 均指向静态单例，引用比较可靠。真机验证基本 UI 正常。

- 补充（13:50–14:00）：修复分栏切换操作窗口，发布 1.5.5。\selectGame\ 立即高亮新分栏、状态行显示「正在加载 X…」、禁用拍摄/启动按钮、清空旧卡片；新数据到达前无法误触新游戏操作或旧卡片入口，刷新完成后恢复按钮。真机验证切到原神后状态正确显示原神。

- 补充（13:52–14:00）：修复首次切「固定顺序」可能卡主线程，发布 1.5.6。\	oggleSort\ 不再在点击回调里 \store.list()\，固定顺序改由刷新结果阶段用已读取的 \listed\ 初始化（\seedFixedOrderFrom\，按操作时间降序），且在「刷新序号+分栏」双重校验之后，既避免阻塞主线程又不会写错分栏。

- 补充（14:00–14:10）：刷新路径 I/O 移出主线程，发布 1.5.7。后台线程预计算每张卡 `accountMid` 与 `decryptable`（`midById`/`readableById`）随清单传回；主线程 `match()` 与 `renderCards()` 只消费预计算结果，不再逐卡调用 `store.accountMid`/`store.decryptable`；后台切换确认路径保留按需计算（二参重载）。真机验证状态正常。

- 补充（14:20–14:30）：刷新链路与 PC 工具重构，发布 1.6.0。新增 `SnapshotStore.RefreshData` 与 `readRefreshData()` 统一后台读取；`MainActivity` 用 `displayedData`/`refreshInFlight`/`pageResumed` 管理刷新生命周期；`FloatingService` 增加快照观察者，悬浮更新后自动刷新对应分栏；PC 工具 `device.py` 写入改临时文件+push+清理、`sidecar_issues` 增 `pending_writes`。单测 33 通过，真机基本 UI 正常。

- 补充（14:50–15:00）：加固（用户修复），发布 1.6.1。`GameProfile.launch()` 校验 `am start -W` 的 Status:ok；`SnapshotStore` 回滚前整组校验、属主/权限元数据校验、DB 分帧解析更严格；PC 工具 `snapshot.py` 的 `inspect_local` 保留恢复字节并校验本地副本。单测 34 通过。

- 补充（审查轮 1）：多路只读审查后修复 SnapshotStore/MainActivity/FloatingService/RootShell/build.py 一批真实缺陷：① captureLocked 先校验账号后写 manifest，识别失败 fail-closed；② dbCandidateMids 的 queried 仅在完整读取后置位；③ 字节回退扫描 db+wal+journal；④ tokenMid 多 key 时返回未知；⑤ decryptable 不再因首个 xml 坏就误判、无负载判不可读；⑥ readManifest 校验条目路径不越界；⑦ rename 拒绝保留名；⑧ 进程级 busy + current，旋转后操作完成仍落到新页面；⑨ 失效卡更新受 cardActionsAvailable 约束；⑩ 密码错误弹窗改自绘并纳入 visibleDialog；⑪ 刷新失败提供页面内重试；⑫ 悬浮按钮配置变化后重新夹取；⑬ RootShell 超时关闭管道并带出部分输出；⑭ build.py 发布前校验证书指纹、失败自动清理中间产物；⑮ 文档更正密码备注加密方式（本地密钥而非 Keystore）。mergeHistory 保留策略经测试确认，改为修正注释而非改行为。待下一轮：snapshot.py 恢复事务性与半成品清理、device.py 明文中转。

- 补充（审查轮 1 续）：device.py 写入改为经 adb shell 的 su -c "cat > path" 从 stdin 流式写入，不再把明文凭据中转 /data/local/tmp（真机验证二进制字节一致），并更新对应测试。剩余待修：snapshot.py 恢复事务性（主库与 WAL/journal 整组）与 capture 半成品目录清理。

- 补充（审查轮 2）：① snapshot.py 恢复写入抽出 `_apply_restore`，异常/中断时从 safety 快照自动回滚（`_rollback=True` 防止递归），失败时明确提示可能处于混合状态；② capture 改为写 `<record>.partial` 暂存目录，成功后 rename，失败清理，避免残留无 manifest 的半成品；③ readRefreshData 复用 dedupeAccounts 已解出的 id→mid，去掉登录态下每卡重复解密/SQLite；④ 新增 3 个 Python 回归测试（中断回滚、capture 暂存清理、stdin 写入）。当前 44 项 starrail 测试、8 项 app 测试、SnapshotSafety/Reorder/CardActionWidths Java 回归均通过。

- 补充（审查轮 2 续，复核修正）：复核发现上一步 device.py 走 `adb shell` 原始 stdin 在 Windows 是文本模式（0x1A 截断、CRLF 改写），会把数据库写坏。已改为 base64 经 stdin 远端 `base64 -d` 解码写入，真机用 0..255 全字节 1024B 验证字节完全一致；写坏风险消除。另：restore 的校验失败改为 `RestoreAbort` 并触发回滚；回滚模式跳过 sidecar 预检、并删除安全快照中记为「不存在」的多余文件；capture staging 改为唯一临时目录避免并发覆盖；RootShell 超时不再关闭 stdin（避免写线程监视器阻塞），并移除超时消息里的部分输出以免泄露凭据。当前：44 项 starrail + 8 项 app Python 测试、4 项 Java 回归（SnapshotSafety/Reorder/CardActionWidths/LocalPasswordCrypto）与 debug/release 构建全部通过。

- 补充（审查轮 3，最终复核）：独立复核最新改动，确认 device.py base64 写入（含路径注入/二进制/trace）、capture 唯一暂存、回滚不递归、RootShell 超时、SnapshotStore dedupe 复用、build.py 证书校验均无回归；发现并修复 1 项真实缺陷：回滚路径在「只有 extra 文件差异」时提前返回并误报 rollback verified，导致残留旧 WAL/sidecar；现已把 extra 纳入回滚待处理项并新增回归测试。另加两项加固：设备缺 base64 时先探测再写（避免先截断目标文件）、写入失败信息回退到 stdout。最终：45 项 starrail + 8 项 app Python 测试、4 项 Java 回归、debug/release 构建与真机 0..255 全字节往返全部通过。

- 补充（全量审查轮，三路独立只读审查）：修复 8 项真实缺陷：①【高】切换确认框在页面重建时被 dismiss() 而不触发 cancel 回调，静态 busy 永不复位导致整页死锁——showConfirm 改用 OnDismissListener + confirmed 标记，取消/重建/返回都只复位一次；② 刷新线程只捕 RuntimeException，Error 会让 refreshInFlight 永久卡 true——改捕 Throwable；③ 卡片菜单/切换排序/上下移动未受 busy 约束（输入被静默丢弃、按旧数据重排写坏 fixedOrder）——加门禁；④ history() 未取 LOCK，与后台 publish/prune 并发读到不一致列表——纳入 LOCK；⑤ 用户拍摄可用内部保留名建卡，随后被 pruneNamed 删除——captureAccount 增加保留名校验；⑥ captureAccount/snapshotCurrentAccount 更新卡片时传 null expectedMid，识别→采集窗口换号会写错卡——传当前 mid；⑦ dbCandidateMids 的 SQLite 分支只回最新一行，破坏「跳过无 token 候选」契约——返回全部候选；⑧ capture 失败清理忽略 awaitTermination，可能与仍在跑的 worker 竞争——未排空则交给 cleanupLocked；另修：manifest 路径校验补已知包名、present 边车读失败改为 fail-closed（readAccountMid/snapshotBytes）、SnapshotCrypto 校验 IV 长度、UiSettings 偏好类型异常防御、文档同步（失效卡行为/偏好键名/构建中间文件）。
- 补充（全量审查轮，PC 工具 P1）：真机确认 `adb exec-out` 不回传退出码且把 stderr 并入 stdout，导致 Device.info 对不存在文件抛错、read 把 cat 错误文本当内容。已将控制流改走 `adb shell`（退出码可见），二进制读仍用 `exec-out` 并加缺失标记检测；新增 4 个传输层回归测试；真机验证 info/read/root/write 与 `snapshot.py diff` 恢复正常。当前 49 项 starrail + 15 项 app Python 测试、Java 回归（含 CredentialEdit/DialogWidth）与 debug/release 构建全部通过。

- 补充（全量审查轮续）：新增 `LockableScrollView`，聚焦期间真正禁用账号区滚动（原 `setOnTouchListener` 只对空白区域生效，卡片上拖动仍会滚走焦点视图）；竖屏与横屏右列都换用该类，聚焦/解除时切换锁定；拖拽排序不受影响（拖拽时 `cardOpActive` 为 false）。已在真机安装 release 并确认页面、卡片、状态行正常。

- 补充（第二次全量审查）：①【P2】上一轮 showConfirm 的 dismiss 修复被 showDialog 的 setOnDismissListener 覆盖，实际仍会卡死 bus——改为 DialogState（每对话框独立状态）+ showDialog 重载，取消/返回/重建只执行一次 cancel；②【P2】PC 工具回滚会被自身「游戏运行中」检查挡掉——回滚模式跳过该检查；capture 结束前复查 pid 并拒绝空快照；③【P2】device.write 改为两阶段（先解码到同名 .hsw-tmp，再 cat 覆盖目标），中断不再截断游戏数据库；④【P2】restore 对跨设备快照给出 serial 警告；⑤【P3】set_metadata 改 chown && chmod；⑥ 文档同步：Root 失败原因位置、卡片更新入口、卡片信息、账号密码入口、构建中间文件与证书校验范围、PROGRESS 增补 v1.7.5（未发布）条目并更新同步日期。真机复验 write 两阶段与 info/read；49 项 starrail + 15 项 app 测试通过。

- 补充（第二次全量审查 续）：① history() 保留写锁但改到后台线程加载（避免主线程被 root I/O 卡住导致 ANR）；② switchToLocked 改为 catch Throwable，写入阶段的非受检异常也会触发回滚；③ 悬浮按钮补 OnClickListener 并在 ACTION_UP 调 performClick，TalkBack/键盘可用；④ capture 结束前复查 pid、拒绝空快照；⑤ restore/回滚对跨设备 serial 告警；⑥ device.write 两阶段写入（.hsw-tmp 后再覆盖），set_metadata 改 chown && chmod。待办（已记录未改）：detectCurrentLocked 的 DB+边车读取无一致性重试（极端 checkpoint 窗口可能误判）；confirmSwitch worker 无 finally（Error 时 busy 可能滞留）。

- 补充（收尾）两项待办已修：① detectCurrentLocked 改用 readDbGroup 分帧读取（一帧内含主库+journal/wal/shm），游戏运行时做两遍稳定性校验、不稳定则回退单遍，避免 checkpoint 窗口把旧账号当当前账号；真机验证仍正确识别当前账号。② confirmSwitch worker 增加 handedOff 标记与 finally，异常/Error 时必定复位 busy，只有交给确认框才保持占用。最终验证：49 项 starrail + 15 项 app Python 测试、Java 回归（SnapshotSafety/CredentialEdit/DialogWidth/LocalPasswordCrypto）与 debug/release 构建（证书指纹校验）全部通过。
