# wechat-posts

记录微信公众号 **OneTech** 的内容存档，分为文章（`articles`）与公众号贴图（`image-posts`）两类。每个内容条目一个独立目录，包含正文/文案、预览页、图片素材和元数据，便于后续生成列表、索引或搜索。

## 目录结构

```text
wechat-posts/
└── onetech/                              # 公众号名称（全小写）
    ├── articles/                         # 内容类型：文章
    │   └── 2026/                         # 年
    │       └── 10/                       # 月
    │           └── 2026-10-13-shouji-guobu-shuang11/
    │               ├── metadata.json
    │               ├── body.html
    │               ├── index.html
    │               └── assets/
    │                   └── cover.jpg
    ├── image-posts/                      # 内容类型：公众号贴图
    │   └── 2026/
    │       └── 11/
    │           └── 2026-11-10-chess-room-close/
    │               ├── metadata.json
    │               ├── body.html         # 贴图文案
    │               ├── index.html        # 贴图预览页
    │               └── assets/
    │                   ├── cover.jpg
    │                   ├── 01.jpg
    │                   ├── 02.jpg
    │                   └── 03.jpg
    └── OneTech运营方案-AI版.md
```

## 规则约定

### 1. 分层与命名规则

- 第一级：公众号名称，**全小写**（如 `onetech`），未来多公众号时平级新增。
- 第二级：内容类型，固定为 `articles`（文章）或 `image-posts`（公众号贴图）。
- 第三级：年份（如 `2026`）。
- 第四级：月份（如 `10`，两位数字，不足补零）。
- 条目目录：`{YYYY-MM-DD}-{slug}`，使用**完整发布日期**加英文短横线小写标识。
    - 示例：`2026-10-10-fudan-longevity-3-habits`
    - 目录名即条目唯一 ID，`metadata.json` 的 `slug` 字段必须与目录名一致。
- 所有目录名、文件名一律小写，单词间用短横线连接。

### 2. 每个条目的固定文件

| 文件                            | 文章 | 贴图 | 说明                                                                  |
|---------------------------------|:----:|:----:|-----------------------------------------------------------------------|
| `metadata.json`                 |  有  |  有  | 元数据，供列表/索引/搜索脚本读取，字段固定，见下                      |
| `body.html`                     |  有  |  有  | 文章正文 / 贴图文案，行内样式，保证复制到公众号后台不被剥离           |
| `index.html`                    |  有  |  有  | 完整预览页，内嵌 `post-data` JSON，浏览器打开预览效果                 |
| `assets/cover.{jpg\|png\|webp}` |  有  |  有  | 封面图，**统一命名为 `cover`**；`metadata.json` 的 `cover` 字段指向它 |
| `assets/01.jpg…`                |  无  |  有  | 贴图正文图，按 `01`、`02` 顺序命名；封面不计入 `images`               |
| `assets/` 其他文件              |  有  |  有  | 文章插图或贴图素材，命名用有意义的英文短横线小写（如 `chart-or.png`） |

### 3. metadata.json 字段规范（基础字段固定，贴图追加 `images`）

```json
{
    "slug": "2026-10-29-shouji-guobu-5-steps",
    "type": "image-post",
    "title": "贴图标题",
    "summary": "摘要，用于列表页和搜索",
    "publishDate": "2026-10-29 20:00",
    "account": "OneTech",
    "author": "TraeWork",
    "location": "北京",
    "isOriginal": true,
    "originalUrl": "",
    "cover": "assets/01.jpg",
    "images": ["assets/01.jpg", "assets/02.jpg", "assets/03.jpg"],
    "tags": ["标签1", "标签2"],
    "category": "分类",
    "status": "draft",
    "files": {
        "body": "body.html",
        "preview": "index.html"
    }
}
```

| 字段            | 类型     | 说明                                                            |
|-----------------|----------|-----------------------------------------------------------------|
| `slug`          | string   | 条目唯一 ID，**必须与所在目录名完全相同**                       |
| `type`          | string   | `article`（文章）或 `image-post`（贴图）                        |
| `title`         | string   | 文章标题 / 贴图标题                                             |
| `summary`       | string   | 摘要，用于列表页展示和搜索                                      |
| `publishDate`   | string   | 格式 `YYYY-MM-DD HH:mm`，列表按此字段倒序排列                   |
| `account`       | string   | 公众号显示名（如 `OneTech`，注意目录用小写、此处用显示名）      |
| `author`        | string   | 作者名                                                          |
| `location`      | string   | 发布地                                                          |
| `isOriginal`    | boolean  | 是否原创                                                        |
| `originalUrl`   | string   | 公众号原文链接，发布前留空 `""`，发布后回填                     |
| `cover`         | string   | 封面相对条目目录的路径，固定为 `assets/cover.{扩展名}`          |
| `images`        | string[] | **仅 `image-post`**：正文图相对路径，按展示顺序排列；封面不计入 |
| `tags`          | string[] | 标签，用于搜索和聚合                                            |
| `category`      | string   | 一级分类（如 `健康`、`政策`）                                   |
| `status`        | string   | 仅取 `draft`（草稿/未发布）或 `published`（已发布）             |
| `files.body`    | string   | 正文/文案文件路径，固定 `body.html`                             |
| `files.preview` | string   | 预览文件路径，固定 `index.html`                                 |

### 4. 新增条目步骤

**文章**

1. 在 `onetech/articles/{年}/{月}/` 下按 `{YYYY-MM-DD}-{slug}` 建目录。
2. 放入 `body.html`、`index.html`；封面放入 `assets/` 并命名为 `cover.{扩展名}`。
3. 复制任一现有文章 `metadata.json`，`type` 固定为 `article`，修改各字段（`slug` 与目录名一致），`status` 置为 `draft`。
4. 公众号发布后：回填 `originalUrl`，`status` 改为 `published`。

**贴图**

1. 在 `onetech/image-posts/{年}/{月}/` 下按 `{YYYY-MM-DD}-{slug}` 建目录。
2. 图片按 `01.jpg`、`02.jpg`… 放入 `assets/`，封面命名为 `cover.{扩展名}`；文案写入 `body.html`，预览页为 `index.html`。
3. 复制任一现有贴图 `metadata.json`，`type` 固定为 `image-post`，`images` 按展示顺序填写，`status` 置为 `draft`。
4. 公众号发布后：回填 `originalUrl`，`status` 改为 `published`。

## 后续规划

- 扫描 `articles/` 与 `image-posts/` 下的 `metadata.json`，按 `publishDate` 倒序生成总索引（如 `index.json` / 列表页 / RSS）；索引项带 `type`，可按文章/贴图过滤。
- 基于 `title`、`summary`、`tags` 提供全文搜索；贴图额外支持按 `images` 生成图集视图。
