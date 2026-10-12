# wechat-posts

记录微信公众号 **OneTech** 的推文存档。每篇文章一个独立目录，包含正文、预览页、封面素材和元数据，便于后续生成文章列表、索引或搜索。

## 目录结构

```
wechat-posts/
└── onetech/                    # 公众号名称（全小写）
    └── 2026/                   # 年
        └── 10/                 # 月
            └── 2026-10-10-fudan-longevity-3-habits/   # 一篇文章一个目录
                ├── metadata.json   # 元数据（标题、日期、封面、摘要、标签等）
                ├── body.html       # 正文 HTML（行内样式，可直接粘贴到公众号后台）
                ├── index.html      # 公众号效果预览页（浏览器打开即可查看）
                └── assets/         # 封面、插图等素材
                    └── cover.jpg   # 封面，统一命名为 cover.{扩展名}
```

## 规则约定

### 1. 分层与命名规则

- 第一级：公众号名称，**全小写**（如 `onetech`），未来多公众号时平级新增。
- 第二级：年份（如 `2026`）。
- 第三级：月份（如 `10`，两位数字，不足补零）。
- 文章目录：`{YYYY-MM-DD}-{slug}`，使用**完整发布日期**加英文短横线小写标识。
  - 示例：`2026-10-10-fudan-longevity-3-habits`
  - 目录名即文章唯一 ID，`metadata.json` 的 `slug` 字段必须与目录名一致。
- 所有目录名、文件名一律小写，单词间用短横线连接。

### 2. 每篇文章的固定文件

| 文件 | 说明 |
| --- | --- |
| `metadata.json` | 元数据，供列表/索引/搜索脚本读取，字段固定，见下 |
| `body.html` | 正文 HTML 片段，强调/卡片/表格一律使用行内样式，保证复制到公众号后台不被剥离 |
| `index.html` | 完整预览页，内嵌 `post-data` JSON（标题、日期、正文等），浏览器打开预览效果 |
| `assets/cover.{jpg\|png\|webp}` | 封面图，**统一命名为 `cover`**，扩展名按实际格式；`metadata.json` 的 `cover` 字段指向它 |
| `assets/` 其他文件 | 正文插图，命名用有意义的英文短横线小写（如 `chart-or.png`） |

### 3. metadata.json 字段规范（固定，勿增删改名）

```json
{
  "slug": "2026-10-10-fudan-longevity-3-habits",
  "title": "文章标题",
  "summary": "摘要，用于列表页和搜索",
  "publishDate": "2026-10-10 11:21",
  "account": "OneTech",
  "author": "TraeWork",
  "location": "北京",
  "isOriginal": true,
  "originalUrl": "",
  "cover": "assets/cover.jpg",
  "tags": ["标签1", "标签2"],
  "category": "分类",
  "status": "draft",
  "files": {
    "body": "body.html",
    "preview": "index.html"
  }
}
```

| 字段 | 类型 | 说明 |
| --- | --- | --- |
| `slug` | string | 文章唯一 ID，**必须与所在目录名完全相同** |
| `title` | string | 文章标题 |
| `summary` | string | 摘要，用于列表页展示和搜索 |
| `publishDate` | string | 格式 `YYYY-MM-DD HH:mm`，列表按此字段倒序排列 |
| `account` | string | 公众号显示名（如 `OneTech`，注意目录用小写、此处用显示名） |
| `author` | string | 作者名 |
| `location` | string | 发布地 |
| `isOriginal` | boolean | 是否原创 |
| `originalUrl` | string | 公众号原文链接，发布前留空 `""`，发布后回填 |
| `cover` | string | 封面相对文章目录的路径，固定为 `assets/cover.{扩展名}` |
| `tags` | string[] | 标签，用于搜索和聚合 |
| `category` | string | 一级分类（如 `健康`、`政策`） |
| `status` | string | 仅取 `draft`（草稿/未发布）或 `published`（已发布） |
| `files.body` | string | 正文文件路径，固定 `body.html` |
| `files.preview` | string | 预览文件路径，固定 `index.html` |

### 4. 新增一篇文章的步骤

1. 按 `{YYYY-MM-DD}-{slug}` 在对应 年/月 下建目录（年/月目录不存在则新建）。
2. 放入 `body.html`、`index.html`；封面放入 `assets/` 并命名为 `cover.{扩展名}`。
3. 复制任一现有 `metadata.json`，修改各字段（`slug` 与目录名保持一致），`status` 置为 `draft`。
4. 公众号发布后：回填 `originalUrl`，`status` 改为 `published`。

## 后续规划

- 扫描各文章的 `metadata.json`，按 `publishDate` 倒序生成总索引（如 `index.json` / 列表页 / RSS）。
- 基于 `title`、`summary`、`tags` 提供全文搜索。
