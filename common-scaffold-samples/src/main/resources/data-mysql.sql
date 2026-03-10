-- ============================================
-- 测试数据初始化脚本
-- ============================================

-- 插入用户数据
INSERT INTO sys_user (username, password, nickname, email, phone, status, create_by, update_by) VALUES
('admin', 'encrypted_admin123', '系统管理员', 'admin@example.com', '13800138000', 1, 'system', 'system'),
('user1', 'encrypted_user123', '张三', 'user1@example.com', '13800138001', 1, 'system', 'system'),
('user2', 'encrypted_user123', '李四', 'user2@example.com', '13800138002', 1, 'system', 'system'),
('user3', 'encrypted_user123', '王五', 'user3@example.com', '13800138003', 0, 'system', 'system');

-- 插入角色数据
INSERT INTO sys_role (role_code, role_name, description, status, create_by, update_by) VALUES
('ADMIN', '超级管理员', '拥有系统全部权限', 1, 'system', 'system'),
('USER', '普通用户', '普通用户权限', 1, 'system', 'system'),
('GUEST', '访客', '只读权限', 1, 'system', 'system');

-- 插入权限数据
INSERT INTO sys_permission (perm_code, perm_name, perm_type, resource_path, parent_id, sort_order, status, create_by, update_by) VALUES
('system:user', '用户管理', 'MENU', '/system/user', 0, 1, 1, 'system', 'system'),
('system:user:list', '用户列表', 'API', 'GET:/samples/user/listUsers', 1, 1, 1, 'system', 'system'),
('system:user:get', '查看用户', 'API', 'GET:/samples/user/getUser', 1, 2, 1, 'system', 'system'),
('system:user:create', '创建用户', 'API', 'POST:/samples/user/createUser', 1, 3, 1, 'system', 'system'),
('system:user:update', '更新用户', 'API', 'POST:/samples/user/updateUser', 1, 4, 1, 'system', 'system'),
('system:user:delete', '删除用户', 'API', 'POST:/samples/user/deleteUser', 1, 5, 1, 'system', 'system');

-- 插入用户角色关联
INSERT INTO sys_user_role (user_id, role_id, create_by) VALUES
(1, 1, 'system'),
(2, 2, 'system'),
(3, 2, 'system'),
(4, 3, 'system');

-- 插入角色权限关联（管理员拥有所有权限）
INSERT INTO sys_role_permission (role_id, permission_id, create_by) VALUES
(1, 1, 'system'),
(1, 2, 'system'),
(1, 3, 'system'),
(1, 4, 'system'),
(1, 5, 'system'),
(1, 6, 'system'),
(2, 1, 'system'),
(2, 2, 'system'),
(2, 3, 'system'),
(3, 2, 'system');
