/*
 Navicat Premium Data Transfer

 Source Server         : mysql本地
 Source Server Type    : MySQL
 Source Server Version : 50726
 Source Host           : localhost:3306
 Source Schema         : zz_data

 Target Server Type    : MySQL
 Target Server Version : 50726
 File Encoding         : 65001

 Date: 25/05/2021 08:28:01
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for sys_captcha
-- ----------------------------
DROP TABLE IF EXISTS `sys_captcha`;
CREATE TABLE `sys_captcha`  (
  `uuid` char(36) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'uuid',
  `code` varchar(6) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '验证码',
  `expire_time` datetime(0) DEFAULT NULL COMMENT '过期时间',
  PRIMARY KEY (`uuid`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '系统验证码' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_captcha
-- ----------------------------
INSERT INTO `sys_captcha` VALUES ('37330ae7-d33e-4058-8062-85356b4b8d22', '86en4', '2021-05-24 17:37:07');
INSERT INTO `sys_captcha` VALUES ('819bb8cd-795d-4ae3-837a-214e642f1161', 'a7fbd', '2021-05-24 17:39:21');
INSERT INTO `sys_captcha` VALUES ('9817118b-cef0-45e1-8099-dbe2ad861148', 'yc8cx', '2021-05-24 17:40:41');

-- ----------------------------
-- Table structure for sys_config
-- ----------------------------
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `param_key` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT 'key',
  `param_value` varchar(2000) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT 'value',
  `status` tinyint(4) DEFAULT 1 COMMENT '状态   0：隐藏   1：显示',
  `remark` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `param_key`(`param_key`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '系统配置信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config` VALUES (1, 'CLOUD_STORAGE_CONFIG_KEY', '{\"aliyunAccessKeyId\":\"\",\"aliyunAccessKeySecret\":\"\",\"aliyunBucketName\":\"\",\"aliyunDomain\":\"\",\"aliyunEndPoint\":\"\",\"aliyunPrefix\":\"\",\"qcloudBucketName\":\"\",\"qcloudDomain\":\"\",\"qcloudPrefix\":\"\",\"qcloudSecretId\":\"\",\"qcloudSecretKey\":\"\",\"qiniuAccessKey\":\"NrgMfABZxWLo5B-YYSjoE8-AZ1EISdi1Z3ubLOeZ\",\"qiniuBucketName\":\"ios-app\",\"qiniuDomain\":\"http://7xqbwh.dl1.z0.glb.clouddn.com\",\"qiniuPrefix\":\"upload\",\"qiniuSecretKey\":\"uIwJHevMRWU0VLxFvgy0tAcOdGqasdtVlJkdy6vV\",\"type\":1}', 0, '云存储配置信息');

-- ----------------------------
-- Table structure for sys_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_log`;
CREATE TABLE `sys_log`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户名',
  `operation` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户操作',
  `method` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '请求方法',
  `params` varchar(5000) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '请求参数',
  `time` bigint(20) NOT NULL COMMENT '执行时长(毫秒)',
  `ip` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT 'IP地址',
  `create_date` datetime(0) DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '系统日志' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `menu_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `parent_id` bigint(20) DEFAULT NULL COMMENT '父菜单ID，一级菜单为0',
  `name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '菜单名称',
  `url` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '菜单URL',
  `perms` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '授权(多个用逗号分隔，如：user:list,user:create)',
  `type` int(11) DEFAULT NULL COMMENT '类型   0：目录   1：菜单   2：按钮',
  `icon` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '菜单图标',
  `order_num` int(11) DEFAULT NULL COMMENT '排序',
  PRIMARY KEY (`menu_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 31 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '菜单管理' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (1, 0, '系统管理', NULL, NULL, 0, 'system', 0);
INSERT INTO `sys_menu` VALUES (2, 1, '管理员列表', 'sys/user', NULL, 1, 'admin', 1);
INSERT INTO `sys_menu` VALUES (3, 1, '角色管理', 'sys/role', NULL, 1, 'role', 2);
INSERT INTO `sys_menu` VALUES (4, 1, '菜单管理', 'sys/menu', NULL, 1, 'menu', 3);
INSERT INTO `sys_menu` VALUES (15, 2, '查看', NULL, 'sys:user:list,sys:user:info', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (16, 2, '新增', NULL, 'sys:user:save,sys:role:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (17, 2, '修改', NULL, 'sys:user:update,sys:role:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (18, 2, '删除', NULL, 'sys:user:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (19, 3, '查看', NULL, 'sys:role:list,sys:role:info', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (20, 3, '新增', NULL, 'sys:role:save,sys:menu:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (21, 3, '修改', NULL, 'sys:role:update,sys:menu:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (22, 3, '删除', NULL, 'sys:role:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (23, 4, '查看', NULL, 'sys:menu:list,sys:menu:info', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (24, 4, '新增', NULL, 'sys:menu:save,sys:menu:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (25, 4, '修改', NULL, 'sys:menu:update,sys:menu:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (26, 4, '删除', NULL, 'sys:menu:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (27, 1, '参数管理', 'sys/config', 'sys:config:list,sys:config:info,sys:config:save,sys:config:update,sys:config:delete', 1, 'config', 6);
INSERT INTO `sys_menu` VALUES (29, 1, '系统日志', 'sys/log', 'sys:log:list', 1, 'log', 7);
INSERT INTO `sys_menu` VALUES (30, 1, '文件上传', 'oss/oss', 'sys:oss:all', 1, 'oss', 6);

-- ----------------------------
-- Table structure for sys_oss
-- ----------------------------
DROP TABLE IF EXISTS `sys_oss`;
CREATE TABLE `sys_oss`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `url` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT 'URL地址',
  `create_date` datetime(0) DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '文件上传' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `role_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `role_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '角色名称',
  `remark` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '备注',
  `create_user_id` bigint(20) DEFAULT NULL COMMENT '创建者ID',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`role_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 20 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '角色' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (9, '超级管理员', '可以管理所有权限', 1, '2021-05-25 10:05:04');
INSERT INTO `sys_role` VALUES (19, '管理员A', '', 1, '2021-05-25 17:37:34');

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `role_id` bigint(20) DEFAULT NULL COMMENT '角色ID',
  `menu_id` bigint(20) DEFAULT NULL COMMENT '菜单ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 323 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '角色与菜单对应关系' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu` VALUES (245, 9, 1);
INSERT INTO `sys_role_menu` VALUES (246, 9, 2);
INSERT INTO `sys_role_menu` VALUES (247, 9, 15);
INSERT INTO `sys_role_menu` VALUES (248, 9, 16);
INSERT INTO `sys_role_menu` VALUES (249, 9, 17);
INSERT INTO `sys_role_menu` VALUES (250, 9, 18);
INSERT INTO `sys_role_menu` VALUES (251, 9, 3);
INSERT INTO `sys_role_menu` VALUES (252, 9, 19);
INSERT INTO `sys_role_menu` VALUES (253, 9, 20);
INSERT INTO `sys_role_menu` VALUES (254, 9, 21);
INSERT INTO `sys_role_menu` VALUES (255, 9, 22);
INSERT INTO `sys_role_menu` VALUES (256, 9, 4);
INSERT INTO `sys_role_menu` VALUES (257, 9, 23);
INSERT INTO `sys_role_menu` VALUES (258, 9, 24);
INSERT INTO `sys_role_menu` VALUES (259, 9, 25);
INSERT INTO `sys_role_menu` VALUES (260, 9, 26);
INSERT INTO `sys_role_menu` VALUES (261, 9, 27);
INSERT INTO `sys_role_menu` VALUES (262, 9, 29);
INSERT INTO `sys_role_menu` VALUES (263, 9, 30);
INSERT INTO `sys_role_menu` VALUES (264, 9, 34);
INSERT INTO `sys_role_menu` VALUES (265, 9, 31);
INSERT INTO `sys_role_menu` VALUES (266, 9, 32);
INSERT INTO `sys_role_menu` VALUES (267, 9, 35);
INSERT INTO `sys_role_menu` VALUES (268, 9, 36);
INSERT INTO `sys_role_menu` VALUES (269, 9, 37);
INSERT INTO `sys_role_menu` VALUES (270, 9, 38);
INSERT INTO `sys_role_menu` VALUES (271, 9, 40);
INSERT INTO `sys_role_menu` VALUES (272, 9, 41);
INSERT INTO `sys_role_menu` VALUES (273, 9, 42);
INSERT INTO `sys_role_menu` VALUES (274, 9, 43);
INSERT INTO `sys_role_menu` VALUES (275, 9, -666666);
INSERT INTO `sys_role_menu` VALUES (311, 19, 3);
INSERT INTO `sys_role_menu` VALUES (312, 19, 19);
INSERT INTO `sys_role_menu` VALUES (313, 19, 20);
INSERT INTO `sys_role_menu` VALUES (314, 19, 21);
INSERT INTO `sys_role_menu` VALUES (315, 19, 22);
INSERT INTO `sys_role_menu` VALUES (316, 19, 4);
INSERT INTO `sys_role_menu` VALUES (317, 19, 23);
INSERT INTO `sys_role_menu` VALUES (318, 19, 24);
INSERT INTO `sys_role_menu` VALUES (319, 19, 25);
INSERT INTO `sys_role_menu` VALUES (320, 19, 26);
INSERT INTO `sys_role_menu` VALUES (321, 19, -666666);
INSERT INTO `sys_role_menu` VALUES (322, 19, 1);

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `user_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户名',
  `password` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '密码',
  `salt` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '盐',
  `email` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '邮箱',
  `mobile` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '手机号',
  `status` tinyint(4) DEFAULT NULL COMMENT '状态  0：禁用   1：正常',
  `create_user_id` bigint(20) DEFAULT NULL COMMENT '创建者ID',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`user_id`) USING BTREE,
  UNIQUE INDEX `username`(`username`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '系统用户' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 'admin', '9ec9750e709431dad22365cabc5c625482e574c74adaebba7dd02f1129e4ce1d', 'YzcmCZNvbXocrsz9dm8e', '154751575@qq.com', '13612345678', 1, 1, '2021-05-25 11:11:11');
INSERT INTO `sys_user` VALUES (2, 'glyA', '9235c6fc89906f1fce4f2aa6563c9fbb32e6e1a9c0ca3b40801954d2509a90d2', 'ON7E48bBU1vnRBD7FYnB', '919977374@qq.com', '15842675883', 1, 1, '2021-05-24 17:38:45');

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) DEFAULT NULL COMMENT '用户ID',
  `role_id` bigint(20) DEFAULT NULL COMMENT '角色ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 137 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户与角色对应关系' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (47, 86, 9);
INSERT INTO `sys_user_role` VALUES (48, 87, 9);
INSERT INTO `sys_user_role` VALUES (49, 88, 14);
INSERT INTO `sys_user_role` VALUES (50, 89, 14);
INSERT INTO `sys_user_role` VALUES (51, 90, 14);
INSERT INTO `sys_user_role` VALUES (52, 91, 14);
INSERT INTO `sys_user_role` VALUES (53, 92, 14);
INSERT INTO `sys_user_role` VALUES (54, 93, 14);
INSERT INTO `sys_user_role` VALUES (55, 94, 14);
INSERT INTO `sys_user_role` VALUES (56, 95, 14);
INSERT INTO `sys_user_role` VALUES (57, 96, 14);
INSERT INTO `sys_user_role` VALUES (58, 97, 14);
INSERT INTO `sys_user_role` VALUES (59, 98, 14);
INSERT INTO `sys_user_role` VALUES (60, 99, 14);
INSERT INTO `sys_user_role` VALUES (61, 100, 14);
INSERT INTO `sys_user_role` VALUES (62, 101, 14);
INSERT INTO `sys_user_role` VALUES (63, 102, 14);
INSERT INTO `sys_user_role` VALUES (64, 103, 14);
INSERT INTO `sys_user_role` VALUES (65, 105, 14);
INSERT INTO `sys_user_role` VALUES (66, 104, 14);
INSERT INTO `sys_user_role` VALUES (67, 106, 14);
INSERT INTO `sys_user_role` VALUES (68, 107, 14);
INSERT INTO `sys_user_role` VALUES (69, 108, 14);
INSERT INTO `sys_user_role` VALUES (70, 109, 14);
INSERT INTO `sys_user_role` VALUES (71, 110, 14);
INSERT INTO `sys_user_role` VALUES (72, 111, 14);
INSERT INTO `sys_user_role` VALUES (73, 112, 14);
INSERT INTO `sys_user_role` VALUES (74, 113, 14);
INSERT INTO `sys_user_role` VALUES (75, 114, 14);
INSERT INTO `sys_user_role` VALUES (76, 115, 14);
INSERT INTO `sys_user_role` VALUES (77, 116, 14);
INSERT INTO `sys_user_role` VALUES (78, 117, 14);
INSERT INTO `sys_user_role` VALUES (79, 118, 14);
INSERT INTO `sys_user_role` VALUES (80, 119, 14);
INSERT INTO `sys_user_role` VALUES (81, 120, 14);
INSERT INTO `sys_user_role` VALUES (82, 121, 14);
INSERT INTO `sys_user_role` VALUES (83, 122, 14);
INSERT INTO `sys_user_role` VALUES (84, 123, 14);
INSERT INTO `sys_user_role` VALUES (85, 124, 14);
INSERT INTO `sys_user_role` VALUES (86, 125, 14);
INSERT INTO `sys_user_role` VALUES (87, 126, 14);
INSERT INTO `sys_user_role` VALUES (88, 155, 14);
INSERT INTO `sys_user_role` VALUES (89, 164, 14);
INSERT INTO `sys_user_role` VALUES (90, 165, 14);
INSERT INTO `sys_user_role` VALUES (91, 166, 14);
INSERT INTO `sys_user_role` VALUES (92, 167, 14);
INSERT INTO `sys_user_role` VALUES (93, 180, 14);
INSERT INTO `sys_user_role` VALUES (94, 197, 14);
INSERT INTO `sys_user_role` VALUES (95, 198, 14);
INSERT INTO `sys_user_role` VALUES (96, 199, 14);
INSERT INTO `sys_user_role` VALUES (97, 200, 14);
INSERT INTO `sys_user_role` VALUES (98, 201, 14);
INSERT INTO `sys_user_role` VALUES (99, 207, 14);
INSERT INTO `sys_user_role` VALUES (104, 209, 16);
INSERT INTO `sys_user_role` VALUES (105, 210, 14);
INSERT INTO `sys_user_role` VALUES (106, 211, 16);
INSERT INTO `sys_user_role` VALUES (107, 212, 14);
INSERT INTO `sys_user_role` VALUES (108, 213, 14);
INSERT INTO `sys_user_role` VALUES (109, 214, 14);
INSERT INTO `sys_user_role` VALUES (110, 245, 14);
INSERT INTO `sys_user_role` VALUES (111, 260, 9);
INSERT INTO `sys_user_role` VALUES (112, 261, 14);
INSERT INTO `sys_user_role` VALUES (114, 262, 14);
INSERT INTO `sys_user_role` VALUES (116, 208, 15);
INSERT INTO `sys_user_role` VALUES (117, 264, 14);
INSERT INTO `sys_user_role` VALUES (118, 1, 9);
INSERT INTO `sys_user_role` VALUES (119, 265, 15);
INSERT INTO `sys_user_role` VALUES (120, 263, 15);
INSERT INTO `sys_user_role` VALUES (122, 267, 14);
INSERT INTO `sys_user_role` VALUES (126, 268, 16);
INSERT INTO `sys_user_role` VALUES (127, 270, 16);
INSERT INTO `sys_user_role` VALUES (128, 271, 14);
INSERT INTO `sys_user_role` VALUES (130, 266, 9);
INSERT INTO `sys_user_role` VALUES (131, 272, 18);
INSERT INTO `sys_user_role` VALUES (132, 273, 16);
INSERT INTO `sys_user_role` VALUES (133, 274, 14);
INSERT INTO `sys_user_role` VALUES (134, 275, 14);
INSERT INTO `sys_user_role` VALUES (135, 276, 14);
INSERT INTO `sys_user_role` VALUES (136, 2, 19);

-- ----------------------------
-- Table structure for sys_user_token
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_token`;
CREATE TABLE `sys_user_token`  (
  `user_id` bigint(20) NOT NULL,
  `token` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'token',
  `expire_time` datetime(0) DEFAULT NULL COMMENT '过期时间',
  `update_time` datetime(0) DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`user_id`) USING BTREE,
  UNIQUE INDEX `token`(`token`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '系统用户Token' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_token
-- ----------------------------
INSERT INTO `sys_user_token` VALUES (1, '22a3db38525097cf80b75d4fe919be6a', '2021-06-23 17:36:08', '2021-05-24 17:36:08');
INSERT INTO `sys_user_token` VALUES (2, 'e10a249b4f243f88f04781e5b54325f7', '2021-06-23 17:40:00', '2021-05-24 17:40:00');

-- ----------------------------
-- Table structure for tb_user
-- ----------------------------
DROP TABLE IF EXISTS `tb_user`;
CREATE TABLE `tb_user`  (
  `user_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户名',
  `mobile` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '手机号',
  `password` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '密码',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`user_id`) USING BTREE,
  UNIQUE INDEX `username`(`username`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tb_user
-- ----------------------------
INSERT INTO `tb_user` VALUES (1, 'rjt', '15041145483', '8c6976e5b5410415bde908bd4dee15dfb167a9c873fc4bb8a81f6f2ab448a918', '2021-05-25 22:37:41');

SET FOREIGN_KEY_CHECKS = 1;
