# OpenGift

![OpenGift 展示图](https://raw.githubusercontent.com/red-fox-yj/MarkDownPic/master/typora/20210405202328.png)

基于用户偏好进行礼物类别推荐的实验项目，包含 Android 客户端、Python 模型训练代码与 FastAPI 服务。

## 项目结构

| 目录 | 内容 |
| --- | --- |
| Source/Android | Java Android 应用，包含问卷、推荐列表与模型下载 |
| Source/Model | RBM、BP 神经网络训练、参数与算法笔记 |
| Source/Server | FastAPI / WebSocket 服务、账户与邮件验证码处理 |

模型覆盖洗护、数码、食品、鲜花等 16 类礼物；特征包括年龄、性别、兴趣与颜色偏好。推荐结果用于学习和演示，不代表效果已得到独立验证。

## 服务端开发

需要 Python、MySQL、Redis。建议使用独立虚拟环境：
```sh
cd Source/Server
python -m venv .venv
source .venv/bin/activate
pip install fastapi uvicorn websockets pymysql redis
python main.py
```
启动前在进程环境中设置 DB_USER、DB_PASSWORD、SMTP_FROM、SMTP_PASSWORD；可通过 DB_HOST、DB_PORT、DB_NAME 设置数据库，默认 localhost:3306/opengift。Redis 当前使用本机 6379，邮件服务器为 smtp.163.com。环境文件不会被 Python 自动加载。

服务监听 8001：
- GET /：欢迎页面。
- GET /model_params：下载 params.json。
- WebSocket /wss：处理账户和验证码消息。

仓库不含完整数据库迁移，账户功能需要自行准备 USER 表。SMTP_FROM 与授权码应属于同一邮箱。

## Android

使用 Android Studio 打开 Source/Android，按项目 Gradle 配置安装 SDK 并同步依赖。历史构建依赖可能需要迁移；尚未验证当前工具链兼容性。

模拟器默认服务地址为 10.0.2.2:8001，可在 MyApplication.java 中修改。真机需使用开发机局域网地址。公开版本已禁用原有客户端数据库直连（包括登录、注册检查、找回密码检查及部分用户和礼物操作）：不要把数据库凭据重新写入 APK，应先实现服务端认证接口。

## 模型与数据

Source/Model/training 下包含 A 模型、B1/B2/B3 模型及参数组合代码；具体标签见 constant.py，算法说明见 docs。

原始调查 CSV 已从当前版本移除，避免公开问卷来源与受访者信息。重新提取训练数据需自行准备获得授权的数据；现存数值训练样本与模型参数仅供实验使用，不能视为已完成匿名性审计。

## 安全与维护范围

已移除公开配置中的数据库密码、邮件授权码，并关闭验证码与 WebSocket 原始消息日志。历史提交仍可能包含旧数据，必须轮换已公开凭据并单独清理历史。

账户模块仍使用历史密码处理与明文传输设计；部署到公网前需完成服务端认证、密码安全存储、TLS、验证码限流及授权检查。本次脱敏不等于完成安全重构。

当前未附带 LICENSE；使用和再分发前请与维护者确认授权。

## 已编译 APK

仓库保留 [OpenGift 1.0.3.apk](Source/Android/app/release/OpenGift%201.0.3.apk)。这是历史构建，未包含本次源码脱敏修改，可能包含旧服务地址和凭据；使用前应确保旧凭据已撤销。
