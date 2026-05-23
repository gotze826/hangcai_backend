# 航材热工平台后端

基于小程序项目 `/Users/linmeichen/projects/hangcai-miniprogram` 的 `DESIGN.md` 与 `utils/api.js` 生成，提供小程序端接口和 PC 后台管理端接口。

## 技术配置

- JDK: 21
- Spring Boot: 3.3.7
- 数据库: 达梦数据库 DM8，配置已预留在 `src/main/resources/application.yml`
- API 前缀: `/v1`
- 统一响应: `{ "code": 0, "message": "success", "data": ... }`
- 鉴权: `Authorization: Bearer <token>`

## 运行

```bash
mvn spring-boot:run
```

当前机器检测到默认 Java 为 11 且未安装 Maven。请先安装 JDK 21 与 Maven，或在 IDE 中配置 JDK 21 后运行。

达梦 JDBC 驱动如无法从仓库解析，可从达梦安装目录获取 `DmJdbcDriver18.jar` 并安装：

```bash
mvn install:install-file \
  -Dfile=/path/to/DmJdbcDriver18.jar \
  -DgroupId=com.dameng \
  -DartifactId=DmJdbcDriver18 \
  -Dversion=8.1.3.140 \
  -Dpackaging=jar
```

## 小程序端接口

已覆盖小程序 `utils/api.js` 中预留接口：

- 用户: `POST /user/login`, `GET/PUT /user/info`
- 首页: `/home/banners`, `/home/intro`, `/home/qualifications`, `/home/tech-data`, `/home/equipment`
- 新闻: `/news/categories`, `/news/featured`, `/news/list`, `/news/detail/{id}`
- 通用详情: `/content/detail?type=news|service|page&id=...`
- 商城: `/mall/categories`, `/mall/services`, `/mall/service/{id}`
- 购物车: `/cart/list`, `/cart/add`, `/cart/update`, `/cart/remove`, `/cart/checkout`
- 订单: `/order/list`, `/order/detail/{id}`
- 发票: `/invoice/apply`
- 地址: `/address/list`, `/address/add`
- 账户与合同: `/wallet/overview`, `/contracts/list`
- 咨询预约: `/consult/book`

## PC 后台接口

- 登录: `POST /admin/login`
- 概览: `GET /admin/dashboard`
- 用户管理: `GET /admin/users`
- 新闻管理: `GET/POST /admin/news`, `PUT/DELETE /admin/news/{id}`
- 服务管理: `GET/POST /admin/services`, `PUT/DELETE /admin/services/{id}`
- 订单管理: `GET /admin/orders`, `PUT /admin/orders/{id}/status`
- 发票管理: `GET /admin/invoices`, `PUT /admin/invoices/{id}/status`
- 预约管理: `GET /admin/consult-bookings`, `PUT /admin/consult-bookings/{id}/status`

建表字段见 `docs/database-schema.md`，达梦建表 SQL 见 `src/main/resources/schema-dm.sql`。