<div align="center">

<img src="https://raw.githubusercontent.com/red-fox-yj/MarkDownPic/master/typora/20210405202328.png" width="96" alt="OpenGift" />

# OpenGift

**从个人偏好出发，探索礼物推荐**

一个集 Android 应用、推荐模型与 Python 服务于一体的实验项目。

![Android](https://img.shields.io/badge/Android-Java-3ddc84?style=flat-square)
![Python](https://img.shields.io/badge/Python-Model_%26_API-3776ab?style=flat-square)
![FastAPI](https://img.shields.io/badge/API-FastAPI-009688?style=flat-square)
![Models](https://img.shields.io/badge/Models-RBM_%2B_BP-8b5cf6?style=flat-square)

[项目预览](#项目预览) · [下载 APK](#下载-apk) · [开发指南](#开发指南) · [模型与数据](#模型与数据)

</div>

---

## 项目预览

<p align="center">
  <img src="docs/assets/opengift-app-demo.gif" width="360" alt="OpenGift App 实际操作演示：启动、选择送礼对象、年龄、颜色和兴趣，生成礼物推荐" />
</p>
<p align="center"><sub>原版 APK · Android 10 模拟器实录 · 约 28 秒</sub></p>

**偏好输入 → 模型推荐 → 礼物类别**

项目结合年龄、性别、兴趣与颜色偏好，探索洗护、数码、食品、鲜花等 **16 类礼物**的推荐。当前定位为学习与实验，推荐效果尚未经过独立验证。

演示使用内置模型完成离线问卷与基础推荐；账户登录、历史偏好与在线模型下载不在本次演示范围内。

| 模块 | 主要内容 |
| :--- | :--- |
| **Android 客户端** | 偏好问卷、礼物推荐列表、模型参数下载与账户界面 |
| **推荐模型** | RBM、BP 神经网络、A / B1 / B2 / B3 模型及参数组合 |
| **Python 服务** | FastAPI、WebSocket 消息处理、邮件验证码与模型下载 |

## 下载 APK

### [↓ OpenGift 1.0.3.apk](Source/Android/app/release/OpenGift%201.0.3.apk)

保留原始安装包，方便查看历史版本。

> **历史构建**：此 APK 未包含当前源码的脱敏修改，可能保留旧服务地址和凭据。使用前请确认旧凭据已撤销；旧后端是否可用不作保证。它不是当前源码重新编译的发行版。

## 开发指南

### 服务端

需要 **Python、MySQL、Redis**。从仓库根目录开始：

```bash
cd Source/Server
python -m venv .venv
source .venv/bin/activate
pip install fastapi uvicorn websockets pymysql redis
```

启动前，通过终端或 IDE 运行配置设置环境变量：

| 变量 | 用途 | 默认值 |
| :--- | :--- | :--- |
| `DB_USER` | 数据库账号 | 必填 |
| `DB_PASSWORD` | 数据库密码 | 必填 |
| `DB_HOST` | 数据库主机 | `localhost` |
| `DB_PORT` | 数据库端口 | `3306` |
| `DB_NAME` | 数据库名称 | `opengift` |
| `SMTP_FROM` | 发信邮箱 | 必填 |
| `SMTP_PASSWORD` | 邮箱 SMTP 授权码 | 必填 |

配置完成后启动：

```bash
python main.py
```

服务默认监听 **8001**。Redis 使用本机 **6379**，邮件服务器为 `smtp.163.com`；发信邮箱与授权码须匹配。

| 接口 | 用途 |
| :--- | :--- |
| `GET /` | 欢迎页面 |
| `GET /model_params` | 下载 `params.json` 模型参数 |
| `WebSocket /wss` | 账户与验证码消息处理 |

> 仓库不含完整数据库迁移，账户功能需要自行准备 `USER` 表。Python 不会自动加载 `.env` 文件。

### Android 客户端

1. 用 **Android Studio** 打开 [`Source/Android`](Source/Android)。
2. 按 Gradle 配置安装 SDK 并同步依赖：当前 `compileSdk` / `targetSdk` 为 **29**，`minSdk` 为 **21**。
3. 在 [`MyApplication.java`](Source/Android/app/src/main/java/com/example/OpenGift/MyApplication.java) 中设置服务地址。
4. 选择模拟器或真机进行构建与调试。

| 运行方式 | 服务地址 |
| :--- | :--- |
| Android 模拟器 | 默认 `10.0.2.2:8001`，指向开发机 |
| Android 真机 | 改为真机可访问的开发机局域网地址 |

**当前源码的账户功能需要继续改造。** 原有客户端数据库直连已禁用，影响登录、注册检查、找回密码检查及部分用户和礼物操作。恢复这些能力需实现服务端认证接口，不应将数据库凭据重新打包进 APK。

历史 Android / Python 依赖尚未完成当前工具链兼容性验证，构建时可能需要迁移。

## 模型与数据

| 阅读入口 | 内容 |
| :--- | :--- |
| [`constant.py`](Source/Model/constant.py) | 输入特征与 16 类礼物标签 |
| [`training/`](Source/Model/training) | A、B1 / B2 / B3 模型训练与参数组合 |
| [`models/`](Source/Model/models) | 已保存的实验参数 |
| [`samples/`](Source/Model/samples) | 数值训练与测试样本 |
| [`docs/`](Source/Model/docs) | 算法说明与实验笔记 |

原始调查 CSV 已从当前版本移除。重新提取训练数据时，请准备获得授权的数据；保留的数值样本与模型参数仅供实验，不代表已完成匿名性审计。

## 代码导航

```text
OpenGift/
└── Source/
    ├── Android/          # Android Studio 项目
    │   └── app/release/  # 历史 APK
    ├── Model/
    │   ├── docs/         # 算法与实验笔记
    │   ├── models/       # 模型参数
    │   ├── samples/      # 数值样本
    │   └── training/     # 训练代码
    └── Server/           # FastAPI 服务与消息处理
```

## 使用与维护

<details>
<summary><strong>安全边界与已知限制</strong></summary>

- 当前源码已移除数据库密码和邮件授权码，并关闭验证码与原始 WebSocket 消息日志。
- Git 历史和保留的旧 APK 可能包含旧凭据；必须通过撤销或轮换使其失效。
- 账户模块仍采用历史密码处理与明文传输设计。公网部署前需补齐服务端认证、密码安全存储、TLS、验证码限流和授权检查。
- 本次脱敏不等于完成安全重构，也不保证旧安装包与当前服务端完全兼容。

</details>

**授权说明**：仓库目前未附带 `LICENSE`，使用和再分发前请与维护者确认授权。

---

<p align="center"><sub>Built by <a href="https://github.com/red-fox-yj">red-fox-yj</a> · 相关项目：<a href="https://github.com/red-fox-yj/Pikachu-Public">Pikachu</a></sub></p>
