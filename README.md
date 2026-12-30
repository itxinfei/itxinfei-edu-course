<p align="center"><img src="docs/brand/banner.png" alt="心飞课堂 · ITXINFEI EDU COURSE" width="100%"/></p>

<h1 align="center">心飞课堂 · B2C 在线教育全栈平台</h1>

<p align="center">
  <b>课程发布点播 · 讲师中心 · 订单会员 · 统计分析 · 用户中心</b><br/>
  12 个 Maven 模块、183 个 Java 文件、24 个 Vue 页面、3 个演示端；Spring Boot 4.0.10 + Spring Cloud Alibaba 2025.1.0.0 + JDK 25
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei-edu-course.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-edu-course.pages.dev/demo/admin/"><b>🖥 教务后台演示</b></a> ·
  <a href="https://itxinfei-edu-course.pages.dev/demo/app/"><b>📱 学员端演示</b></a> ·
  <a href="https://itxinfei-edu-course.pages.dev/demo/teacher/"><b>🧑‍🏫 讲师端演示</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-edu-course.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-edu-course.pages.dev/demo/admin/"><b>🖥 教务后台演示</b></a> ·
  <a href="https://itxinfei-edu-course.pages.dev/demo/app/"><b>📱 学员端演示</b></a> ·
  <a href="https://itxinfei-edu-course.pages.dev/demo/teacher/"><b>🧑‍🏫 讲师端演示</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-edu-course" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-edu-course" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-edu-course/releases">版本发布</a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-edu-course/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-edu-course/badge/star.svg?theme=gvp" alt="star"></a>
  <a href="https://gitee.com/itxinfei/itxinfei-edu-course/members"><img src="https://gitee.com/itxinfei/itxinfei-edu-course/badge/fork.svg?theme=gvp" alt="fork"></a>
</p>

<p align="center">
  <img alt="JDK" src="https://img.shields.io/badge/JDK-25-2563eb?style=flat-square">
  <img alt="Spring Boot" src="https://img.shields.io/badge/Spring%20Boot-4.0.10-2563eb?style=flat-square">
  <img alt="Spring Cloud Alibaba" src="https://img.shields.io/badge/Spring%20Cloud%20Alibaba-2025.1.0.0-2563eb?style=flat-square">
  <img alt="Vue 3" src="https://img.shields.io/badge/Vue-3.5-2563eb?style=flat-square">
  <img alt="License" src="https://img.shields.io/badge/License-Apache--2.0-2563eb?style=flat-square">
</p>

<p align="center"><b>简体中文</b> · <a href="README.en.md">English</a></p>

<p align="center"><sub>演示站为静态 mock 数据，不连接真实后端、阿里云 OSS/VOD 与支付；入口访问码 <code>itxinfei</code>（Cloudflare 与 GitHub Pages 一致），教务后台 / 学员端 / 讲师端均为 <code>admin / demo123456</code>，已预填，点登录即可进入。完整后端部署见「启动」。GitHub Pages 为备用镜像。</sub></p>

---

> **⚠️ 先说清楚：克隆下来跑不起来是正常的**
>
> 本仓库只开放源码，不含建库脚本。数据库表结构与初始化数据随商业授权 / 私有化部署交付，克隆后启动连不上数据源属于预期现象，不是文件漏传。
>
> - **只想知道长什么样** → 点上面的演示地址，静态 mock 数据，不用装任何东西。
> - **要能真跑起来** → 拿预置虚拟机镜像（数据库、缓存、注册中心、消息队列全部配好，导入即用），或走私有化交付同时获取建库脚本。
> - **只想读代码、看架构** → 完全不受影响。
>
> 联系方式见文末。

## 60 秒看懂

心飞课堂是一套 **B2C 在线教育全栈练习 / 二次开发工程**，覆盖课程发布与点播、讲师中心、订单会员、统计分析与用户中心。后端为 Spring Cloud Alibaba 微服务架构：12 个 Maven 模块、11 个可启动服务，Nacos 注册配置、Spring Cloud Gateway 网关、MyBatis-Plus 持久层、MySQL + Redis，并用 Canal 订阅 binlog 做数据同步、阿里云 OSS / VOD 承载课件与视频；管理端前端为 Vue 3 + Vite + Element Plus，学员端与讲师端当前以 `docs/demo/` 静态演示呈现。

| 你关心的事 | 心飞课堂怎么解 |
| --- | --- |
| 课程、视频、课件怎么管理 | service-edu（课程）、service-cms（内容）、service-vod（视频点播）、service-oss（对象存储）分工 |
| 学员下单、会员与用户怎么管 | service-order（订单）、service-ucenter（用户中心）、service-acl（权限）、service-msm（短信） |
| 学习数据怎么统计与同步 | service-statistics（统计）、canal-client（binlog 同步） |
| 微服务怎么统一入口与配置 | api-gateway（8222）统一路由，Nacos 注册 / 配置中心 |
| 想先看界面又不想起微服务 | `docs/demo/` 三端静态 mock（admin / app / teacher），访问码 `itxinfei` |

> 这是**在线教育学习与二次开发工程**，不是开箱即用的生产网校；在线演示为静态 mock，不连真实后端与云服务，见文末[边界](#边界)。

---

## 三条主线

```text
教学内容主线  service-edu(课程,8001) · service-cms(内容,8004) · service-vod(点播,8003) · service-oss(存储,8002)
交易用户主线  service-order(订单,8007) · service-ucenter(用户,8150) · service-acl(权限,8009) · service-msm(短信,8005)
数据治理主线  service-statistics(统计,8008) · canal-client(binlog,10000) · api-gateway(网关,8222) · Nacos
前端展示主线  itxinfei-edu-course-admin(Vue3+Vite,dev 9528) → 教务后台；docs/demo 静态端 → 学员 app / 讲师 teacher
```

以上为模块职责与调用关系梳理；微服务间调用、Canal 同步、OSS/VOD 上传与订单支付的运行时行为需在完整中间件与云凭据环境验证，见[边界](#边界)。

---

## 关键数字

| 指标 | 结果 | 口径 |
| --- | --- | --- |
| 根 Maven 模块 | **12 个** | api-gateway / canal-client / common / service-acl / cms / edu / msm / order / oss / statistics / ucenter / vod（根 `pom.xml` 实测，2026-12-19） |
| 启动类 | **11 个** | `itxinfei-edu-common` 为公共模块无启动类，其余 11 个服务各有 `*Application` |
| Java 源文件 | **183 个** | 不含 `target/`，与旧 README 记录一致，2026-12-19 实测 |
| Controller / Mapper | **24 个 / 16 个** | `*Controller.java`、`*Mapper.java` 实测 |
| 前端页面 | **24 个 `.vue`** | 管理端 `itxinfei-edu-course-admin/src` 实测 |
| 在线演示端 | **3 个 + assets** | admin / app / teacher（`docs/demo/`，均有 `index.html`） |
| 服务端口 | **11 个本地端口** | 网关 8222，业务服务 8001–8009 / 8150，Canal 10000（见[架构](#架构)） |
| 技术基线 | **Boot 4.0.10 / JDK 25** | Spring Cloud 2025.1.5 · SCA 2025.1.0.0 · MyBatis-Plus 3.5.18.1 |
| 构建验证 | **compile 通过** | 2026-12-19 本机根工程 `mvn -DskipTests compile` EXIT=0 |

<sub>数字来自仓库源码、`pom.xml`、`package.json` 与各服务 `application.yml` 统计，是工程结构统计，不是性能压测数据；演示站只证明界面，不证明后端。</sub>

---

## 为什么选它

| 差异点 | 做到什么 |
| --- | --- |
| **在线教育全链路** | 课程、讲师、点播、订单、会员、用户、权限、短信、统计模块齐备，适合作为网校系统参考 |
| **微服务拆分细** | 12 个 Maven 模块 / 11 个可启动服务，按业务域拆分，便于学习 Spring Cloud Alibaba 工程结构 |
| **真实云能力对接** | 阿里云 OSS（课件 / 图片）与视频点播 VOD（课程视频）SDK 已集成，含上传相关依赖 |
| **数据同步与统计** | Canal 订阅 MySQL binlog（canal-client），statistics 服务承载统计分析 |
| **统一入口与治理** | Spring Cloud Gateway（WebFlux）网关 + Nacos 注册 / 配置中心，acl 服务做权限 |
| **现代管理端** | Vue 3.5 + Vite 8 + TypeScript + Element Plus 2.14.9 + Pinia，已由旧 Vue2 迁移 |
| **三端可演示** | 教务后台、学员端、讲师端静态 mock，访问码 `itxinfei`，无需启动微服务 |
| **工程化** | 含 `.github/workflows/ci.yml` 后端 CI 与 `deploy-cf-pages.yml` 官网部署，Apache-2.0 许可 |

<details>
<summary>展开：服务端口与模块职责</summary>

| 服务模块 | 端口 | 职责 |
| --- | --- | --- |
| `itxinfei-edu-api-gateway` | 8222 | API 网关：路由、统一入口（WebFlux + Nacos 发现） |
| `itxinfei-edu-service-edu` | 8001 | 课程、章节、课时等教学核心 |
| `itxinfei-edu-service-oss` | 8002 | 阿里云 OSS 对象存储 |
| `itxinfei-edu-service-vod` | 8003 | 阿里云视频点播 VOD |
| `itxinfei-edu-service-cms` | 8004 | 内容管理（首页 / 轮播 / 文章） |
| `itxinfei-edu-service-msm` | 8005 | 短信服务 |
| `itxinfei-edu-service-order` | 8007 | 订单与支付相关 |
| `itxinfei-edu-service-statistics` | 8008 | 统计分析 |
| `itxinfei-edu-service-acl` | 8009 | 权限管理（用户 / 角色 / 菜单） |
| `itxinfei-edu-service-ucenter` | 8150 | 用户中心（学员 / 会员） |
| `itxinfei-edu-canal-client` | 10000 | Canal binlog 数据同步客户端 |
| `itxinfei-edu-common` | 无（公共模块） | 通用工具、JWT（jjwt 0.12.6）、Redis、MyBatis-Plus 配置 |

> 端口取自各服务 `src/main/resources/application.yml`（2026-12-19 实测）；Nacos 配置集下发时以实际配置为准。

</details>

---

## 界面

> ⚠️ 以下为仓库自带静态演示站 `docs/demo/` 的 **mock 截图**（2026-12 整理），数据全为前端假数据，**不对接真实后端、阿里云 OSS/VOD 与支付、非 192.168.20.88 运行环境**。

<table>
<tr>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-admin.png" alt="教务后台" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>教务后台</b> · 课程管理（mock）</sub>
</td>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-admin-narrow-01.png" alt="教务后台窄屏" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>教务后台</b> · 窄屏布局（mock）</sub>
</td>
</tr>
<tr>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-login.png" alt="登录页" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>登录页</b> · 静态演示（mock）</sub>
</td>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-portal.png" alt="演示门户" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>演示门户</b> · 三端入口（mock）</sub>
</td>
</tr>
</table>

完整可点界面见[在线演示](https://itxinfei-edu-course.pages.dev/demo/)：`admin`（教务后台）、`app`（学员端）、`teacher`（讲师端），入口访问码 `itxinfei`，演示账号 `admin / demo123456` 已预填。

---

## 架构

```text
接入层   itxinfei-edu-course-admin(Vue3+Vite,dev 9528) · docs/demo 静态端(app/teacher)
网关层   itxinfei-edu-api-gateway(8222, Spring Cloud Gateway WebFlux + Nacos)
业务层   edu(8001) · cms(8004) · vod(8003) · oss(8002) · order(8007) · ucenter(8150)
         acl(8009) · msm(8005) · statistics(8008)
数据层   MySQL（库名 guli）· Redis(6379) · MyBatis-Plus 3.5.18.1
同步/云  canal-client(10000, binlog) · 阿里云 OSS 3.1.0 · 阿里云 VOD 2.15.2
治理层   Nacos 3.3.1（注册/配置）· JWT 0.12.6（common_utils）
```

调用主线：管理端 / 学员端 → 网关 8222 → 各业务服务 → MySQL / Redis；课程视频与课件走 OSS / VOD，数据变更经 Canal 同步，服务注册与配置由 Nacos 统一管理。业务与技术架构以本节分层、端口表与各服务 `application.yml` 为准；旧版 README 曾引用 `Doc/` 目录下的 `心飞课堂业务架构.png`、`心飞课堂技术架构.png`，但当前仓库未随附该目录与图片，请勿按失效链接查找。

---

## 技术栈

| 层 | 选型（版本以 `pom.xml` / `package.json` 实测为准） |
| --- | --- |
| 基础框架 | JDK 25 · Spring Boot **4.0.10** · Spring Cloud **2025.1.5** · Spring Cloud Alibaba **2025.1.0.0** |
| 注册配置 / 网关 | Nacos（`spring-cloud-starter-alibaba-nacos-discovery`）· Spring Cloud Gateway Server WebFlux（8222） |
| 持久层 | MyBatis-Plus **3.5.18.1**（`mybatis-plus-spring-boot4-starter` + jsqlparser / extension）· MySQL（`mysql-connector-j`） |
| 缓存 / 鉴权 | Redis（`spring-boot-starter-data-redis`）· JWT **0.12.6**（jjwt-api / impl / jackson） |
| 数据同步 | Canal **1.1.6**（`canal.client` / `canal.protocol` / `canal.common`，canal-client 服务 10000） |
| 云服务 | 阿里云 OSS SDK **3.1.0** · 阿里云视频点播 VOD **2.15.2** · VOD 上传 SDK 1.4.11 |
| 前端管理端 | Vue 3.5.46 · Vite 8.4.1 · TypeScript 6.0.3 · Element Plus 2.14.9 · Pinia 4.1.0 · vue-router 5.6.0 · axios 0.18.0 |
| 前端工程 | `itxinfei-edu-course-admin`（`npm run dev` 端口 **9528**，`npm run build` 含 `vue-tsc`）；本仓未固化 `.nvmrc`，`engines.node >=20.19.0`，按全仓统一基线建议 Node 24.16.0 |
| 构建 / CI | Maven 多模块 · `.github/workflows/ci.yml` · 官网部署 `deploy-cf-pages.yml` |

<sub>版本取自根 / 子模块 `pom.xml` 与 `itxinfei-edu-course-admin/package.json`（2026-12-19 实测）；Spring Cloud / SCA 版本由根 pom 的 BOM 与全仓冻结基线统一管理。</sub>

---

## 启动

**前置环境**：JDK 25、Maven 3.9+、Node 24.16.0（建议；本仓 `engines` 声明 `>=20.19.0`）、MySQL 8.x、Redis、Nacos；视频 / 课件功能还需阿里云 OSS 与 VOD 访问凭据（可先跳过云服务做核心流程）。

**第 1 步：准备数据库。** 新建数据库 **`guli`**（沿用历史库名，字符集建议 `utf8mb4`）。⚠️ **本仓库当前未随附 `.sql` 脚本，也未随附 `Doc/` 设计图目录**，需按实体类与业务设计自行建表并初始化数据；不要假设存在一键导入脚本。

**第 2 步：准备中间件与配置。** 启动 MySQL、Redis、Nacos；修改各服务 `application.yml` 中的 Nacos 地址、MySQL / Redis 连接，以及 OSS / VOD / 短信等云服务凭据（仅在使用对应功能时填写）。

**第 3 步：构建后端。**

```bash
mvn clean install        # 根目录构建全部 12 个模块
```

2026-12-19 本机根工程 `mvn -DskipTests compile` **EXIT=0**。

**第 4 步：按依赖顺序启动服务。** 本工程**没有一键启动脚本**，建议先启动 `itxinfei-edu-common`（公共依赖，通常随各服务构建）与 Nacos，再依次启动各 `itxinfei-edu-service-*`（edu / oss / vod / cms / msm / order / statistics / acl / ucenter / canal-client），**最后启动网关 `itxinfei-edu-api-gateway`（8222）**。各服务端口见[架构](#架构)展开表。

**第 5 步：启动管理端前端。**

```bash
cd itxinfei-edu-course-admin
npm install
npm run dev             # Vite 开发服务，端口 9528；proxy 配置以 vite.config.ts 为准
npm run build           # 生产构建（vue-tsc --noEmit && vite build）
```

> 学员端 / 讲师端的完整前端（旧规划中的 Nuxt 前台）未作为独立工程随仓提供；当前 `docs/demo/app`、`docs/demo/teacher` 为静态演示页。

**第 6 步：访问与演示。** 后端与前端启动后按网关 / Nacos 配置联调；只想看界面可直接访问[在线演示](https://itxinfei-edu-course.pages.dev/demo/)，入口访问码 `itxinfei`，`admin / demo123456` 已预填，静态演示不校验密码。

**配置替换提醒：** 数据库 / Redis / Nacos 口令、JWT 密钥、阿里云 OSS / VOD / 短信 AccessKey 均为开发默认或需自行申请，部署必须替换；不要把真实云密钥与学员数据提交进仓库。

---

## 文档与资源

| 内容 | 位置 |
| --- | --- |
| 在线演示（admin / app / teacher） | [`docs/demo/`](docs/demo/) |
| 界面截图（4 张） | [`docs/screenshots/`](docs/screenshots/) |
| 业务 / 技术架构说明 | 见本文「架构」段与各服务 `application.yml`（当前仓库未随附独立架构图文件） |
| 管理端前端工程 | [`itxinfei-edu-course-admin/`](itxinfei-edu-course-admin/) |
| 后端 CI 工作流 | [`.github/workflows/ci.yml`](.github/workflows/ci.yml) |
| 官网部署工作流 | [`.github/workflows/deploy-cf-pages.yml`](.github/workflows/deploy-cf-pages.yml) |
| 商业交付方案 | [在线查看方案](docs/paid/商业交付方案-edu-course.md) · [Word 版](docs/paid/商业交付方案-edu-course.docx) |
| 贡献 / 设计 | [`CONTRIBUTING.md`](CONTRIBUTING.md) · [`DESIGN.md`](DESIGN.md) |
| 公众号二维码 | [`docs/心飞为你飞.jpg`](docs/心飞为你飞.jpg) |
| 开源协议 | [`LICENSE`](LICENSE)（Apache-2.0） |
| 英文 README | [`README.en.md`](README.en.md) |

> 本仓 `docs/` 下无本地徽章目录，头部徽章沿用 shields.io 外链；仓库未提供 SQL 脚本与 `docker-compose.yml`，部署需自行准备中间件与编排。

---

## 上游来源与归属

本项目并非从零原创，包含源自以下公开项目的代码或设计元素（上游名称依据本地提交记录、包结构与代码特征核对）：

- **liuscoding（谷粒学院）**：二次开发。该部分原始著作权归原作者所有，许可以其上游发布时附带的许可证为准（原始许可尚待核实，需人工确认后方可再许可）。

本仓 LICENSE 仅覆盖我方改写与新增的部分，不构成对上游代码的再许可。如需将上游部分用于闭源商用，请自行联系原作者取得授权；来源说明另见根目录 NOTICE。

## 边界

诚实说清楚，免得你踩坑：

- **学习 / 练习工程，非开箱即用的生产网校**：`docs/demo/` 三端为静态 mock，不连网关与微服务，不能验证真实课程、订单、支付与视频播放；未做生产级压测与安全审计。
- **仓库未附带数据库脚本与设计图目录**：库名 `guli` 为历史沿用，需按实体类与业务设计自行建表初始化，没有可直接导入的 `.sql`，也没有旧版提到的 `Doc/` 架构图；首次启动前必须完成建库与基础数据准备。
- **微服务多、无一键启动**：11 个可启动服务需按依赖顺序逐个启动，Nacos、MySQL、Redis 为必需中间件；Canal、OSS、VOD、短信等按功能启用，本地完整跑通成本较高。
- **云服务与支付需自行接入**：阿里云 OSS / VOD、短信与订单支付的真实凭据、计费与回调未在开源骨架中完整提供；视频上传 / 点播依赖有效云账号与配额。
- **前端范围以管理端为主**：当前随仓的前端工程是 `itxinfei-edu-course-admin`（Vue3 + Vite，24 个 `.vue`）；学员端 / 讲师端在 `docs/demo/` 为静态演示，旧规划的 Nuxt 前台未作为独立工程提供。
- **Node 版本未固化**：仓库无 `.nvmrc`，`engines.node` 声明 `>=20.19.0`，本 README 按全仓统一基线建议 Node 24.16.0；`axios` 为 0.18.0 旧版本，生产使用前建议评估升级与安全补丁。
- **截图与演示口径**：`docs/screenshots/` 为 2026-12 静态演示整理，`docs/demo/` 为 mock 数据，均非 192.168.20.88 运行环境；GitHub Actions 含后端 CI 与官网部署，但不代表所有微服务在 CI 中完整集成测试。
- **许可注意**：本仓为 Apache-2.0，可自由商用，但分发时需保留版权声明、许可文本与 NOTICE（如有）。

---

## 开源版与商业交付

本仓源码以 **Apache-2.0** 协议开源（见 [`LICENSE`](LICENSE)），可自由学习、修改与商用，需保留版权声明与许可文件。商业方案见：[在线查看方案](docs/paid/商业交付方案-edu-course.md)　|　[下载 Word 版](docs/paid/商业交付方案-edu-course.docx)。

| 项目 | 开源版（本仓库） | 商业交付 |
| --- | --- | --- |
| 网校核心 | 课程 / 讲师 / 订单 / 用户 / 权限微服务骨架 | 业务流程补全与行业化定制 |
| 视频与存储 | OSS / VOD 集成代码 | 云资源开通、转码 / 点播 / 防盗链落地 |
| 多端 | 教务后台源码 + 三端静态 demo | 学员端 / 讲师端 / 小程序 / APP 定制 |
| 部署 | 源码与启动说明 | Nacos / MySQL / Redis / Canal 生产编排与 Nginx 部署 |
| 运维 | 自行维护 | 压测、监控、备份、升级与按年维护 |

常见合作方式：在线教育平台私有化部署、课程与直播 / 点播能力定制、学员 / 讲师多端开发、支付与云资源对接、按年维护。报价按服务模块数量、端数量、云资源与集成深度算，不按仓库算；咨询写明「edu-course 商业咨询」，说清课程规模、是否需要直播 / 支付 / 小程序与部署环境，我按此出方案与报价。

## 授权与联系

本项目基于 [Apache License 2.0](LICENSE) 开源，详见 [`LICENSE`](LICENSE)；商业定制与私有化交付请邮件联系。

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- 微信公众号：心飞为你飞（扫码关注）

<p align="center"><img src="docs/心飞为你飞.jpg" alt="心飞为你飞 公众号二维码" width="150"/></p>

- Gitee：[gitee.com/itxinfei/itxinfei-edu-course](https://gitee.com/itxinfei/itxinfei-edu-course)
- GitHub：[github.com/itxinfei/itxinfei-edu-course](https://github.com/itxinfei/itxinfei-edu-course)

---

## FAQ

**为什么仓库里没有 SQL 脚本？数据库名 `guli` 是什么？**
本仓未随附 `.sql` 文件，`guli` 是沿用历史课程项目的数据库名；需按实体类与业务设计自行建表并准备基础数据（旧版提到的 `Doc/` 架构图目录当前未随仓提供）。不要在未建库时直接启动服务。

**12 个模块为什么只有 11 个启动类？**
`itxinfei-edu-common` 是公共依赖模块（工具、JWT、Redis、MyBatis-Plus 配置等），不独立启动；其余 11 个模块各有 `*Application`，其中 `api-gateway` 是网关，`canal-client` 是数据同步客户端。

**微服务的启动顺序是什么？**
先准备 Nacos / MySQL / Redis 并 `mvn clean install`，再启动各 `service-*` 与 `canal-client`，最后启动网关 `api-gateway`（8222）；本工程没有一键启动脚本，具体依赖以 Nacos 注册与服务间调用为准。

**管理端和学员端 / 讲师端是什么关系？**
随仓的可构建前端是 `itxinfei-edu-course-admin`（教务后台，Vue3 + Vite，dev 9528）；`docs/demo/app`、`docs/demo/teacher` 是静态演示页，用于展示学员端与讲师端界面，不是可运行的 Vue / Nuxt 工程；旧规划中的 Nuxt 前台未随仓提供。

**阿里云 OSS / VOD 是必须的吗？**
不是所有功能都必需。课程核心数据、权限、订单等可先在 MySQL / Redis / Nacos 环境跑通；视频上传与点播、课件存储需要有效的阿里云 OSS / VOD 凭据与配额，短信服务（msm）同理。

**Canal 模块做什么用？**
`itxinfei-edu-canal-client` 订阅 MySQL binlog，用于数据变更同步（如缓存 / 搜索 / 统计侧）；本地不启用 Canal 时可暂不启动该服务，不影响核心服务编译。

**演示账号为什么是 `admin / demo123456`？**
静态演示站三端（admin / app / teacher）均预填 `admin / demo123456`，仅用于前端 mock 登录；接入后端后以 acl / ucenter 服务的真实账号体系为准。

**前端 Node 版本怎么选？**
仓库未固化 `.nvmrc`，`engines.node` 声明 `>=20.19.0`；按心飞全仓统一基线建议使用 Node 24.16.0，并使用 npm 安装（`package.json` 未声明 packageManager）。

**这套系统能直接用于真实网校吗？**
它提供微服务骨架、课程 / 订单 / 用户 / 权限模块与云服务集成参考，但真实支付、直播、视频转码、短信、安全加固、压测与运维监控需自行补齐并完成端到端验收。

---

## 参与贡献

Issue 与 PR 都欢迎，方向先在 Issue 里聊清楚再动手。主分支统一为 `master`（不使用 `main`）；提交信息遵循 Conventional Commits（`type(scope): 中文简述`）。后端改动后在根目录执行 `mvn -DskipTests clean compile`，前端改动在 `itxinfei-edu-course-admin` 执行 `npm run build`（含 `vue-tsc` 类型检查）。详见 [`CONTRIBUTING.md`](CONTRIBUTING.md)。

---

<p align="center"><sub>心飞课堂 · JDK 25 · Spring Boot 4.0.10 · Spring Cloud 2025.1.5 · MyBatis-Plus 3.5.18.1 · Apache-2.0</sub></p>