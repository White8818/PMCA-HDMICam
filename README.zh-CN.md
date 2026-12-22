# HDMI 监视器（PMCA-HDMICam 精简汉化版）

[English](README.md) | **简体中文**

面向索尼相机的 PMCA（PlayMemories Camera Apps）应用，基于 [dired/PMCA-HDMICam](https://github.com/dired/PMCA-HDMICam) 与 [ma1co/OpenMemories-Framework](https://github.com/ma1co/OpenMemories-Framework)。打开应用即进入相机预览并输出**无菜单、无文字叠加的干净 HDMI 画面**，可直接接 HDMI 采集卡当监视器或摄像头使用，同时规避部分机型在 HDMI 输出时出现的 **E:62:10** 报错。

## 本分支改动

- **只保留 HDMI 监视器功能** —— 删除了原版的主菜单及其他功能页（按键事件、设备信息、时间、网络、Wi-Fi 设置、Wi-Fi 直连、显示、指示灯、照片回放、查看图片、安装）及其代码、布局、权限和 HTTP 服务依赖。
- **打开即用** —— `CameraActivity` 直接作为启动入口（`MAIN` / `LAUNCHER`），在相机「应用程序列表」中点开「HDMI 监视器」即进入监视画面，不再需要选择菜单项。
- **精简权限** —— 仅保留 `CAMERA` 与 `WRITE_EXTERNAL_STORAGE`。
- **简体中文与改名** —— 应用名改为「HDMI 监视器」；应用内已无菜单文字，APK 体积由约 75 KB 降至约 39 KB。
- **新图标** —— 黑底白线相机 + 橙色 HDMI 插头向右侧输出，替换了原来的系统相机默认图标（主图见 `icons/icon_1024.png`）。
- **版本号回退** —— 仓库没有 git 标签时，`versionName` 回退为 `v0.2`，不再生成 `...-null.xx.apk` 这样的文件名。
- **MENU 键退出（v0.4）** —— 退出应用的按键由删除键（垃圾桶图标）改为相机上的 MENU 键；按 MENU 时同时拦截系统菜单，不会弹出相机菜单。

## 使用

1. 用 USB 连接相机并开机。
2. 用 [索尼 PMCA 助手（Sony-PMCA-RE 汉化 fork）](https://github.com/White8818/Sony-PMCA-RE) 的 `pmca-gui`，或 [pmca-re-reloaded](https://github.com/masterflai/pmca-re-reloaded)，选择下方 APK 安装。
3. 安装完成后拔掉 USB，在相机菜单 → 应用程序列表中启动「HDMI 监视器」，即直接进入干净 HDMI 输出。

进入后可执行的操作：

- 变焦
- 半按快门对焦
- 全按快门拍照（照片保存到存储卡）
- 按 **MENU** 键退出应用（删除键不再退出）

> 如果在监视模式下直接关机，下次从应用程序列表启动「HDMI 监视器」会直接进入监视画面。

## 从源码构建（macOS）

环境要求：JDK 17、Android SDK（`platforms;android-28`、`build-tools;30.0.3`）。

```bash
export JAVA_HOME=/path/to/jdk-17
export ANDROID_HOME=$HOME/Library/Android/sdk
./gradlew assembleDebug
```

生成文件位于 `app/build/outputs/apk/debug/`，文件名形如 `com.github.dired.pmcahdmicam-v0.2.53.apk`（末尾数字为 git 提交数），使用调试签名，可直接安装到相机。

## 支持的相机

支持所有搭载 OpenMemories-Framework 的索尼机型（A7 系列、A5000/A5100/A6000/A6300、HX60/HX90/HX400V、RX100M3/M4、RX10M2/M3、NEX 系列等），完整列表见英文 README 的 *Supported devices* 一节。

## 已知限制

- 进入干净 HDMI 输出后，无法再在相机上调整 ISO 等拍摄参数，只能变焦、半按对焦和拍照。
- 部分机型（例如 HX400V）的 HDMI 输出分辨率被固件限制为 4:3，且低于正常录像分辨率。
- 本工具仅供个人使用与学习，请遵守当地法规。