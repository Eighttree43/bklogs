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

CREATE TABLE `user_auth`
(
    `id`          bigint       NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `username`    varchar(128) NOT NULL COMMENT '账户',
    `password`    varchar(255) NOT NULL COMMENT '密码',
    `create_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) COMMENT = '基础用户表';
create table bklogs.sudoku_notes
(
    id            bigint auto_increment
        primary key,
    hash_code     varchar(255)  null comment '哈希值',
    ask_sudoku    varchar(1024) null comment '原数独',
    answer_sudoku varchar(1024) null comment '结果数独'
);
CREATE TABLE `sudoku_notes`
(
    `id`            bigint NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `hash_code`     varchar(255)  DEFAULT NULL COMMENT '哈希值',
    `ask_sudoku`    varchar(1024) DEFAULT NULL COMMENT '原数独',
    `answer_sudoku` varchar(1024) DEFAULT NULL COMMENT '结果数独',
    PRIMARY KEY (`id`)
) COMMENT = '数独记录表';
