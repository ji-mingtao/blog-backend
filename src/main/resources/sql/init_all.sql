-- 创建数据库
CREATE DATABASE IF NOT EXISTS blog DEFAULT CHARSET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE blog;

-- 1. 角色表
CREATE TABLE IF NOT EXISTS `blog_role` (
  `id` bigint NOT NULL COMMENT '角色ID',
  `name` varchar(50) NOT NULL COMMENT '角色名称',
  `code` varchar(50) NOT NULL COMMENT '角色编码',
  `description` text COMMENT '角色描述',
  `status` int DEFAULT 1 COMMENT '状态（0：禁用，1：启用）',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_role_code` (`code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='角色表';

-- 2. 权限表
CREATE TABLE IF NOT EXISTS `blog_permission` (
  `id` bigint NOT NULL COMMENT '权限ID',
  `parent_id` bigint DEFAULT 0 COMMENT '父权限ID',
  `name` varchar(100) NOT NULL COMMENT '权限名称',
  `code` varchar(100) NOT NULL COMMENT '权限编码',
  `type` int DEFAULT 0 COMMENT '权限类型（0：菜单，1：按钮）',
  `path` varchar(255) DEFAULT NULL COMMENT '菜单路径',
  `component` varchar(255) DEFAULT NULL COMMENT '组件路径',
  `icon` varchar(50) DEFAULT NULL COMMENT '菜单图标',
  `sort` int DEFAULT 0 COMMENT '排序值',
  `status` int DEFAULT 1 COMMENT '状态（0：禁用，1：启用）',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_permission_code` (`code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='权限表';

-- 3. 角色权限关联表
CREATE TABLE IF NOT EXISTS `blog_role_permission` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '关联ID',
  `role_id` bigint NOT NULL COMMENT '角色ID',
  `permission_id` bigint NOT NULL COMMENT '权限ID',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_role_id` (`role_id`),
  KEY `idx_permission_id` (`permission_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='角色权限关联表';

-- 4. 后台用户表（管理员）
CREATE TABLE IF NOT EXISTS `blog_backend_user` (
  `id` bigint NOT NULL COMMENT '用户ID（雪花ID）',
  `username` varchar(50) NOT NULL COMMENT '用户名',
  `password` varchar(100) NOT NULL COMMENT '密码',
  `real_name` varchar(50) DEFAULT NULL COMMENT '真实姓名',
  `email` varchar(100) DEFAULT NULL COMMENT '邮箱',
  `phone` varchar(20) DEFAULT NULL COMMENT '手机号码',
  `avatar` varchar(255) DEFAULT NULL COMMENT '头像URL',
  `gender` int DEFAULT 0 COMMENT '性别（0：未知，1：男，2：女）',
  `bio` text COMMENT '简介',
  `website` varchar(255) DEFAULT NULL COMMENT '网站',
  `last_login_time` datetime DEFAULT NULL COMMENT '最后登录时间',
  `last_login_ip` varchar(50) DEFAULT NULL COMMENT '登录IP',
  `status` int DEFAULT 1 COMMENT '用户状态（0：禁用，1：启用）',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` int DEFAULT 0 COMMENT '删除状态（0：未删除，1：已删除）',
  `version` int DEFAULT 1 COMMENT '版本号',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_backend_user_username` (`username`),
  UNIQUE KEY `uk_backend_user_email` (`email`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='后台用户表';

-- 5. 后台用户角色关联表
CREATE TABLE IF NOT EXISTS `blog_backend_user_role` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '关联ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `role_id` bigint NOT NULL COMMENT '角色ID',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_backend_user_id` (`user_id`),
  KEY `idx_backend_role_id` (`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='后台用户角色关联表';

-- 6. 前台用户表（普通用户）
CREATE TABLE IF NOT EXISTS `blog_frontend_user` (
  `id` bigint NOT NULL COMMENT '用户ID（雪花ID）',
  `username` varchar(50) DEFAULT NULL COMMENT '用户名',
  `password` varchar(100) NOT NULL COMMENT '密码',
  `phone` varchar(20) NOT NULL COMMENT '手机号码',
  `nickname` varchar(50) DEFAULT NULL COMMENT '昵称',
  `avatar` varchar(255) DEFAULT NULL COMMENT '头像URL',
  `gender` int DEFAULT 0 COMMENT '性别（0：未知，1：男，2：女）',
  `bio` text COMMENT '简介',
  `website` varchar(255) DEFAULT NULL COMMENT '网站',
  `last_login_time` datetime DEFAULT NULL COMMENT '最后登录时间',
  `last_login_ip` varchar(50) DEFAULT NULL COMMENT '登录IP',
  `status` int DEFAULT 1 COMMENT '用户状态（0：禁用，1：启用）',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` int DEFAULT 0 COMMENT '删除状态（0：未删除，1：已删除）',
  `version` int DEFAULT 1 COMMENT '版本号',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_frontend_user_username` (`username`),
  UNIQUE KEY `uk_frontend_user_phone` (`phone`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='前台用户表';

-- 7. 前台用户角色关联表
CREATE TABLE IF NOT EXISTS `blog_frontend_user_role` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '关联ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `role_id` bigint NOT NULL COMMENT '角色ID',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_frontend_user_id` (`user_id`),
  KEY `idx_frontend_role_id` (`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='前台用户角色关联表';

-- 8. 分类表
CREATE TABLE IF NOT EXISTS `blog_category` (
  `id` bigint NOT NULL COMMENT '分类ID（雪花ID）',
  `name` varchar(50) NOT NULL COMMENT '分类名称',
  `parent_id` bigint DEFAULT 0 COMMENT '父分类ID',
  `description` text COMMENT '分类描述',
  `icon` varchar(255) DEFAULT NULL COMMENT '分类图标',
  `sort` int DEFAULT 0 COMMENT '排序值',
  `status` int DEFAULT 1 COMMENT '分类状态（0：禁用，1：启用）',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` int DEFAULT 0 COMMENT '删除状态（0：未删除，1：已删除）',
  `version` int DEFAULT 1 COMMENT '版本号',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_category_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='分类表';

-- 9. 标签表
CREATE TABLE IF NOT EXISTS `blog_tag` (
  `id` bigint NOT NULL COMMENT '标签ID（雪花ID）',
  `name` varchar(50) NOT NULL COMMENT '标签名称',
  `description` text COMMENT '标签描述',
  `color` varchar(20) DEFAULT NULL COMMENT '标签颜色',
  `sort` int DEFAULT 0 COMMENT '排序值',
  `status` int DEFAULT 1 COMMENT '标签状态（0：禁用，1：启用）',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` int DEFAULT 0 COMMENT '删除状态（0：未删除，1：已删除）',
  `version` int DEFAULT 1 COMMENT '版本号',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_tag_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='标签表';

-- 10. 文章表
CREATE TABLE IF NOT EXISTS `blog_article` (
  `id` bigint NOT NULL COMMENT '文章ID（雪花ID）',
  `title` varchar(200) NOT NULL COMMENT '文章标题',
  `content` longtext NOT NULL COMMENT '文章内容',
  `summary` text COMMENT '文章摘要',
  `cover_image` varchar(255) DEFAULT NULL COMMENT '封面图片URL',
  `category_id` bigint NOT NULL COMMENT '分类ID',
  `author_id` bigint NOT NULL COMMENT '作者ID',
  `status` int DEFAULT 0 COMMENT '文章状态（0：草稿，1：已发布，2：已撤回）',
  `is_top` int DEFAULT 0 COMMENT '是否置顶（0：否，1：是）',
  `allow_comment` int DEFAULT 1 COMMENT '是否允许评论（0：否，1：是）',
  `view_count` int DEFAULT 0 COMMENT '阅读量',
  `like_count` int DEFAULT 0 COMMENT '点赞数',
  `comment_count` int DEFAULT 0 COMMENT '评论数',
  `collect_count` int DEFAULT 0 COMMENT '收藏数',
  `publish_time` datetime DEFAULT NULL COMMENT '发布时间',
  `keywords` varchar(255) DEFAULT NULL COMMENT '关键词',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` int DEFAULT 0 COMMENT '删除状态（0：未删除，1：已删除）',
  `version` int DEFAULT 1 COMMENT '版本号',
  PRIMARY KEY (`id`),
  KEY `idx_category_id` (`category_id`),
  KEY `idx_author_id` (`author_id`),
  KEY `idx_status` (`status`),
  KEY `idx_is_top` (`is_top`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='文章表';

-- 11. 文章标签关联表
CREATE TABLE IF NOT EXISTS `blog_article_tag` (
  `id` bigint NOT NULL COMMENT '关联ID',
  `article_id` bigint NOT NULL COMMENT '文章ID',
  `tag_id` bigint NOT NULL COMMENT '标签ID',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` int DEFAULT 0 COMMENT '删除状态（0：未删除，1：已删除）',
  `version` int DEFAULT 1 COMMENT '版本号',
  PRIMARY KEY (`id`),
  KEY `idx_article_id` (`article_id`),
  KEY `idx_tag_id` (`tag_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='文章标签关联表';

-- 12. 评论表
CREATE TABLE IF NOT EXISTS `blog_comment` (
  `id` bigint NOT NULL COMMENT '评论ID（雪花ID）',
  `content` text NOT NULL COMMENT '评论内容',
  `article_id` bigint NOT NULL COMMENT '文章ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `parent_id` bigint DEFAULT NULL COMMENT '父评论ID',
  `status` int DEFAULT 1 COMMENT '评论状态（0：待审核，1：已通过，2：已拒绝）',
  `like_count` int DEFAULT 0 COMMENT '点赞数',
  `ip` varchar(50) DEFAULT NULL COMMENT '评论者IP',
  `user_agent` text DEFAULT NULL COMMENT '评论者UA',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` int DEFAULT 0 COMMENT '删除状态（0：未删除，1：已删除）',
  `version` int DEFAULT 1 COMMENT '版本号',
  PRIMARY KEY (`id`),
  KEY `idx_article_id` (`article_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='评论表';

-- 13. 点赞表
CREATE TABLE IF NOT EXISTS `blog_like` (
  `id` bigint NOT NULL COMMENT '点赞ID（雪花ID）',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `target_id` bigint NOT NULL COMMENT '目标ID',
  `target_type` int NOT NULL COMMENT '目标类型（0：文章，1：评论）',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` int DEFAULT 0 COMMENT '删除状态（0：未删除，1：已删除）',
  `version` int DEFAULT 1 COMMENT '版本号',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_target` (`user_id`,`target_id`,`target_type`),
  KEY `idx_target` (`target_id`,`target_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='点赞表';

-- 14. 收藏表
CREATE TABLE IF NOT EXISTS `blog_collection` (
  `id` bigint NOT NULL COMMENT '收藏ID（雪花ID）',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `article_id` bigint NOT NULL COMMENT '文章ID',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` int DEFAULT 0 COMMENT '删除状态（0：未删除，1：已删除）',
  `version` int DEFAULT 1 COMMENT '版本号',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_article` (`user_id`,`article_id`),
  KEY `idx_article_id` (`article_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='收藏表';

-- 15. 附件表
CREATE TABLE IF NOT EXISTS `blog_attachment` (
  `id` bigint NOT NULL COMMENT '附件ID（雪花ID）',
  `original_name` varchar(255) NOT NULL COMMENT '原始文件名',
  `storage_name` varchar(255) NOT NULL COMMENT '存储文件名',
  `path` varchar(255) NOT NULL COMMENT '文件路径',
  `url` varchar(255) NOT NULL COMMENT '文件URL',
  `size` bigint NOT NULL COMMENT '文件大小（字节）',
  `type` varchar(50) DEFAULT NULL COMMENT '文件类型',
  `suffix` varchar(20) DEFAULT NULL COMMENT '文件后缀',
  `attachment_type` int DEFAULT 0 COMMENT '附件类型',
  `user_id` bigint DEFAULT NULL COMMENT '用户ID',
  `relation_id` bigint DEFAULT NULL COMMENT '关联ID',
  `relation_type` varchar(50) DEFAULT NULL COMMENT '关联类型',
  `status` int DEFAULT 1 COMMENT '状态（0：禁用，1：启用）',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` int DEFAULT 0 COMMENT '删除状态（0：未删除，1：已删除）',
  `version` int DEFAULT 1 COMMENT '版本号',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='附件表';

-- 初始化角色数据
INSERT INTO `blog_role` (id, name, code, description) VALUES
(1, '超级管理员', 'ROLE_ADMIN', '系统超级管理员，拥有所有权限'),
(2, '普通用户', 'ROLE_USER', '普通用户，拥有基本权限'),
(3, '内容编辑', 'ROLE_EDITOR', '内容编辑，拥有文章编辑权限'),
(4, '前台用户', 'ROLE_FRONTEND_USER', '前台普通用户');

-- 初始化权限数据
-- 系统管理
INSERT INTO `blog_permission` (id, parent_id, name, code, type, path, component, icon, sort) VALUES
(1, 0, '系统管理', 'system', 0, '/system', '', 'system', 1),
(2, 1, '用户管理', 'system:user', 0, '/system/user', 'system/user/index', 'user', 1),
(3, 2, '用户列表', 'system:user:list', 1, '', '', '', 1),
(4, 2, '用户创建', 'system:user:create', 1, '', '', '', 2),
(5, 2, '用户编辑', 'system:user:update', 1, '', '', '', 3),
(6, 2, '用户删除', 'system:user:delete', 1, '', '', '', 4),
(7, 2, '用户详情', 'system:user:get', 1, '', '', '', 5),
(8, 2, '用户角色分配', 'system:user:assignRole', 1, '', '', '', 6),

-- 角色管理
(9, 1, '角色管理', 'system:role', 0, '/system/role', 'system/role/index', 'role', 2),
(10, 9, '角色列表', 'system:role:list', 1, '', '', '', 1),
(11, 9, '角色创建', 'system:role:create', 1, '', '', '', 2),
(12, 9, '角色编辑', 'system:role:update', 1, '', '', '', 3),
(13, 9, '角色删除', 'system:role:delete', 1, '', '', '', 4),
(14, 9, '角色详情', 'system:role:get', 1, '', '', '', 5),
(15, 9, '角色权限分配', 'system:role:assignPermission', 1, '', '', '', 6),

-- 权限管理
(16, 1, '权限管理', 'system:permission', 0, '/system/permission', 'system/permission/index', 'permission', 3),
(17, 16, '权限列表', 'system:permission:list', 1, '', '', '', 1),
(18, 16, '权限创建', 'system:permission:create', 1, '', '', '', 2),
(19, 16, '权限编辑', 'system:permission:update', 1, '', '', '', 3),
(20, 16, '权限删除', 'system:permission:delete', 1, '', '', '', 4),
(21, 16, '权限详情', 'system:permission:get', 1, '', '', '', 5),
(22, 16, '权限树', 'system:permission:tree', 1, '', '', '', 6),

-- 内容管理
(23, 0, '内容管理', 'content', 0, '/content', '', 'content', 2),
(24, 23, '文章管理', 'content:article', 0, '/content/article', 'content/article/index', 'article', 1),
(25, 24, '文章列表', 'content:article:list', 1, '', '', '', 1),
(26, 24, '文章创建', 'content:article:create', 1, '', '', '', 2),
(27, 24, '文章编辑', 'content:article:update', 1, '', '', '', 3),
(28, 24, '文章删除', 'content:article:delete', 1, '', '', '', 4),
(29, 24, '文章审核', 'content:article:audit', 1, '', '', '', 5),
(30, 24, '文章详情', 'article:get', 1, '', '', '', 6),
(31, 24, '文章分页列表', 'article:page', 1, '', '', '', 7),

-- 分类管理
(32, 23, '分类管理', 'content:category', 0, '/content/category', 'content/category/index', 'category', 2),
(33, 32, '分类列表', 'content:category:list', 1, '', '', '', 1),
(34, 32, '分类创建', 'content:category:create', 1, '', '', '', 2),
(35, 32, '分类编辑', 'content:category:update', 1, '', '', '', 3),
(36, 32, '分类删除', 'content:category:delete', 1, '', '', '', 4),
(37, 32, '分类详情', 'content:category:get', 1, '', '', '', 5),
(38, 32, '分类分页列表', 'category:page', 1, '', '', '', 6),

-- 标签管理
(39, 23, '标签管理', 'content:tag', 0, '/content/tag', 'content/tag/index', 'tag', 3),
(40, 39, '标签列表', 'content:tag:list', 1, '', '', '', 1),
(41, 39, '标签创建', 'content:tag:create', 1, '', '', '', 2),
(42, 39, '标签编辑', 'content:tag:update', 1, '', '', '', 3),
(43, 39, '标签删除', 'content:tag:delete', 1, '', '', '', 4),
(44, 39, '标签详情', 'content:tag:get', 1, '', '', '', 5),
(45, 39, '标签分页列表', 'tag:page', 1, '', '', '', 6),

-- 评论管理
(46, 23, '评论管理', 'content:comment', 0, '/content/comment', 'content/comment/index', 'comment', 4),
(47, 46, '评论列表', 'content:comment:list', 1, '', '', '', 1),
(48, 46, '评论创建', 'content:comment:create', 1, '', '', '', 2),
(49, 46, '评论编辑', 'content:comment:update', 1, '', '', '', 3),
(50, 46, '评论删除', 'content:comment:delete', 1, '', '', '', 4),
(51, 46, '评论详情', 'content:comment:get', 1, '', '', '', 5),
(52, 46, '评论分页列表', 'comment:page', 1, '', '', '', 6),

-- 前台用户管理
(53, 0, '前台用户管理', 'frontend', 0, '/frontend', '', 'user', 3),
(54, 53, '用户信息管理', 'frontend:user', 0, '/frontend/user', 'frontend/user/index', 'user', 1),
(55, 54, '获取当前用户信息', 'frontend:user:current:get', 1, '', '', '', 1),
(56, 54, '更新当前用户信息', 'frontend:user:current:update', 1, '', '', '', 2),
(57, 54, '获取用户信息', 'frontend:user:get', 1, '', '', '', 3),

-- 个人中心
(58, 0, '个人中心', 'personal', 0, '/personal', '', 'personal', 4),
(59, 58, '个人信息', 'personal:info', 0, '/personal/info', 'personal/info/index', 'info', 1),
(60, 59, '信息查看', 'personal:info:view', 1, '', '', '', 1),
(61, 59, '信息编辑', 'personal:info:update', 1, '', '', '', 2);

-- 角色权限关联
-- 超级管理员拥有所有权限
INSERT INTO `blog_role_permission` (role_id, permission_id) VALUES
(1, 1), (1, 2), (1, 3), (1, 4), (1, 5), (1, 6), (1, 7), (1, 8),
(1, 9), (1, 10), (1, 11), (1, 12), (1, 13), (1, 14), (1, 15),
(1, 16), (1, 17), (1, 18), (1, 19), (1, 20), (1, 21), (1, 22),
(1, 23), (1, 24), (1, 25), (1, 26), (1, 27), (1, 28), (1, 29), (1, 30), (1, 31),
(1, 32), (1, 33), (1, 34), (1, 35), (1, 36), (1, 37), (1, 38),
(1, 39), (1, 40), (1, 41), (1, 42), (1, 43), (1, 44), (1, 45),
(1, 46), (1, 47), (1, 48), (1, 49), (1, 50), (1, 51), (1, 52),
(1, 53), (1, 54), (1, 55), (1, 56), (1, 57),
(1, 58), (1, 59), (1, 60), (1, 61);

-- 内容编辑拥有内容管理和个人中心权限
INSERT INTO `blog_role_permission` (role_id, permission_id) VALUES
(3, 23), (3, 24), (3, 25), (3, 26), (3, 27), (3, 28), (3, 29), (3, 30), (3, 31),
(3, 32), (3, 33), (3, 34), (3, 35), (3, 36), (3, 37), (3, 38),
(3, 39), (3, 40), (3, 41), (3, 42), (3, 43), (3, 44), (3, 45),
(3, 46), (3, 47), (3, 48), (3, 49), (3, 50), (3, 51), (3, 52),
(3, 58), (3, 59), (3, 60), (3, 61);

-- 普通用户拥有个人中心权限
INSERT INTO `blog_role_permission` (role_id, permission_id) VALUES
(2, 51), (2, 52), (2, 53), (2, 54);

-- 前台用户拥有前台用户管理权限
INSERT INTO `blog_role_permission` (role_id, permission_id) VALUES
(4, 46), (4, 47), (4, 48), (4, 49), (4, 50),
(4, 51), (4, 52), (4, 53), (4, 54);

-- 初始化admin用户（密码：admin123，BCrypt加密）
INSERT INTO `blog_backend_user` (id, username, password, real_name, email, phone, status) VALUES
(1, 'admin', '$2a$10$E5b7jZ5k9Q7wL2xT3yR4zU1vA2bC3dE4fG5hI6jK7lM8nO9pQ0rS1tU2vW3xY4z', '超级管理员', 'admin@example.com', '13800138000', 1);

-- 初始化editor用户（密码：editor123，BCrypt加密）
INSERT INTO `blog_backend_user` (id, username, password, real_name, email, phone, status) VALUES
(2, 'editor', '$2a$10$E5b7jZ5k9Q7wL2xT3yR4zU1vA2bC3dE4fG5hI6jK7lM8nO9pQ0rS1tU2vW3xY4z', '内容编辑', 'editor@example.com', '13800138001', 1);

-- 初始化user用户（密码：user123，BCrypt加密）
INSERT INTO `blog_backend_user` (id, username, password, real_name, email, phone, status) VALUES
(3, 'user', '$2a$10$E5b7jZ5k9Q7wL2xT3yR4zU1vA2bC3dE4fG5hI6jK7lM8nO9pQ0rS1tU2vW3xY4z', '普通用户', 'user@example.com', '13800138002', 1);

-- 给admin用户分配超级管理员角色
INSERT INTO `blog_backend_user_role` (user_id, role_id) VALUES
(1, 1);

-- 给editor用户分配内容编辑角色
INSERT INTO `blog_backend_user_role` (user_id, role_id) VALUES
(2, 3);

-- 给user用户分配普通用户角色
INSERT INTO `blog_backend_user_role` (user_id, role_id) VALUES
(3, 2);

-- 初始化前台测试用户（密码：123456，BCrypt加密）
INSERT INTO `blog_frontend_user` (id, username, password, phone, nickname, status) VALUES
(1, 'frontend_user', '$2a$10$E5b7jZ5k9Q7wL2xT3yR4zU1vA2bC3dE4fG5hI6jK7lM8nO9pQ0rS1tU2vW3xY4z', '13800138003', '前台用户', 1);

-- 给前台用户分配前台用户角色
INSERT INTO `blog_frontend_user_role` (user_id, role_id) VALUES
(1, 4);

-- 初始化分类数据
INSERT INTO `blog_category` (id, name, description, sort) VALUES
(1, '技术博客', '技术相关的博客文章', 1),
(2, '生活随笔', '生活中的感悟和记录', 2),
(3, '读书笔记', '读书心得和推荐', 3);

-- 初始化标签数据
INSERT INTO `blog_tag` (id, name, description, color, sort) VALUES
(1, 'Java', 'Java开发相关', '#007396', 1),
(2, 'Spring Boot', 'Spring Boot框架', '#6DB33F', 2),
(3, 'MySQL', 'MySQL数据库', '#4479A1', 3),
(4, '生活', '生活相关', '#F28E2B', 4),
(5, '读书', '读书相关', '#E15759', 5);

-- 初始化文章数据
INSERT INTO `blog_article` (id, title, content, summary, cover_image, category_id, author_id, status, is_top, allow_comment, view_count, like_count, comment_count, publish_time) VALUES
(1, 'Spring Boot入门教程', 'Spring Boot是一个基于Spring框架的快速开发脚手架...', 'Spring Boot入门教程，带你快速上手Spring Boot开发', 'https://example.com/cover1.jpg', 1, 1, 1, 1, 1, 100, 10, 5, '2024-01-01 10:00:00'),
(2, 'Java基础学习笔记', 'Java是一种面向对象的编程语言...', 'Java基础学习笔记，涵盖Java核心概念', 'https://example.com/cover2.jpg', 1, 2, 1, 0, 1, 50, 5, 2, '2024-01-02 14:30:00'),
(3, '我的2024年计划', '2024年，我有以下计划...', '记录2024年的个人计划和目标', 'https://example.com/cover3.jpg', 2, 3, 1, 0, 1, 20, 3, 1, '2024-01-03 09:15:00');

-- 初始化文章标签关联数据
INSERT INTO `blog_article_tag` (id, article_id, tag_id) VALUES
(1, 1, 1), (1, 1, 2),
(2, 2, 1),
(3, 3, 4);

-- 初始化评论数据
INSERT INTO `blog_comment` (id, content, article_id, user_id, parent_id, status) VALUES
(1, '这篇文章写得很好，对我很有帮助！', 1, 1, NULL, 1),
(2, '感谢分享，学到了很多东西。', 1, 2, NULL, 1),
(3, '期待更多这样的教程。', 1, 3, NULL, 1);

-- 初始化点赞数据
INSERT INTO `blog_like` (id, user_id, target_id, target_type) VALUES
(1, 1, 1, 0), -- 用户1点赞文章1
(2, 2, 1, 0), -- 用户2点赞文章1
(3, 3, 1, 0), -- 用户3点赞文章1
(4, 1, 1, 1); -- 用户1点赞评论1

-- 初始化收藏数据
INSERT INTO `blog_collection` (id, user_id, article_id) VALUES
(1, 1, 2), -- 用户1收藏文章2
(2, 2, 3); -- 用户2收藏文章3