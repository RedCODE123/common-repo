-- 初始化用户表
CREATE TABLE IF NOT EXISTS sys_user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '用户ID',
    username VARCHAR(64) NOT NULL COMMENT '用户名',
    password VARCHAR(256) NOT NULL COMMENT '密码',
    nickname VARCHAR(64) COMMENT '昵称',
    email VARCHAR(128) COMMENT '邮箱',
    phone VARCHAR(32) COMMENT '手机号',
    status INT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    create_time DATETIME COMMENT '创建时间',
    update_time DATETIME COMMENT '更新时间',
    create_by VARCHAR(64) COMMENT '创建人',
    update_by VARCHAR(64) COMMENT '更新人',
    UNIQUE KEY uk_username (username)
);

-- 插入测试数据
INSERT INTO sys_user (username, password, nickname, email, phone, status, create_time, update_time, create_by, update_by) VALUES
('admin', 'encrypted_admin123', '管理员', 'admin@example.com', '13800138000', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'system', 'system'),
('user1', 'encrypted_user123', '张三', 'user1@example.com', '13800138001', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'system', 'system'),
('user2', 'encrypted_user123', '李四', 'user2@example.com', '13800138002', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'system', 'system');
