# 达梦数据库建表字段

建议 schema 名称：`HANGCAI`。主键使用 `VARCHAR(32)`，金额使用 `DECIMAL(12,2)`，时间使用 `TIMESTAMP`，布尔值使用 `TINYINT`。

| 表名 | 说明 | 关键字段 |
| --- | --- | --- |
| `hc_user` | 小程序用户 | `id`, `openid`, `name`, `avatar`, `phone`, `company`, `role`, `cert_type`, `status`, `created_at`, `updated_at` |
| `hc_admin_user` | PC 后台用户 | `id`, `username`, `password_hash`, `name`, `role`, `status`, `last_login_at`, `created_at`, `updated_at` |
| `hc_banner` | 首页轮播 | `id`, `title`, `image_url`, `link_type`, `link_url`, `sort_no`, `enabled`, `created_at`, `updated_at` |
| `hc_intro_stat` | 首页简介统计项 | `id`, `label`, `value`, `sort_no`, `enabled` |
| `hc_qualification` | 资质能力 | `id`, `name`, `icon`, `sort_no`, `enabled` |
| `hc_equipment` | 设备能力 | `id`, `name`, `image_url`, `status`, `load_rate`, `specs_json`, `sort_no`, `enabled`, `created_at`, `updated_at` |
| `hc_news_category` | 新闻分类 | `id`, `name`, `sort_no`, `enabled` |
| `hc_news` | 新闻资讯 | `id`, `category_id`, `category_name`, `title`, `summary`, `image_url`, `author`, `content_html`, `views`, `likes`, `is_hot`, `is_featured`, `published_at`, `status`, `created_at`, `updated_at` |
| `hc_service_category` | 服务分类 | `id`, `name`, `sort_no`, `enabled` |
| `hc_service` | 商城服务 | `id`, `category_id`, `name`, `description`, `image_url`, `images_json`, `price`, `price_text`, `price_type`, `badge`, `badge_type`, `tags_json`, `specs_json`, `provider_name`, `provider_cert`, `sales`, `status`, `created_at`, `updated_at` |
| `hc_cart_item` | 购物车 | `id`, `user_id`, `service_id`, `spec`, `quantity`, `checked`, `created_at`, `updated_at` |
| `hc_address` | 收货地址 | `id`, `user_id`, `name`, `phone`, `province`, `city`, `district`, `detail`, `is_default`, `created_at`, `updated_at` |
| `hc_order` | 订单主表 | `id`, `order_no`, `user_id`, `status`, `total_amount`, `freight`, `address_snapshot`, `pay_time`, `complete_time`, `refund_reason`, `refund_amount`, `created_at`, `updated_at` |
| `hc_order_item` | 订单明细 | `id`, `order_id`, `service_id`, `service_name`, `spec`, `image_url`, `price`, `quantity`, `created_at` |
| `hc_invoice` | 发票申请 | `id`, `user_id`, `order_id`, `type`, `title`, `tax_no`, `phone`, `bank`, `bank_account`, `status`, `created_at`, `updated_at` |
| `hc_wallet_record` | 账户流水 | `id`, `user_id`, `title`, `amount`, `record_type`, `frozen`, `created_at` |
| `hc_contract` | 合同协议 | `id`, `user_id`, `title`, `summary`, `url`, `updated_at`, `created_at` |
| `hc_consult_booking` | 技术咨询预约 | `id`, `user_id`, `name`, `phone`, `company`, `topic`, `description`, `status`, `created_at`, `updated_at` |

字段枚举建议：

- 用户角色：`admin`, `user`, `engineer`
- 订单状态：`pending`, `processing`, `completed`, `refund`
- 服务价格类型：`fixed`, `custom`
- 内容状态：`draft`, `published`, `offline`
- 发票状态：`审核中`, `已开票`, `已驳回`

完整 DDL 已写入 `src/main/resources/schema-dm.sql`。
