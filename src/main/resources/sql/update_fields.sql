-- 为缺少字段的表添加所需字段

-- 1. 角色表
ALTER TABLE `blog_role`
ADD COLUMN `create_by` bigint DEFAULT NULL COMMENT '创建人',
ADD COLUMN `update_by` bigint DEFAULT NULL COMMENT '更新人',
ADD COLUMN `deleted` int DEFAULT 0 COMMENT '删除状态（0：未删除，1：已删除）',
ADD COLUMN `version` int DEFAULT 1 COMMENT '版本号';

-- 2. 权限表
ALTER TABLE `blog_permission`
ADD COLUMN `create_by` bigint DEFAULT NULL COMMENT '创建人',
ADD COLUMN `update_by` bigint DEFAULT NULL COMMENT '更新人',
ADD COLUMN `deleted` int DEFAULT 0 COMMENT '删除状态（0：未删除，1：已删除）',
ADD COLUMN `version` int DEFAULT 1 COMMENT '版本号';

-- 3. 角色权限关联表
ALTER TABLE `blog_role_permission`
ADD COLUMN `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
ADD COLUMN `create_by` bigint DEFAULT NULL COMMENT '创建人',
ADD COLUMN `update_by` bigint DEFAULT NULL COMMENT '更新人',
ADD COLUMN `deleted` int DEFAULT 0 COMMENT '删除状态（0：未删除，1：已删除）',
ADD COLUMN `version` int DEFAULT 1 COMMENT '版本号';

-- 4. 后台用户角色关联表
ALTER TABLE `blog_backend_user_role`
ADD COLUMN `create_by` bigint DEFAULT NULL COMMENT '创建人',
ADD COLUMN `update_by` bigint DEFAULT NULL COMMENT '更新人',
ADD COLUMN `deleted` int DEFAULT 0 COMMENT '删除状态（0：未删除，1：已删除）',
ADD COLUMN `version` int DEFAULT 1 COMMENT '版本号';

-- 5. 前台用户角色关联表
ALTER TABLE `blog_frontend_user_role`
ADD COLUMN `create_by` bigint DEFAULT NULL COMMENT '创建人',
ADD COLUMN `update_by` bigint DEFAULT NULL COMMENT '更新人',
ADD COLUMN `deleted` int DEFAULT 0 COMMENT '删除状态（0：未删除，1：已删除）',
ADD COLUMN `version` int DEFAULT 1 COMMENT '版本号';