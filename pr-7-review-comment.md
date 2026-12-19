## 代码检查结论（PR #7 · Feat/261207）

**结论：可以通过，但建议合并前先处理 P1 三项；P2 项可另开任务跟进。**

检查范围：base `40c53a9` → head `465b6fe`，共 120 个文件、+9185/−126；功能性提交 5 个（`465b6fe`、`da20b58`、`aa29f46`、`518aa83`、`67ed1d7`），另含 1 个 main 合并提交 `40c53a9`。

### 一、通过项

1. **提交作者白名单** ✓ 5 个提交作者均为 `klein <59282376+20210618@users.noreply.github.com>`，与 `.github/workflows/commit-author-whitelist.yml` 的 `ALLOWED_NAME`/`ALLOWED_EMAIL` 一致。
2. **Conventional Commits** ✓ 类型前缀齐全、描述非空：
   - `465b6fe feat: 完成个人记账应用核心功能开发 初版`
   - `da20b58 docs: 修正仓库名称并新增 Spark SQL 性能分析笔记`
   - `aa29f46 build: 升级多个项目的依赖版本`
   - `518aa83 docs: 更新字节跳动工学椅贴图条目资源与配置`
   - `67ed1d7 feat: 新增字节卖工学椅的微信图文推送内容`
3. **敏感信息** ✓ 未新增明文凭据。`springboot/expense/src/main/resources/application.yml` 全部使用 `${DB_URL}`/`${DB_USER}`/`${DB_PASSWORD}`/`${JWT_SECRET}` 占位，默认值仅为本地开发占位（`expense/expense`、`dev-only-change-me-please-32-bytes-minimum`）；`compose.yaml` 为本地 PostgreSQL 开发环境，非生产密钥。
4. **无构建垃圾** ✓ 无 `target/`、`*.class`、`.idea/`、`.DS_Store`、`node_modules`、`.env`、`data/uploads` 等误提交文件。
5. **wechat-posts 新条目结构** ✓ `wechat-posts/onetech/image-posts/2026/12/2026-12-10-bytedance-chair-110`：目录名与 `slug` 完全一致；`metadata.json` / `body.html` / `index.html` / `assets/` 齐备；`status=draft` 符合 `draft|published`；`cover=assets/cover.jpg`，`images` 01–05 均存在；`post/rednote-post.html` 与既有贴图条目结构一致。

### 二、需要关注

**P1-1 dev-notes 文件名不符合命名规范**
- 文件：`dev-notes/02-概念理解/2026-11-11-Spark SQL-性能瓶颈分析方法论.md`（提交 `da20b58`）
- `dev-notes/README.md`「三、文件命名规范」要求 `YYYY-MM-DD-技术栈-关键词.md`，技术栈小写、多词用连字符；现文件名技术栈段为 `Spark SQL`（大写且含空格）。建议改名（如 `2026-11-11-sparksql-性能瓶颈分析方法论.md`）并使用 `git mv`（仓库硬性约定）。

**P1-2 新笔记未在索引登记**
- `dev-notes/README.md`「四、使用流程」第 3 步与「六、笔记索引」要求每新增一篇在「02-概念理解」表登记一行，但本 PR 未修改 `dev-notes/README.md`（变更清单中无该文件）。
- 另外该笔记正文缺少「标签」行（README 第五节要求每篇头部写标签），建议补一行如 `标签：spark, sql, 概念`。

**P1-3 wechat-posts/README.md 示例与字段规范自相矛盾**
- `wechat-posts/README.md` diff 中示例 JSON 的 `cover` 由 `assets/cover.jpg` 改成了 `assets/01.jpg`，但同文件字段表仍写「固定为 `assets/cover.{扩展名}`」。属文档回退，建议还原。

**P2-1 根 README 未登记新模块**
- 本次新增第 4 个 Maven 模块 `springboot/expense`（Spring Boot 4.2.0 / Java 21 / PostgreSQL + Flyway），但 `README.md` 仅把标题改为 `OneTech Lab`，正文仍写「三个模块」且只说明 MySQL。建议补充 expense 的构建与启动方式（`compose.yaml` 起 PostgreSQL、`./mvnw spring-boot:run`）及环境变量（`DB_*`、`JWT_SECRET`）。

**P2-2 端口冲突与运行产物未忽略**
- `server.port: ${PORT:8080}` 与 reggie、website 的 8080 相同，三模块同时启动会冲突，建议改端口或在 README 注明。
- 默认 `UPLOAD_DIR=./data/uploads`，根 `.gitignore` 未忽略 `data/`，且 `springboot/expense` 无独立 `.gitignore`，运行后易误提交上传文件。

**P2-3 测试依赖 Docker**
- `springboot/expense/src/test/java/org/onetech/expense/AbstractApiTest.java` 使用 Testcontainers（`postgres:18-alpine`），未设置 `IT_DB_URL` 时会拉容器。无 Docker 的机器或 CI 上 `mvn test` 会失败，建议在 README 说明前置条件或提供替代方案。

**P2-4 既有模块跨大版本升级，需关注 diff 噪声与版本号异常**
- 三模块 `spring-boot-starter-parent` 3.0.1 → 3.5.16；`springboot2`/`website` 的 `mybatis-spring-boot-starter` 3.0.1 → 3.0.5、`mysql-connector-j` 26.7.0 → 26.10.0；reggie 同步把 `mybatis-plus-boot-starter` 3.5.3.1 换成 `mybatis-plus-spring-boot3-starter` 3.5.19 并补 `mybatis-plus-jsqlparser`，适配方向正确。
- `springboot/reggie/pom.xml` 整文件由 Tab 改为 4 空格，产生 147 行 diff；忽略空白后实际仅 +10/−5。建议把格式化单独成一次提交，避免语义变更被淹没。
- reggie 的 `commons-lang` 由 `2.6` 变为 `20030203.000129`（Apache 旧式版本号别名），疑似降级，请确认是否预期；reggie 仍保留 `fastjson 2.0.22`，且 `application.yml` 中 Windows 硬编码上传路径未随升级调整，升级后建议实跑验证上传与分页。
- 根目录无聚合 pom，新增模块与升级不影响其他模块构建，但仍需按模块分别验证（`cd springboot/<module> && mvn -q test`）；本 PR 未附 CI 构建任务，建议后续补 Maven 构建校验。

**P3 改动范围偏散**
- 单个 PR 混合了 5 个不相关主题（新增记账模块、依赖升级、Spark SQL 笔记、微信贴图、README 标题修正），建议后续按主题拆分，便于回滚与追溯。

### 三、其他说明

- 新条目 `assets/cover.jpg` 与 `assets/01.jpg` 为同一 blob（`a2cd1903`），封面直接复用首图，如为有意可忽略。
- 既有模块 `application.yml` 中 MySQL `root/1234` 明文属历史遗留，本 PR 未新增也未清理，可作为后续存量改造项。

---

依据文件：`.github/workflows/commit-author-whitelist.yml`、`README.md`、`dev-notes/README.md`、`dev-notes/templates/笔记模板.md`、`wechat-posts/README.md`、`springboot/expense/**`、`springboot/{reggie,springboot2,website}/pom.xml`。
