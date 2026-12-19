# OneTech Lab

个人技术 monorepo：Spring Boot 练习项目、LeetCode 题解、开发知识库、公众号内容存档与图床工具的统一集合。

## 目录结构

| 目录 | 内容 | 技术形态 |
|---|---|---|
| `springboot/` | 三个独立的 Spring Boot 练习项目（reggie、springboot2、website） | Spring Boot 3.0.1 + Maven，各自独立构建，无聚合 pom |
| `leetcode/` | 算法题解，按题号区间与周赛组织 | 纯 Java，无构建文件，IDE 直接运行 |
| `dev-notes/` | 开发问题知识库：报错排查 / 概念理解 / 方案选型 / 环境配置 / 需求设计 | Markdown，命名与索引规范见其自有 README |
| `wechat-posts/` | 微信公众号 OneTech 内容存档（文章与贴图） | HTML 预览页 + JSON 元数据，约定见其自有 README |
| `images/` | Typora 图床上传脚本与图片备份归档 | Shell 脚本 + 按 `年/月/日` 归档，详见其自有 README |

## 模块说明

### springboot/

根目录没有聚合 pom，三个模块需分别进入目录构建：

- `reggie/`：瑞吉外卖管理端，Spring Boot + MyBatis-Plus + MySQL，含管理端静态页面；按业务域分层（employee / category / dish / setmeal / order），端口 8080
- `springboot2/`：图书管理 CRUD 练习，原生 MyBatis + XML Mapper，端口 8082
- `website/`：密码本 CRUD 练习，原生 MyBatis + XML Mapper，默认端口 8080

运行方式（以 reggie 为例）：

```bash
cd springboot/reggie
mvn spring-boot:run
```

依赖本地 MySQL，数据源配置在各模块 `src/main/resources/application.yml`，默认连接 `localhost:3306`，库名分别为 `reggie`、`tbl_book`、`webpasswd`。

### leetcode/

- `set/impl/`：按题号区间组织（FirstHundredImpl ~ FourthHundredImpl、OthersImpl）
- `contest/`：周赛题解
- `utils/`：ListNode、TreeNode 等通用数据结构

### dev-notes/

自带完整知识库规范：文件命名 `YYYY-MM-DD-技术栈-关键词.md`，含五类笔记模板、标签体系、索引登记与周复盘机制，详见 [dev-notes/README.md](dev-notes/README.md)。

### wechat-posts/

每条内容一个独立目录，固定包含 `metadata.json`、`body.html`、`index.html` 与 `assets/`；`slug` 必须与目录名一致，`status` 仅取 `draft` / `published`，详见 [wechat-posts/README.md](wechat-posts/README.md)。

### images/

Typora 自定义上传脚本与图片备份归档：图片上传至 SM.MS 图床后返回外链插入 Markdown，同时按 `年/月/日` 备份到本目录。

- `sh/start.sh`：Typora 调用的上传入口
- `sh/asserts/`：`smms.sh`（SM.MS 上传）、`Github.sh`（仓库备份）、`API.sh`（其他图床 API 示例）
- `smms.app/`、`version-1.0/`：历次上传的备份归档
- `test/`：测试模式产生的备份

凭证通过环境变量注入、脚本路径按本机环境配置，详见 [images/README.md](images/README.md)。

## Git 约定

- 提交信息采用 Conventional Commits 前缀：`feat` / `fix` / `docs` / `refactor` / `chore`
- 移动或重命名文件优先使用 `git mv`；用 `mv` 后需执行 `git add -A` 同时暂存删除与新增，Git 才能识别为 rename（可用 `git diff --cached --name-status -M` 验证，`R100` 表示纯移动）
- `dev-notes/` 内容同时关联独立远端 `dev`（onetech17/dev-notes），通过分支合入本仓库，不是 submodule
- `images/` 内容由独立图床仓库合并而来，Markdown 中引用的是 SM.MS 外链，归档目录仅作备份，调整其内部结构不影响已有笔记的图片显示
