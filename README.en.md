<p align="center"><img src="docs/brand/banner.png" alt="ITXINFEI EDU COURSE" width="100%"/></p>

<h1 align="center">ITXINFEI EDU COURSE · B2C Online Education Platform</h1>

<p align="center">
  <b>Course publishing &amp; VOD · Lecturer center · Orders &amp; membership · Statistics · User center</b><br/>
  12 Maven modules, 183 Java files, 24 frontend pages, 3 demo portals; Spring Boot 4.0.10 + Spring Cloud Alibaba 2025.1.0.0 + JDK 25
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-edu-course/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-edu-course/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-edu-course/demo/app/"><b>📱 Student Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-edu-course/demo/teacher/"><b>🧑‍🏫 Teacher Demo</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-edu-course.pages.dev/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei-edu-course.pages.dev/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei-edu-course.pages.dev/demo/app/"><b>📱 Student Demo</b></a> ·
  <a href="https://itxinfei-edu-course.pages.dev/demo/teacher/"><b>🧑‍🏫 Teacher Demo</b></a>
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

<p align="center"><a href="README.md">简体中文</a> · <b>English</b></p>

<p align="center"><sub>The demos are static mock data and do not connect to a real backend, Aliyun OSS/VOD or payment. Entry code <code>itxinfei</code> (identical on Cloudflare and GitHub Pages); the admin / student / teacher portals all use <code>admin / demo123456</code>, prefilled — just click login. Full backend deployment follows "Local startup". GitHub Pages is the backup mirror.</sub></p>

---

ITXINFEI Edu Course is a B2C online-education full-stack practice project, split into an operations back office and a learner-facing site. It covers course publishing and video-on-demand, a lecturer center, orders and membership, statistics and a user center, with a separated frontend/backend architecture.

## 60-second overview: pain points → solution

| Pain point | Solution |
| --- | --- |
| Courses, lecturers, orders and statistics are mixed in one codebase | Split into 12 Maven modules (gateway + domain services + common) with independent logic |
| Back office and learner site need two UIs | Separated frontend/backend: Vue 3 + Element Plus admin, Nuxt learner site (course plan) |
| Video lessons need upload, transcoding and playback | Aliyun OSS storage and VOD (video-on-demand) |
| Course changes must sync to the search side | Canal subscribes to MySQL binlog for data sync |
| Operations need course/sales trends | Statistics service + ECharts charts |
| Bulk lecturer/course data import | Apache POI batch import |

## Three main lines

1. **Teaching domain**: course center (admin + learner + video playback), lecturer center, statistics, user center.
2. **Microservice foundation**: Spring Cloud Alibaba + Nacos registry/config, unified gateway routing, common module.
3. **Cloud integration**: Aliyun OSS/VOD for video, Canal for data sync, ECharts for visualization.

## Architecture

| Layer | Technology |
| --- | --- |
| Service framework | Spring Boot, Spring Cloud Alibaba, Nacos (registry/config) |
| Gateway | `itxinfei-edu-api-gateway`, port 8222 |
| Data storage | MySQL (`guli` schema, legacy name), Redis (6379) |
| Data sync | Canal binlog subscription (`itxinfei-edu-canal-client`) |
| Object storage / video | Aliyun OSS, Aliyun VOD |
| Frontend | Vue 3.5 + Element Plus 2.14 (`itxinfei-edu-course-admin`, migrated from Vue 2 to Vite), Nuxt learner site (course plan) |
| Tools | ECharts, POI, Easy Mock, Postman |

Business and technical architecture diagrams are under `Doc/` (`心飞课堂业务架构.png`, `心飞课堂技术架构.png`).

## Module list

**12 Maven modules**: `itxinfei-edu-api-gateway` (gateway), `itxinfei-edu-service-acl` (auth), `itxinfei-edu-service-cms` (content), `itxinfei-edu-service-edu` (courses), `itxinfei-edu-service-msm` (SMS), `itxinfei-edu-service-order` (orders), `itxinfei-edu-service-oss` (object storage), `itxinfei-edu-service-statistics` (statistics), `itxinfei-edu-service-ucenter` (user center), `itxinfei-edu-service-vod` (VOD), `itxinfei-edu-canal-client` (data sync), `itxinfei-edu-common` (shared module).

**Frontend**: `itxinfei-edu-course-admin` (Vue 3 admin console).

## Key numbers

The figures come from the repository source structure and service configuration; they are structure/version statistics, not load-test data:

- **12 Maven modules** (gateway + 11 business/common modules), **183 Java files**
- `itxinfei-edu-course-admin` contains **24 Vue pages** (Vue 3.5 + Element Plus 2.14 + Vite)
- **3 demo portals**: admin / student / teacher (`admin / demo123456`)
- **4 core business domains**: course center / lecturer center / statistics / user center
- Gateway port **8222**, MySQL schema `guli` (legacy schema name, not a brand reference), Redis port **6379**
- Note: the repository does not ship `.sql` init scripts; create the `guli` schema from entities and the `Doc/` design diagrams before deployment.

## Local startup

1. Prepare MySQL, Redis and Nacos; configure Aliyun OSS/VOD credentials for video features.
2. Create the `guli` schema and initialise tables (no `.sql` is shipped; derive DDL from entities and `Doc/`).
3. Start Nacos and update Nacos/database addresses in each service's `application.yml`.
4. Run `mvn clean install` at the root to build all modules.
5. Start `itxinfei-edu-common` and the `itxinfei-edu-service-*` modules in dependency order, then the gateway `itxinfei-edu-api-gateway` (8222).
6. Frontend: `cd itxinfei-edu-course-admin && npm install && npm run dev`; the Nuxt learner site is started separately if available.

> This is a multi-service project with no one-click startup script; start services and frontends in dependency order.

## Interface screenshots

> The following are real screenshots of the repo's bundled online demo (`docs/demo/`, static mock data, no real backend), captured with Chrome on 2026-12-15 without retouching.

<div align="center">
<img src="docs/screenshots/demo-admin.png" alt="Admin console · Workbench" width="100%">
</div>

<p align="center"><sub>Admin console · Workbench</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-narrow-01.png" alt="Admin console · 1024 narrow-screen adaptation" width="100%">
</div>

<p align="center"><sub>Admin console · 1024 narrow-screen adaptation</sub></p>

<div align="center">
<img src="docs/screenshots/demo-login.png" alt="Admin console · Login page" width="100%">
</div>

<p align="center"><sub>Admin console · Login page</sub></p>

<div align="center">
<img src="docs/screenshots/demo-portal.png" alt="Demo entry portal" width="100%">
</div>

<p align="center"><sub>Demo entry portal</sub></p>

## Boundaries and limitations

- This is a **course practice project** for learning and secondary development; no production-grade security audit or load test has been performed.
- The repository ships an online demo (`docs/demo/`) with static mock data and UI screenshots; `Doc/` contains architecture diagrams, not interface screenshots.
- Aliyun OSS/VOD and SMS capabilities require real account credentials; the repository contains no secrets.
- `localhost` database connection strings are local defaults and must be replaced in test/production.
- Video and chart effects depend on external cloud services and cannot be fully experienced offline.

## License

Released under the Apache License 2.0; see [LICENSE](LICENSE).

## Contact

One of the ITXINFEI series projects, continuously maintained and iterated:

- Email: [itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ: 747011882 · QQ group: [661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- WeChat official account: 心飞为你飞
- Gitee: [gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub: [github.com/itxinfei](https://github.com/itxinfei)
