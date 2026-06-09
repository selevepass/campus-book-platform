-- =============================================
-- 校园二手书交易平台 - 数据库初始化脚本
-- =============================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS campus_book_platform
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE campus_book_platform;

-- 用户表
CREATE TABLE IF NOT EXISTS user (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  username VARCHAR(50) NOT NULL COMMENT '用户名',
  password VARCHAR(255) NOT NULL COMMENT '加密密码',
  email VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
  phone VARCHAR(20) DEFAULT NULL COMMENT '手机号',
  student_id VARCHAR(20) DEFAULT NULL COMMENT '学号/工号',
  nickname VARCHAR(50) DEFAULT NULL COMMENT '昵称',
  avatar VARCHAR(255) DEFAULT NULL COMMENT '头像URL',
  role TINYINT NOT NULL DEFAULT 0 COMMENT '角色：0-学生 1-教师 2-运营 3-管理员',
  teacher_verified TINYINT NOT NULL DEFAULT 0 COMMENT '教师认证状态：0-未认证 1-已认证',
  campus VARCHAR(50) DEFAULT NULL COMMENT '校区',
  balance DECIMAL(10,2) NOT NULL DEFAULT 0.00 COMMENT '账户余额',
  status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-禁用 1-正常',
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (id),
  UNIQUE KEY uk_username (username),
  UNIQUE KEY uk_email (email),
  UNIQUE KEY uk_phone (phone),
  UNIQUE KEY uk_student_id (student_id),
  KEY idx_role (role),
  KEY idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';