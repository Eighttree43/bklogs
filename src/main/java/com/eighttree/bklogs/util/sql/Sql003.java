package com.eighttree.bklogs.util.sql;

/**
 * kingbase生成重建序列语句
 *
 * @author zhangzihang
 * @since 2023-12-27 15:11
 */
public class Sql003 {
    public static void main(String[] args) {
        String initial = "ACT_EVT_LOG_LOG_NR__seq\n" +
                "ACT_HI_TSK_LOG_ID__seq\n" +
                "APP_DEPT_ID_seq\n" +
                "APP_DOWNLOAD_INFO_ID_seq\n" +
                "APP_MENU_ID_seq\n" +
                "APP_USER_ID_seq\n" +
                "BPM_FORM_ID_seq\n" +
                "BPM_OA_LEAVE_ID_seq\n" +
                "BPM_PROCESS_DEFINITION_EXT_COPY_ID_seq\n" +
                "BPM_PROCESS_DEFINITION_EXT_ID_seq\n" +
                "BPM_PROCESS_INSTANCE_EXT_COPY_ID_seq\n" +
                "BPM_PROCESS_INSTANCE_EXT_ID_seq\n" +
                "BPM_TASK_ASSIGN_RULE_ID_seq\n" +
                "BPM_TASK_EXT_ID_seq\n" +
                "BPM_USER_GROUP_ID_seq\n" +
                "CMS_AD_AD_ID_seq\n" +
                "CMS_AD_MATERIAL_ID_seq\n" +
                "CMS_ALBUM_MATERIAL_ID_seq\n" +
                "CMS_ARTICLE_ID_seq\n" +
                "CMS_ARTICLE_TEMPLATE_ID_seq\n" +
                "CMS_CATEGORY_CATEGORY_ID_seq\n" +
                "CMS_COMMENT_ID_seq\n" +
                "CMS_DONATE_ID_seq\n" +
                "CMS_FEEDBACK_ID_seq\n" +
                "CMS_FILETYPE_ID_seq\n" +
                "CMS_FRIEND_LINK_ID_seq\n" +
                "CMS_LINK_LINK_ID_seq\n" +
                "CMS_LINK_TYPE_ID_seq\n" +
                "CMS_MATERIAL_GROUP_GROUP_ID_seq\n" +
                "CMS_MATERIAL_USE_ID_seq\n" +
                "CMS_PV_ID_seq\n" +
                "CMS_SEARCH_HISTORY_ID_seq\n" +
                "CMS_SHORT_WORDS_ID_seq\n" +
                "CMS_SITE_MSG_ID_seq\n" +
                "CMS_SUGGESTION_ID_seq\n" +
                "CMS_TAGS_TAG_ID_seq\n" +
                "CMS_TEMPLATE_TEMPLATE_ID_seq\n" +
                "CMS_USER_DEVOTE_ID_seq\n" +
                "CMS_USER_SIGN_IN_ID_seq\n" +
                "DATASERVICE_API_ID_seq\n" +
                "DATASERVICE_CATALOG_ID_seq\n" +
                "DATASERVICE_DATASOURCE_ID_seq\n" +
                "DATASERVICE_FIELD_JOIN_ID_seq\n" +
                "DATASERVICE_FIELD_REQ_ID_seq\n" +
                "DATASERVICE_FIELD_RESP_ID_seq\n" +
                "DOC_SUGGESTION_ID_seq\n" +
                "FILL_AC_USER_AUTHORIZE_ID_seq\n" +
                "FILL_AC_USER_ID_seq\n" +
                "FILL_FM_FORM_EXT_ID_seq\n" +
                "FILL_FM_FORM_TEMPLATE_CATEGORY_ID_seq\n" +
                "FILL_FM_FORM_TEMPLATE_ID_seq\n" +
                "FILL_FM_FORM_THEME_CATEGORY_ID_seq\n" +
                "FILL_FM_FORM_THEME_ID_seq\n" +
                "FILL_FM_GROUP_ID_seq\n" +
                "FILL_FM_PUBLISH_ID_seq\n" +
                "FILL_FM_USER_FORM_AUTH_ID_seq\n" +
                "FILL_FM_USER_FORM_COLLABORATOR_SETTING_ID_seq\n" +
                "FILL_FM_USER_FORM_DATA_ID_seq\n" +
                "FILL_FM_USER_FORM_DATA_REPLY_ID_seq\n" +
                "FILL_FM_USER_FORM_ID_seq\n" +
                "FILL_FM_USER_FORM_ITEM_ID_seq\n" +
                "FILL_FM_USER_FORM_LOGIC_ID_seq\n" +
                "FILL_FM_USER_FORM_NOTIFY_SETTING_ID_seq\n" +
                "FILL_FM_USER_FORM_PERMS_GROUP_ID_seq\n" +
                "FILL_FM_USER_FORM_PUBLIC_ID_seq\n" +
                "FILL_FM_USER_FORM_SHARE_SETTING_ID_seq\n" +
                "FILL_FM_USER_FORM_SUBMIT_SETTING_ID_seq\n" +
                "FILL_FM_USER_FORM_THEME_ID_seq\n" +
                "FILL_FM_USER_FORM_WRITE_SETTING_ID_seq\n" +
                "FILL_FM_USER_GROUP_ID_seq\n" +
                "FILL_WX_MP_USER_ID_seq\n" +
                "FORUM_CATEGORY_CATEGORY_ID_seq\n" +
                "FORUM_COMMENT_ID_seq\n" +
                "FORUM_DOWNLOAD_HIS_ID_seq\n" +
                "FORUM_FAVOURITE_QUESTION_ID_seq\n" +
                "FORUM_FOCUS_USER_ID_seq\n" +
                "FORUM_MESSAGE_ID_seq\n" +
                "FORUM_QUESTION_ID_seq\n" +
                "FORUM_QUESTION_PAY_ID_seq\n" +
                "FORUM_REPORT_ID_seq\n" +
                "FORUM_SIGN_ID_seq\n" +
                "FORUM_TAGS_TAG_ID_seq\n" +
                "FORUM_VISIT_USER_ID_seq\n" +
                "INFRA_API_ACCESS_LOG_ID_seq\n" +
                "INFRA_API_ERROR_LOG_ID_seq\n" +
                "INFRA_CODEGEN_COLUMN_ID_seq\n" +
                "INFRA_CODEGEN_TABLE_ID_seq\n" +
                "INFRA_CONFIG_ID_seq\n" +
                "INFRA_DATA_SOURCE_CONFIG_ID_seq\n" +
                "INFRA_FILE_CONFIG_ID_seq\n" +
                "INFRA_FILE_CONTENT_ID_seq\n" +
                "INFRA_FILE_ID_seq\n" +
                "INFRA_JOB_ID_seq\n" +
                "INFRA_JOB_LOG_ID_seq\n" +
                "INFRA_TEST_DEMO_ID_seq\n" +
                "KX_CAS_KEYS_ID_seq\n" +
                "KX_CAS_OPERATION_ID_seq\n" +
                "MEMBER_USER_ID_seq\n" +
                "MT_ATTRIBUTE_MANAGE_ID_seq\n" +
                "MT_DEVICE_CATEGORY_ID_seq\n" +
                "MT_DEVICE_MANAGE_ID_seq\n" +
                "MT_DEVICE_TYPE_ARRTIBUTE_MODEL_ID_seq\n" +
                "MT_DEVICE_TYPE_ID_seq\n" +
                "MT_EQUIPMENT_MANAGE_ID_seq\n" +
                "PAY_APP_ID_seq\n" +
                "PAY_CHANNEL_ID_seq\n" +
                "PAY_MERCHANT_ID_seq\n" +
                "PAY_NOTIFY_LOG_ID_seq\n" +
                "PAY_NOTIFY_TASK_ID_seq\n" +
                "PAY_ORDER_EXTENSION_ID_seq\n" +
                "PAY_ORDER_ID_seq\n" +
                "PAY_REFUND_ID_seq\n" +
                "REP_DEMO_GONGSI_ID_seq\n" +
                "REP_DEMO_JIANPIAO_ID_seq\n" +
                "SPIDER_CONFIG_ID_seq\n" +
                "SPIDER_FIELD_FIELD_ID_seq\n" +
                "SPIDER_FILED_RULE_ID_seq\n" +
                "SPIDER_MISSION_MISSION_ID_seq\n" +
                "SYS_CONFIG_CONFIG_ID_seq\n" +
                "SYSTEM_APP_ID_seq\n" +
                "SYSTEM_DEPT_ID_seq\n" +
                "SYSTEM_DICT_DATA_ID_seq\n" +
                "SYSTEM_DICT_TYPE_ID_seq\n" +
                "SYSTEM_EDITION_ID_seq\n" +
                "SYSTEM_ERROR_CODE_ID_seq\n" +
                "SYSTEM_INFO_ID_seq\n" +
                "SYSTEM_LOGIN_LOG_ID_seq\n" +
                "SYSTEM_MENU_ID_seq\n" +
                "SYSTEM_NOTICE_ID_seq\n" +
                "SYSTEM_OAUTH2_ACCESS_TOKEN_ID_seq\n" +
                "SYSTEM_OAUTH2_CLIENT_ID_seq\n" +
                "SYSTEM_OAUTH2_REFRESH_TOKEN_ID_seq\n" +
                "SYSTEM_OPERATE_LOG_ID_seq\n" +
                "SYSTEM_POST_ID_seq\n" +
                "SYSTEM_ROLE_ID_seq\n" +
                "SYSTEM_ROLE_MENU_ID_seq\n" +
                "SYSTEM_SENSITIVE_WORD_ID_seq\n" +
                "SYSTEM_SMS_CHANNEL_ID_seq\n" +
                "SYSTEM_SMS_CODE_ID_seq\n" +
                "SYSTEM_SMS_LOG_ID_seq\n" +
                "SYSTEM_SMS_TEMPLATE_ID_seq\n" +
                "SYSTEM_SOCIAL_USER_BIND_ID_seq\n" +
                "SYSTEM_SOCIAL_USER_ID_seq\n" +
                "SYSTEM_TENANT_ID_seq\n" +
                "SYSTEM_TENANT_PACKAGE_ID_seq\n" +
                "SYSTEM_USER_POST_ID_seq\n" +
                "SYSTEM_USER_ROLE_ID_seq\n" +
                "SYSTEM_USER_SESSION_ID_seq\n" +
                "SYSTEM_USERS_ID_seq\n" +
                "ZT_PRODUCT_ID_seq";
        String[] sequenceList = initial.split("\n");
        for (String sequence : sequenceList) {
//            String[] s = sequence.replace("_seq", "").split("%");
//            System.out.println("select setval('" + sequence.replace("%", "_") + "',(select max(" + s[1] + ") from " + s[0] + ")::BIGINT);");
            String s = sequence.replace("_ID_seq", "");
            System.out.println("select setval('" + sequence + "',(select max(ID) from " + s + ")::BIGINT);");
        }
    }
}
