CREATE SCHEMA IF NOT EXISTS HANGCAI;
SET SCHEMA HANGCAI;

CREATE TABLE hc_user (
  id VARCHAR(32) PRIMARY KEY,
  openid VARCHAR(64) UNIQUE,
  name VARCHAR(64),
  avatar VARCHAR(512),
  phone VARCHAR(32),
  company VARCHAR(128),
  role VARCHAR(32) DEFAULT 'user',
  cert_type VARCHAR(64),
  status VARCHAR(32) DEFAULT 'enabled',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE hc_admin_user (
  id VARCHAR(32) PRIMARY KEY,
  username VARCHAR(64) NOT NULL UNIQUE,
  password_hash VARCHAR(128) NOT NULL,
  name VARCHAR(64),
  role VARCHAR(32) DEFAULT 'admin',
  status VARCHAR(32) DEFAULT 'enabled',
  last_login_at TIMESTAMP,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE hc_banner (
  id VARCHAR(32) PRIMARY KEY,
  title VARCHAR(128) NOT NULL,
  image_url VARCHAR(512) NOT NULL,
  link_type VARCHAR(16) DEFAULT 'none',
  link_url VARCHAR(512),
  sort_no INT DEFAULT 0,
  enabled TINYINT DEFAULT 1,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE hc_intro_stat (
  id VARCHAR(32) PRIMARY KEY,
  label VARCHAR(64) NOT NULL,
  value VARCHAR(64) NOT NULL,
  sort_no INT DEFAULT 0,
  enabled TINYINT DEFAULT 1
);

CREATE TABLE hc_qualification (
  id VARCHAR(32) PRIMARY KEY,
  name VARCHAR(64) NOT NULL,
  icon VARCHAR(64),
  sort_no INT DEFAULT 0,
  enabled TINYINT DEFAULT 1
);

CREATE TABLE hc_equipment (
  id VARCHAR(32) PRIMARY KEY,
  name VARCHAR(128) NOT NULL,
  image_url VARCHAR(512),
  status VARCHAR(32),
  load_rate INT DEFAULT 0,
  specs_json CLOB,
  sort_no INT DEFAULT 0,
  enabled TINYINT DEFAULT 1,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE hc_news_category (
  id VARCHAR(32) PRIMARY KEY,
  name VARCHAR(64) NOT NULL,
  sort_no INT DEFAULT 0,
  enabled TINYINT DEFAULT 1
);

CREATE TABLE hc_news (
  id VARCHAR(32) PRIMARY KEY,
  category_id VARCHAR(32),
  category_name VARCHAR(64),
  title VARCHAR(256) NOT NULL,
  summary VARCHAR(1024),
  image_url VARCHAR(512),
  author VARCHAR(64),
  content_html CLOB,
  views INT DEFAULT 0,
  likes INT DEFAULT 0,
  is_hot TINYINT DEFAULT 0,
  is_featured TINYINT DEFAULT 0,
  published_at TIMESTAMP,
  status VARCHAR(32) DEFAULT 'published',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE hc_service_category (
  id VARCHAR(32) PRIMARY KEY,
  name VARCHAR(64) NOT NULL,
  sort_no INT DEFAULT 0,
  enabled TINYINT DEFAULT 1
);

CREATE TABLE hc_service (
  id VARCHAR(32) PRIMARY KEY,
  category_id VARCHAR(32),
  name VARCHAR(128) NOT NULL,
  description VARCHAR(1024),
  image_url VARCHAR(512),
  images_json CLOB,
  price DECIMAL(12,2),
  price_text VARCHAR(64),
  price_type VARCHAR(16) DEFAULT 'fixed',
  badge VARCHAR(64),
  badge_type VARCHAR(32),
  tags_json CLOB,
  specs_json CLOB,
  provider_name VARCHAR(128),
  provider_cert VARCHAR(128),
  sales INT DEFAULT 0,
  status VARCHAR(32) DEFAULT 'published',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE hc_cart_item (
  id VARCHAR(32) PRIMARY KEY,
  user_id VARCHAR(32) NOT NULL,
  service_id VARCHAR(32) NOT NULL,
  spec VARCHAR(128),
  quantity INT DEFAULT 1,
  checked TINYINT DEFAULT 1,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE hc_address (
  id VARCHAR(32) PRIMARY KEY,
  user_id VARCHAR(32) NOT NULL,
  name VARCHAR(64) NOT NULL,
  phone VARCHAR(32) NOT NULL,
  province VARCHAR(64),
  city VARCHAR(64),
  district VARCHAR(64),
  detail VARCHAR(256),
  is_default TINYINT DEFAULT 0,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE hc_order (
  id VARCHAR(32) PRIMARY KEY,
  order_no VARCHAR(64) NOT NULL UNIQUE,
  user_id VARCHAR(32) NOT NULL,
  status VARCHAR(32) DEFAULT 'pending',
  total_amount DECIMAL(12,2) DEFAULT 0,
  freight DECIMAL(12,2) DEFAULT 0,
  address_snapshot CLOB,
  pay_time TIMESTAMP,
  complete_time TIMESTAMP,
  refund_reason VARCHAR(512),
  refund_amount DECIMAL(12,2),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE hc_order_item (
  id VARCHAR(32) PRIMARY KEY,
  order_id VARCHAR(32) NOT NULL,
  service_id VARCHAR(32),
  service_name VARCHAR(128) NOT NULL,
  spec VARCHAR(128),
  image_url VARCHAR(512),
  price DECIMAL(12,2) DEFAULT 0,
  quantity INT DEFAULT 1,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE hc_invoice (
  id VARCHAR(32) PRIMARY KEY,
  user_id VARCHAR(32) NOT NULL,
  order_id VARCHAR(32),
  type VARCHAR(32) NOT NULL,
  title VARCHAR(128) NOT NULL,
  tax_no VARCHAR(64),
  phone VARCHAR(32),
  bank VARCHAR(128),
  bank_account VARCHAR(64),
  status VARCHAR(32) DEFAULT '审核中',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE hc_wallet_record (
  id VARCHAR(32) PRIMARY KEY,
  user_id VARCHAR(32) NOT NULL,
  title VARCHAR(128) NOT NULL,
  amount DECIMAL(12,2) NOT NULL,
  record_type VARCHAR(8) NOT NULL,
  frozen TINYINT DEFAULT 0,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE hc_contract (
  id VARCHAR(32) PRIMARY KEY,
  user_id VARCHAR(32),
  title VARCHAR(128) NOT NULL,
  summary VARCHAR(512),
  url VARCHAR(512),
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE hc_consult_booking (
  id VARCHAR(32) PRIMARY KEY,
  user_id VARCHAR(32),
  name VARCHAR(64) NOT NULL,
  phone VARCHAR(32) NOT NULL,
  company VARCHAR(128),
  topic VARCHAR(128),
  description VARCHAR(1024),
  status VARCHAR(32) DEFAULT '已预约',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_news_category ON hc_news(category_id);
CREATE INDEX idx_news_status ON hc_news(status, published_at);
CREATE INDEX idx_service_category ON hc_service(category_id);
CREATE INDEX idx_cart_user ON hc_cart_item(user_id);
CREATE INDEX idx_order_user ON hc_order(user_id, status);
CREATE INDEX idx_invoice_user ON hc_invoice(user_id, status);
