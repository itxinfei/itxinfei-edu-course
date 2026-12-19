<p align="center"><img src="docs/brand/banner.png" alt="ITXINFEI EDU COURSE" width="100%"/></p>

<h1 align="center">心飞课堂 · B2C 在线教育全栈平台</h1>

<p align="center">
  <b>课程发布点播 · 讲师中心 · 订单会员 · 统计分析 · 用户中心</b><br/>
  12 个 Maven 模块、183 个 Java 文件、24 个前端页面、3 个演示端；Spring Boot 4.0.10 + Spring Cloud Alibaba 2025.1.0.0 + JDK 25
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-edu-course/"><b>🌐 官网首页</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-edu-course/demo/admin/"><b>🖥 教务后台演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-edu-course/demo/app/"><b>📱 学员端演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-edu-course/demo/teacher/"><b>🧑‍🏫 讲师端演示</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-edu-course.pages.dev/"><b>🌐 官网首页</b></a> ·
  <a href="https://itxinfei-edu-course.pages.dev/demo/admin/"><b>🖥 教务后台演示</b></a> ·
  <a href="https://itxinfei-edu-course.pages.dev/demo/app/"><b>📱 学员端演示</b></a> ·
  <a href="https://itxinfei-edu-course.pages.dev/demo/teacher/"><b>🧑‍🏫 讲师端演示</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-edu-course" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-edu-course" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-edu-course/releases">Releases</a>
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

<p align="center"><sub>演示站为静态 mock 数据，不连接真实后端、阿里云 OSS/VOD 与支付；访问码 <code>itxinfei</code>（Cloudflare 与 GitHub Pages 一致），教务后台 / 学员端 / 讲师端均为 <code>admin / demo123456</code>，已预填，点登录即可进入。完整后端部署见「本地启动」。GitHub Pages 为备用镜像。</sub></p>

---

> **一句话定位**：心飞课堂是 B2C 在线教育全栈练习项目，分后台运营平台与前台学习两端，覆盖课程发布与点播、讲师中心、订单会员、统计分析与用户中心，前后端分离，适合作为在线教育系统的学习与二次开发参考。

## 60 秒看懂：痛点 → 系统怎么解

| 你关心的 | 心飞课堂怎么处理 |
| --- | --- |
| 课程、讲师、订单、统计是多块业务，混在一起难维护 | 按领域拆成 12 个微服务 + 网关，各自的库与逻辑独立 |
| 后台运营与前台学习要两套界面 | 前后端分离：Vue 3 + Element Plus 管理端、Nuxt 前台学习端（课件规划） |
| 视频课要能上传、转码、点播 | 对接阿里云 OSS 存储与视频点播（VOD）服务 |
| 课程数据变更要同步到检索侧 | 用 Canal 订阅 MySQL binlog 做数据同步 |
| 运营要看课程与销售趋势 | 统计分析服务 + ECharts 图表呈现 |
| 讲师/课程批量数据要导入 | 集成 POI 做批量操作 |

## 三条主线

1. **教学域**：课程中心（后台管理 + 前台展现 + 视频播放）、讲师中心、统计分析、用户中心四大模块。
2. **微服务底座**：Spring Cloud Alibaba + Nacos 注册发现，网关统一路由，公共模块沉淀通用能力。
3. **云服务集成**：阿里云 OSS/VOD 处理视频，Canal 做数据同步，ECharts 做可视化。

## 技术架构

| 分层 | 技术选型 |
| --- | --- |
| 服务框架 | Spring Boot、Spring Cloud Alibaba、Nacos（注册/配置） |
| 网关 | `itxinfei-edu-api-gateway`，端口 8222 |
| 数据存储 | MySQL（`guli` 库，沿用历史库名）、Redis（6379） |
| 数据同步 | Canal 订阅 binlog（`itxinfei-edu-canal-client`） |
| 对象存储 / 视频 | 阿里云 OSS、阿里云视频点播 VOD |
| 前端 | Vue 3.5 + Element Plus 2.14（管理端 `itxinfei-edu-course-admin`，已由 Vue2 迁移至 Vite）、Nuxt（前台，课件规划） |
| 工具 | ECharts 图表、POI 批量导入、Easy Mock、Postman |

业务架构图与技术架构图见仓库 `Doc/` 目录（`心飞课堂业务架构.png`、`心飞课堂技术架构.png`）。

## 模块清单

**微服务（12 个）**：`itxinfei-edu-api-gateway`（网关）、`itxinfei-edu-service-acl`（权限）、`itxinfei-edu-service-cms`（内容管理）、`itxinfei-edu-service-edu`（课程）、`itxinfei-edu-service-msm`（短信）、`itxinfei-edu-service-order`（订单）、`itxinfei-edu-service-oss`（对象存储）、`itxinfei-edu-service-statistics`（统计）、`itxinfei-edu-service-ucenter`（用户中心）、`itxinfei-edu-service-vod`（视频点播）、`itxinfei-edu-canal-client`（数据同步）、`itxinfei-edu-common`（公共模块）。

**前端**：`itxinfei-edu-course-admin`（Vue 管理端）。

## 关键数字

以下数字来自仓库源码结构与服务配置，可核对：

- **12** 个 Maven 模块（含网关、11 个业务/公共模块），共 **183 个 Java 文件**
- 管理端 `itxinfei-edu-course-admin` 含 **24 个 Vue 页面**（Vue 3.5 + Element Plus 2.14 + Vite）
- **3** 个演示端：教务后台 / 学员端 / 讲师端（`admin / demo123456`）
- **4** 大业务模块（课程中心 / 讲师中心 / 统计分析 / 用户中心）
- 网关端口 **8222**，MySQL 库名 `guli`（沿用历史库名，非第三方品牌残留），Redis 端口 **6379**
- 注：当前仓库未随附 `.sql` 建库脚本，建表以各模块实体与课件 `Doc/` 设计图为准，部署时需自行初始化 `guli` 库

## 本地启动

1. 准备 MySQL、Redis、Nacos，并配置阿里云 OSS/VOD 的访问凭据（视频功能需要）。
2. 建库 `guli`（仓库当前未随附 `.sql` 脚本，需按实体与 `Doc/` 设计图自行建表初始化）。
3. 启动 Nacos，改各服务 `application.yml` 中的 Nacos 与数据库连接地址。
4. 根目录执行 `mvn clean install` 构建全部后端模块。
5. 依次启动 `itxinfei-edu-common` 及各 `itxinfei-edu-service-*`，最后启动网关 `itxinfei-edu-api-gateway`（8222）。
6. 前端：`itxinfei-edu-course-admin` 目录下 `npm install && npm run dev` 启动管理端；Nuxt 前台按需另行启动。

> 说明：这是多服务工程，没有一键启动脚本，需按依赖顺序逐个启动服务与前端。

## 边界与限制

- 这是**课程练习项目**，作为学习与二次开发参考，未做生产级安全审计与压测。
- 仓库未附在线演示站与系统 UI 截图；`Doc/` 下为业务/技术架构图，属设计图而非界面截图，不混充。
- 阿里云 OSS/VOD、短信等能力需要真实账号凭据，仓库内不含密钥。
- 数据库连接串中的 `localhost` 为本机默认值，部署到测试/生产需替换。
- 视频、图表等效果依赖外部云服务，离线环境无法完整体验。

## 界面截图

> 以下为仓库自带在线演示站（`docs/demo/`，静态演示数据，不对接真实后端）的真实运行截图，2026-12-15 用 Chrome 实拍，未做修饰。

<div align="center">
<img src="docs/screenshots/demo-admin.png" alt="运营后台 · 工作台" width="100%">
</div>

<p align="center"><sub>运营后台 · 工作台</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-narrow-01.png" alt="运营后台 · 1024 窄屏适配" width="100%">
</div>

<p align="center"><sub>运营后台 · 1024 窄屏适配</sub></p>

<div align="center">
<img src="docs/screenshots/demo-login.png" alt="运营后台 · 登录页" width="100%">
</div>

<p align="center"><sub>运营后台 · 登录页</sub></p>

<div align="center">
<img src="docs/screenshots/demo-portal.png" alt="演示入口页" width="100%">

<p align="center"><sub>以上截图取自在线演示环境（全假数据，非生产实例）</sub></p>
</div>

<p align="center"><sub>演示入口页</sub></p>

## 开源协议

基于 [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0) 开源，详见根目录 [LICENSE](LICENSE)。

## 联系

课程整理与练习代码，仅作参考；有疑问可以直接找我：

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- 微信公众号：心飞为你飞 · 扫码关注
  <img src="docs/心飞为你飞.jpg" alt="心飞为你飞 公众号二维码" width="160">
- Gitee：[gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub：[github.com/itxinfei](https://github.com/itxinfei)

## 商业交付方案

本仓源码以 Apache-2.0 协议开源，可自由修改与商用，不收授权费。若需要在此基础上部署上线、按你的业务改造，或由我方承担交付，请先看方案：

- [在线查看方案](docs/paid/商业交付方案-edu-course.md)　|　[下载 Word 版](docs/paid/商业交付方案-edu-course.docx)
- 咨询与报价：itxinfei@gmail.com
