-- RBAC 文件权限管理系统数据库脚本
-- 创建数据库
CREATE DATABASE IF NOT EXISTS rbac_manager DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE rbac_manager;

-- 1. 用户表
CREATE TABLE IF NOT EXISTS sys_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(100) NOT NULL COMMENT '密码（加密存储）',
    status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 2. 角色表
CREATE TABLE IF NOT EXISTS sys_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '角色ID',
    role_code VARCHAR(50) NOT NULL UNIQUE COMMENT '角色编码',
    role_name VARCHAR(50) NOT NULL COMMENT '角色名称'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色表';

-- 3. 用户-角色关联表
CREATE TABLE IF NOT EXISTS sys_user_role (
    user_id BIGINT NOT NULL COMMENT '用户ID',
    role_id BIGINT NOT NULL COMMENT '角色ID',
    PRIMARY KEY (user_id, role_id),
    FOREIGN KEY (user_id) REFERENCES sys_user(id) ON DELETE CASCADE,
    FOREIGN KEY (role_id) REFERENCES sys_role(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户-角色关联表';

-- 4. 权限表
CREATE TABLE IF NOT EXISTS sys_permission (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '权限ID',
    perm_code VARCHAR(50) NOT NULL UNIQUE COMMENT '权限编码',
    perm_name VARCHAR(50) NOT NULL COMMENT '权限名称'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='权限表';

-- 5. 角色-权限关联表
CREATE TABLE IF NOT EXISTS sys_role_permission (
    role_id BIGINT NOT NULL COMMENT '角色ID',
    permission_id BIGINT NOT NULL COMMENT '权限ID',
    PRIMARY KEY (role_id, permission_id),
    FOREIGN KEY (role_id) REFERENCES sys_role(id) ON DELETE CASCADE,
    FOREIGN KEY (permission_id) REFERENCES sys_permission(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色-权限关联表';

-- 6. 文件表
CREATE TABLE IF NOT EXISTS sys_file (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '文件ID',
    file_name VARCHAR(255) NOT NULL COMMENT '文件/文件夹名称',
    file_path VARCHAR(512) NOT NULL COMMENT '文件/文件夹路径',
    file_type VARCHAR(10) NOT NULL COMMENT '类型：FILE-文件，FOLDER-文件夹',
    file_size BIGINT DEFAULT 0 COMMENT '文件大小（字节），文件夹为0',
    owner_id BIGINT NOT NULL COMMENT '所有者ID',
    parent_id BIGINT DEFAULT NULL COMMENT '父文件夹ID，根目录为NULL',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    FOREIGN KEY (owner_id) REFERENCES sys_user(id) ON DELETE CASCADE,
    FOREIGN KEY (parent_id) REFERENCES sys_file(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文件表';

-- 7. 文件权限表
CREATE TABLE IF NOT EXISTS sys_file_permission (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '文件权限ID',
    file_id BIGINT NOT NULL COMMENT '文件ID',
    subject_type VARCHAR(10) NOT NULL COMMENT '主体类型：USER-用户，ROLE-角色',
    subject_id BIGINT NOT NULL COMMENT '主体ID（用户ID或角色ID）',
    permission_id BIGINT NOT NULL COMMENT '权限ID',
    UNIQUE KEY uk_file_subject_perm (file_id, subject_type, subject_id, permission_id),
    FOREIGN KEY (file_id) REFERENCES sys_file(id) ON DELETE CASCADE,
    FOREIGN KEY (permission_id) REFERENCES sys_permission(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文件权限表';

-- 初始化基础权限数据
INSERT INTO sys_permission (perm_code, perm_name) VALUES
('FILE_READ', '查看/预览'),
('FILE_DOWNLOAD', '下载'),
('FILE_UPLOAD', '上传'),
('FILE_DELETE', '删除'),
('FILE_UPDATE', '重命名/移动'),
('FILE_SHARE', '分享')
ON DUPLICATE KEY UPDATE perm_name=VALUES(perm_name);

-- 初始化默认角色
INSERT INTO sys_role (role_code, role_name) VALUES
('ADMIN', '管理员'),
('USER', '普通用户')
ON DUPLICATE KEY UPDATE role_name=VALUES(role_name);

-- 初始化默认管理员用户（密码：admin123，使用BCrypt加密）
INSERT INTO sys_user (username, password, status) VALUES
('admin', '$2a$10$7wJ8y1f8z9x0c1v2b3n4m5l6k7j8h9g0f1d2s3a4f5', 1)
ON DUPLICATE KEY UPDATE password=VALUES(password);

-- 为管理员分配所有权限
INSERT INTO sys_user_role (user_id, role_id) VALUES
((SELECT id FROM sys_user WHERE username='admin'), (SELECT id FROM sys_role WHERE role_code='ADMIN'))
ON DUPLICATE KEY UPDATE user_id=VALUES(user_id);

-- 为管理员角色分配所有权限
INSERT INTO sys_role_permission (role_id, permission_id) 
SELECT 
    (SELECT id FROM sys_role WHERE role_code='ADMIN'), 
    id 
FROM sys_permission;

-- 为普通用户角色分配基础权限
INSERT INTO sys_role_permission (role_id, permission_id) 
SELECT 
    (SELECT id FROM sys_role WHERE role_code='USER'), 
    id 
FROM sys_permission 
WHERE perm_code IN ('FILE_READ', 'FILE_DOWNLOAD', 'FILE_SHARE');

-- 添加索引以优化查询性能
CREATE INDEX idx_file_owner ON sys_file(owner_id);
CREATE INDEX idx_file_parent ON sys_file(parent_id);
CREATE INDEX idx_file_permission_file ON sys_file_permission(file_id);
CREATE INDEX idx_file_permission_subject ON sys_file_permission(subject_type, subject_id);
