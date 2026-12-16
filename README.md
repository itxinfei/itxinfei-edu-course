# 心飞课堂 · B2C 在线教育全栈项目

> 官网：<https://itxinfei-edu-course.pages.dev/> ｜ 演示：<https://itxinfei-edu-course.pages.dev/demo/>（访问码 itxinfei） ｜ 仓库：<https://gitee.com/itxinfei/itxinfei-edu-course> · <https://github.com/itxinfei/itxinfei-edu-course>

<a href="https://gitee.com/itxinfei/itxinfei-edu-course/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-edu-course/badge/star.svg?theme=gvp" alt="star"></a>
<a href="https://gitee.com/itxinfei/itxinfei-edu-course/members"><img src="https://gitee.com/itxinfei/itxinfei-edu-course/badge/fork.svg?theme=gvp" alt="fork"></a>
![Java](https://img.shields.io/badge/Java-25-2563eb?style=flat-square)
![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-Alibaba-2563eb?style=flat-square)
![Vue](https://img.shields.io/badge/Vue-Element%20UI-2563eb?style=flat-square)
![License](https://img.shields.io/badge/License-Apache--2.0-2563eb?style=flat-square)

> **一句话定位**：心飞课堂是 B2C 在线教育全栈练习项目，分后台运营平台与前台学习两端，覆盖课程发布与点播、讲师中心、订单会员、统计分析与用户中心，前后端分离，适合作为在线教育系统的学习与二次开发参考。

仓库：<https://gitee.com/itxinfei/itxinfei-edu-course> · <https://github.com/itxinfei/itxinfei-edu-course>

## 60 秒看懂：痛点 → 系统怎么解

| 你关心的 | 心飞课堂怎么处理 |
| --- | --- |
| 课程、讲师、订单、统计是多块业务，混在一起难维护 | 按领域拆成 12 个微服务 + 网关，各自的库与逻辑独立 |
| 后台运营与前台学习要两套界面 | 前后端分离：Vue + Element UI 管理端、Nuxt 前台学习端 |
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
| 网关 | `guli-api-gateway`，端口 8222 |
| 数据存储 | MySQL（`guli` 库）、Redis（6379） |
| 数据同步 | Canal 订阅 binlog（`guli-canal-client`） |
| 对象存储 / 视频 | 阿里云 OSS、阿里云视频点播 VOD |
| 前端 | Vue + Element UI（管理端 `guli-admin`）、Nuxt（前台） |
| 工具 | ECharts 图表、POI 批量导入、Easy Mock、Postman |

业务架构图与技术架构图见仓库 `Doc/` 目录（`心飞课堂业务架构.png`、`心飞课堂技术架构.png`）。

## 模块清单

**微服务（12 个）**：`guli-api-gateway`（网关）、`guli-service-acl`（权限）、`guli-service-cms`（内容管理）、`guli-service-edu`（课程）、`guli-service-msm`（短信）、`guli-service-order`（订单）、`guli-service-oss`（对象存储）、`guli-service-statistics`（统计）、`guli-service-ucenter`（用户中心）、`guli-service-vod`（视频点播）、`guli-canal-client`（数据同步）、`guli-common`（公共模块）。

**前端**：`guli-admin`（Vue 管理端）。

## 关键数字

以下数字来自仓库源码结构与服务配置，可核对：

- **12** 个后端模块（含网关、11 个业务/公共模块）
- **4** 大业务模块（课程中心 / 讲师中心 / 统计分析 / 用户中心）
- 网关端口 **8222**，MySQL 库名 `guli`，Redis 端口 **6379**

## 本地启动

1. 准备 MySQL、Redis、Nacos，并配置阿里云 OSS/VOD 的访问凭据（视频功能需要）。
2. 建库 `guli`，导入各模块 `src/main/resources` 下的建库脚本。
3. 启动 Nacos，改各服务 `application.yml` 中的 Nacos 与数据库连接地址。
4. 根目录执行 `mvn clean install` 构建全部后端模块。
5. 依次启动 `guli-common` 及各 `guli-service-*`，最后启动网关 `guli-api-gateway`（8222）。
6. 前端：`guli-admin` 目录下 `npm install && npm run dev` 启动管理端；Nuxt 前台按需另行启动。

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