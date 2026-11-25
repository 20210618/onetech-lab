# TyporaPicture

Typora 图床仓库：为 Typora 提供自定义图片上传脚本，图片上传至 [SM.MS](https://smms.app) 图床并同步备份到本仓库，Markdown 中插入的是图床外链，本地无需保存图片副本。

## 功能特性

- **SM.MS 图床上传**：通过 SM.MS API v2 上传图片，返回 `s2.loli.net` 外链
- **GitHub 备份**：上传成功后，图片以 Base64 方式推送到本仓库，按 `年/月/日` 目录自动归档
- **上传日志**：上传失败的图片路径会记录到 `upload_history.log`，便于排查
- **多图床 API 参考**：`API.sh` 中收录了 Gitee、GitHub、又拍云（upyun）等图床的上传 API 调用示例

## 目录结构

```
├── sh/
│   ├── start.sh          # 上传入口脚本（Typora 调用的自定义命令）
│   └── asserts/
│       ├── smms.sh       # SM.MS 图床上传逻辑
│       ├── Github.sh     # GitHub 仓库备份逻辑
│       └── API.sh        # Gitee / GitHub / 又拍云 API 调用示例
├── smms.app/             # SM.MS 图床图片的本地归档（年/月/日）
├── test/                 # 测试模式上传的备份图片
└── version-1.0/          # 正式模式上传的备份图片
```

## 工作原理

```mermaid
graph LR
    A["Typora 插入图片"] --> B["start.sh"]
    B --> C["smms.sh 上传至 SM.MS"]
    C -->|成功| D["Github.sh 备份到本仓库"]
    D --> E["返回图床外链插入 Markdown"]
    C -->|失败| F["写入 upload_history.log"]
```

`start.sh` 作为 Typora 的自定义上传命令，接收 Typora 传入的图片路径，流程如下：

1. 调用 `smms.sh` 将图片上传到 SM.MS 图床；
2. 上传成功后，从返回的 URL 中提取文件名，调用 `Github.sh` 将图片备份到本仓库；
3. 将 SM.MS 外链输出给 Typora，Typora 用它替换 Markdown 中的本地图片路径；
4. 若 SM.MS 上传失败，则将图片路径追加到上传失败日志中。

## 配置方法

### 1. 填写 Token

编辑 `sh/start.sh`，填入你的 SM.MS 和 GitHub Token：

```bash
isCheck=yes                                  # yes: 备份到 test 目录；no: 备份到 version-1.0 目录
smms_token=你的SM.MS Token
github_token="Bearer 你的GitHub Token"
```

- SM.MS Token：登录 https://smms.app 后在 Dashboard → API Token 中获取
- GitHub Token：需具备 `repo` 权限，用于调用 GitHub Contents API 推送备份图片

### 2. 修改脚本内部路径

脚本中硬编码了脚本所在目录（当前为 `/d/markdown`），请根据实际情况修改 `start.sh` 与 `smms.sh` 中的路径，并确认 `Github.sh` 中的仓库信息：

```bash
owner=onetech17
repo=TyporaPicture
```

### 3. 配置 Typora

打开 Typora → 偏好设置 → 图像：

- 上传服务选择：**Custom Command（自定义命令）**
- 命令填写：`bash /path/to/sh/start.sh`
- 点击「验证图片上传选项」测试是否配置成功

## 使用说明

配置完成后，在 Typora 中粘贴或插入图片时会自动触发上传；也可以通过「格式 → 图像 → 上传所有本地图片」批量上传文档中的本地图片。

## License

[MIT](./LICENSE)
