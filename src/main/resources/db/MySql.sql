-- ----------------------------
-- Table structure for ocr_log
-- ----------------------------
CREATE TABLE `ocr_log`
(
    `id`          bigint   NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `time`        bigint   NULL DEFAULT NULL COMMENT '识别耗时/毫秒',
    `words`       text     NULL COMMENT '识别的文字',
    `create_time` datetime NOT NULL COMMENT '创建时间',
    `create_user` bigint   NULL DEFAULT NULL COMMENT '创建人',
    `update_time` datetime NOT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) COMMENT = '文字识别日志';

-- ----------------------------
-- Table structure for open_ai_chat
-- ----------------------------
CREATE TABLE `open_ai_chat`
(
    `id`          bigint       NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `name`        varchar(255) NULL DEFAULT NULL COMMENT '聊天室名',
    `state`       int          NULL DEFAULT NULL COMMENT '聊天室状态 0-关闭 1-正常',
    `create_time` datetime     NULL DEFAULT NULL COMMENT '创建时间',
    `create_user` bigint       NULL DEFAULT NULL COMMENT '创建人id',
    `update_time` datetime     NULL DEFAULT NULL COMMENT '更新时间',
    `update_user` bigint       NULL DEFAULT NULL COMMENT '更新人',
    PRIMARY KEY (`id`) USING BTREE
) COMMENT = '聊天室';

-- ----------------------------
-- Table structure for open_ai_chat_content
-- ----------------------------
CREATE TABLE `open_ai_chat_content`
(
    `id`          bigint       NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `chat_id`     bigint       NULL DEFAULT NULL COMMENT '聊天室id',
    `role`        varchar(255) NULL DEFAULT NULL COMMENT '角色',
    `content`     text         NULL COMMENT '对话',
    `create_time` datetime     NULL DEFAULT NULL COMMENT '创建时间',
    `create_user` bigint       NULL DEFAULT NULL COMMENT '创建人id',
    PRIMARY KEY (`id`) USING BTREE
) COMMENT = '聊天室聊天记录';

-- ----------------------------
-- Table structure for open_ai_content
-- ----------------------------
CREATE TABLE `open_ai_content`
(
    `id`          bigint       NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `message_id`  varchar(255) NULL DEFAULT NULL COMMENT '一次性对话id',
    `role`        varchar(255) NULL DEFAULT NULL COMMENT '角色',
    `content`     text         NULL COMMENT '对话',
    `create_time` datetime     NULL DEFAULT NULL COMMENT '创建时间',
    `create_user` bigint       NULL DEFAULT NULL COMMENT '创建人id',
    PRIMARY KEY (`id`) USING BTREE
) COMMENT = '单次聊天记录';

-- ----------------------------
-- Table structure for resources
-- ----------------------------
CREATE TABLE `resources`
(
    `id`       bigint       NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `api_path` varchar(255) NULL DEFAULT NULL COMMENT '接口路径',
    `api_name` varchar(128) NULL DEFAULT NULL COMMENT '接口名',
    PRIMARY KEY (`id`) USING BTREE
) COMMENT = '资源表';

-- ----------------------------
-- Table structure for role
-- ----------------------------
CREATE TABLE `role`
(
    `id`        bigint       NOT NULL AUTO_INCREMENT COMMENT '角色id',
    `role_name` varchar(128) NULL DEFAULT NULL COMMENT '角色名',
    PRIMARY KEY (`id`) USING BTREE
) COMMENT = '角色表';

-- ----------------------------
-- Table structure for role_resources
-- ----------------------------
CREATE TABLE `role_resources`
(
    `id`           bigint NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `role_id`      bigint NULL DEFAULT NULL COMMENT '角色id',
    `resources_id` bigint NULL DEFAULT NULL COMMENT '资源id',
    PRIMARY KEY (`id`) USING BTREE
) COMMENT = '角色资源表';

-- ----------------------------
-- Table structure for role_user
-- ----------------------------
CREATE TABLE `role_user`
(
    `id`          bigint       NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `role_id`     bigint       NULL DEFAULT NULL COMMENT '角色id',
    `user_id`     bigint       NULL DEFAULT NULL COMMENT '用户id',
    `create_time` datetime     NULL DEFAULT NULL COMMENT '创建时间',
    `create_by`   varchar(128) NULL DEFAULT NULL COMMENT '创建人',
    PRIMARY KEY (`id`) USING BTREE
);

-- ----------------------------
-- Table structure for sudoku_notes
-- ----------------------------
CREATE TABLE `sudoku_notes`
(
    `id`            bigint        NOT NULL AUTO_INCREMENT,
    `hash_code`     varchar(255)  NULL DEFAULT NULL COMMENT '哈希值',
    `ask_sudoku`    varchar(1024) NULL DEFAULT NULL COMMENT '原数独',
    `answer_sudoku` varchar(1024) NULL DEFAULT NULL COMMENT '结果数独',
    PRIMARY KEY (`id`) USING BTREE
);

-- ----------------------------
-- Table structure for user_auth
-- ----------------------------
CREATE TABLE `user_auth`
(
    `id`          bigint       NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `username`    varchar(128) NOT NULL COMMENT '账户',
    `password`    varchar(255) NOT NULL COMMENT '密码',
    `create_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) COMMENT = '基础用户表';

-- ----------------------------
-- Table structure for warship_girls_r
-- ----------------------------
CREATE TABLE `warship_girls_r`
(
    `id`           bigint       NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `times`        int          NULL DEFAULT NULL COMMENT '出征次数',
    `avg_time`     bigint       NULL DEFAULT NULL COMMENT '平均用时 ms',
    `map_type`     varchar(255) NULL DEFAULT NULL COMMENT '地图类型',
    `map`          varchar(255) NULL DEFAULT NULL COMMENT '地图名',
    `battle_times` int          NULL DEFAULT NULL COMMENT '一次出征的战斗次数',
    `create_time`  datetime     NOT NULL COMMENT '创建时间',
    `update_time`  datetime     NOT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) COMMENT = '战舰少女执行日志';
