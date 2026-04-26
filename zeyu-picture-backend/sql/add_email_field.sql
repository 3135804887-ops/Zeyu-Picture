-- 添加邮箱字段到用户表
ALTER TABLE user
    ADD COLUMN email VARCHAR(256) NULL COMMENT '邮箱',
    ADD UNIQUE KEY uk_email (email);
