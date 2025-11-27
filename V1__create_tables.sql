-- V1__create_tables.sql
CREATE TABLE IF NOT EXISTS role (id BIGINT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(255));
CREATE TABLE IF NOT EXISTS users (id BIGINT AUTO_INCREMENT PRIMARY KEY, username VARCHAR(255), email VARCHAR(255), password VARCHAR(255));
CREATE TABLE IF NOT EXISTS user_roles (user_id BIGINT, role_id BIGINT);
-- other tables created by JPA as needed
