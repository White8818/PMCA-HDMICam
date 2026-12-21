# HDMI 监视器（PMCA-HDMICam 汉化版）

[English](README.md) | **简体中文**

面向索尼相机的 PMCA（PlayMemories Camera Apps）应用，基于 [dired/PMCA-HDMICam](https://github.com/dired/PMCA-HDMICam) 与 [ma1co/OpenMemories-Framework](https://github.com/ma1co/OpenMemories-Framework)。核心功能是让支持 PMCA 的索尼相机通过 HDMI 输出**无菜单、无文字叠加的干净画面**，可直接接 HDMI 采集卡当监视器或摄像头使用，同时规避部分机型在 HDMI 输出时出现的 **E:62:10** 报错。

## 本分支改动

- **完整简体中文汉化** —— 主菜单、页面标题、设备信息、按键事件、显示信息、Wi-Fi / Wi-Fi 直连状态提示、照片回放与安装结果提示均已翻译为中文。
- **应用改名** —— 应用名与主菜单标题改为「**HDMI 监视器**」（`app_name`、`title_activity_main`、`pmca-source.yaml`），包名 `com.github.dired.pmcahdmicam` 保持不变，可直接覆盖安装旧版。
- **版本号回退** —— 仓库没有 git 标签时，`versionName` 回退为 `v0.2`，不再生成 `...-null.51.apk` 这样的文件名。

## 功能列表（主菜单）

| 菜单项 | 说明 |
| --- | --- |
| HDMI 监视器 | 打开相机预览并输出干净 HDMI 画面（核心功能） |
| 按键事件 | 实时显示相机按键 / 拨轮的按下与松开事件 |
| 设备信息 | 读取相机型号、品牌、序列号、固件、Android 版本等信息 |
| 时间 | 显示相机当前日期时间与时区 |
| 网络 | 打开 Wi-Fi 并启动内置 HTTP 服务 |
| Wi-Fi 设置 | 打开系统 Wi-Fi 设置页 |
| Wi-Fi 直连 | 启动 Wi-Fi Direct 群组并显示 SSID / 密码 |
| 显示 | 查看当前输出屏幕与帧缓冲区分辨率，确认键切换输出目标 |
| 指示灯 | 测试机身指示灯（对焦键点亮对焦灯，确认键循环切换卡片灯模式） |
| 照片回放 | 浏览存储卡中的照片，确认键查看大图 |
| 安装 | 安装存储卡 `PMCADEMO` 目录下的 `.spk` 安装包 |

> 进入「HDMI 监视器」后可半按快门对焦、全按快门拍照、拨轮变焦、按删除键（垃圾桶）退出。

## 安装

1. 用 USB 连接相机并开机。
2. 用 [Sony-PMCA-RE](https://github.com/ma1co/Sony-PMCA-RE) 的 `pmca-gui`，或 [pmca-re-reloaded](https://github.com/masterflai/pmca-re-reloaded)，选择下方 APK 安装。
3. 安装完成后拔掉 USB，在相机菜单 → 应用程序列表中启动「HDMI 监视器」，选择第一项「HDMI 监视器」即可。

## 从源码构建（macOS）

环境要求：JDK 17、Android SDK（`platforms;android-28`、`build-tools;30.0.3`）。

```bash
export JAVA_HOME=/path/to/jdk-17
export ANDROID_HOME=$HOME/Library/Android/sdk
./gradlew assembleDebug
```

生成文件位于 `app/build/outputs/apk/debug/com.github.dired.pmcahdmicam-v0.2.51.apk`（版本号取 git 提交数），使用调试签名，可直接安装到相机。

## 支持的相机

支持所有搭载 OpenMemories-Framework 的索尼机型（A7 系列、A5000/A5100/A6000/A6300、HX60/HX90/HX400V、RX100M3/M4、RX10M2/M3、NEX 系列等），完整列表见英文 README 的 *Supported devices* 一节。

## 已知限制

- 进入干净 HDMI 输出后，无法再在相机上调整 ISO 等拍摄参数，只能变焦、半按对焦和拍照。
- 部分机型（例如 HX400V）的 HDMI 输出分辨率被固件限制为 4:3，且低于正常录像分辨率。
- 本工具仅供个人使用与学习，请遵守当地法规。