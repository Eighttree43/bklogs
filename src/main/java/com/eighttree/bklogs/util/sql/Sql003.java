package com.eighttree.bklogs.util.sql;

import java.util.List;

/**
 * kingbase生成重建序列语句
 *
 * @author zhangzihang
 * @since 2023-12-27 15:11
 */
public class Sql003 {
    public static void main(String[] args) {
        getIdNull();
    }

    private static void getIdNull() {
        String schemaName = "low_code";
        String template = "CREATE OR REPLACE TRIGGER IDNULL_%s BEFORE INSERT ON %s.\"%s\" FOR EACH ROW BEGIN IF NEW.\"%s\" ISNULL THEN NEW.\"%s\" = nextval('%s'); END IF; END;";
        String seq = "select setval('API_MANAGE_ID_seq',(select max(ID) from API_MANAGE)::BIGINT);\n" +
                "select setval('APP_ID_seq',(select max(ID) from APP)::BIGINT);\n" +
                "select setval('BIYI_CHART_ID_seq',(select max(ID) from BIYI_CHART)::BIGINT);\n" +
                "select setval('BIYI_CHART_PARAM_ID_seq',(select max(ID) from BIYI_CHART_PARAM)::BIGINT);\n" +
                "select setval('BIYI_DASHBOARD_ELEMENT_SORT_ID_seq',(select max(ID) from BIYI_DASHBOARD_ELEMENT_SORT)::BIGINT);\n" +
                "select setval('BIYI_LOWCODE_APPLICATION_ID_seq',(select max(ID) from BIYI_LOWCODE_APPLICATION)::BIGINT);\n" +
                "select setval('BIYI_LOWCODE_APPLICATION_OBJECT_ID_seq',(select max(ID) from BIYI_LOWCODE_APPLICATION_OBJECT)::BIGINT);\n" +
                "select setval('BIYI_REPORT_ID_seq',(select max(ID) from BIYI_REPORT)::BIGINT);\n" +
                "select setval('BIYI_REPORT_PARAM_ID_seq',(select max(ID) from BIYI_REPORT_PARAM)::BIGINT);\n" +
                "select setval('CHART_DATA_THEME_FIELD_ID_seq',(select max(ID) from CHART_DATA_THEME_FIELD)::BIGINT);\n" +
                "select setval('CHART_DATA_THEME_ID_seq',(select max(ID) from CHART_DATA_THEME)::BIGINT);\n" +
                "select setval('CHART_DATA_THEME_PARAM_ID_seq',(select max(ID) from CHART_DATA_THEME_PARAM)::BIGINT);\n" +
                "select setval('CHART_DESIGN_ID_seq',(select max(ID) from CHART_DESIGN)::BIGINT);\n" +
                "select setval('CHART_ID_seq',(select max(ID) from CHART)::BIGINT);\n" +
                "select setval('CMS_CATEGORY_ID_seq',(select max(ID) from CMS_CATEGORY)::BIGINT);\n" +
                "select setval('CMS_CONTENT_ID_seq',(select max(ID) from CMS_CONTENT)::BIGINT);\n" +
                "select setval('CMS_FILE_ID_seq',(select max(ID) from CMS_FILE)::BIGINT);\n" +
                "select setval('CMS_WEBPAGE_ID_seq',(select max(ID) from CMS_WEBPAGE)::BIGINT);\n" +
                "select setval('CODE_REPOSITORY_ID_seq',(select max(ID) from CODE_REPOSITORY)::BIGINT);\n" +
                "select setval('COMMENT_ID_seq',(select max(ID) from COMMENT)::BIGINT);\n" +
                "select setval('COMPONENT_BACKEND_ID_seq',(select max(ID) from COMPONENT_BACKEND)::BIGINT);\n" +
                "select setval('COMPONENT_BACKEND_SQL_ID_seq',(select max(ID) from COMPONENT_BACKEND_SQL)::BIGINT);\n" +
                "select setval('COMPONENT_FRONTEND_DEPENDENCY_ID_seq',(select max(ID) from COMPONENT_FRONTEND_DEPENDENCY)::BIGINT);\n" +
                "select setval('COMPONENT_FRONTEND_ID_seq',(select max(ID) from COMPONENT_FRONTEND)::BIGINT);\n" +
                "select setval('COMPONENT_FRONTEND_IMP_ID_seq',(select max(ID) from COMPONENT_FRONTEND_IMP)::BIGINT);\n" +
                "select setval('COMPONENT_ID_seq',(select max(ID) from COMPONENT)::BIGINT);\n" +
                "select setval('CSCP_DICT_ID_seq',(select max(ID) from CSCP_DICT)::BIGINT);\n" +
                "select setval('CSCP_DICT_ITEM_ID_seq',(select max(ID) from CSCP_DICT_ITEM)::BIGINT);\n" +
                "select setval('CSCP_LOG_LOGIN_ID_seq',(select max(ID) from CSCP_LOG_LOGIN)::BIGINT);\n" +
                "select setval('CSCP_LOG_OPERATION_ID_seq',(select max(ID) from CSCP_LOG_OPERATION)::BIGINT);\n" +
                "select setval('CSCP_MENUS_ID_seq',(select max(ID) from CSCP_MENUS)::BIGINT);\n" +
                "select setval('CSCP_ROLE_MENU_ID_seq',(select max(ID) from CSCP_ROLE_MENU)::BIGINT);\n" +
                "select setval('CSCP_ROLES_ID_seq',(select max(ID) from CSCP_ROLES)::BIGINT);\n" +
                "select setval('CSCP_USER_DETAIL_EXTEND_ID_seq',(select max(ID) from CSCP_USER_DETAIL_EXTEND)::BIGINT);\n" +
                "select setval('CSCP_USER_DETAIL_ID_seq',(select max(ID) from CSCP_USER_DETAIL)::BIGINT);\n" +
                "select setval('CSCP_USER_ID_seq',(select max(ID) from CSCP_USER)::BIGINT);\n" +
                "select setval('CSCP_USER_ORG_ID_seq',(select max(ID) from CSCP_USER_ORG)::BIGINT);\n" +
                "select setval('CSCP_USER_PASSWORD_CHANGE_LOG_ID_seq',(select max(ID) from CSCP_USER_PASSWORD_CHANGE_LOG)::BIGINT);\n" +
                "select setval('CSCP_USER_ROLE_ID_seq',(select max(ID) from CSCP_USER_ROLE)::BIGINT);\n" +
                "select setval('CSCP_USER_WORK_GROUP_ID_seq',(select max(ID) from CSCP_USER_WORK_GROUP)::BIGINT);\n" +
                "select setval('CSCP_WORK_GROUP_ID_seq',(select max(ID) from CSCP_WORK_GROUP)::BIGINT);\n" +
                "select setval('CSCP_WORK_GROUP_ORG_ID_seq',(select max(ID) from CSCP_WORK_GROUP_ORG)::BIGINT);\n" +
                "select setval('DASHBOARD_ID_seq',(select max(ID) from DASHBOARD)::BIGINT);\n" +
                "select setval('DASHBOARD_LAYERS_ID_seq',(select max(ID) from DASHBOARD_LAYERS)::BIGINT);\n" +
                "select setval('DASHBOARD_STYLE_ID_seq',(select max(ID) from DASHBOARD_STYLE)::BIGINT);\n" +
                "select setval('DB_COLUMN_DATA_TYPE_ID_seq',(select max(ID) from DB_COLUMN_DATA_TYPE)::BIGINT);\n" +
                "select setval('DB_ID_seq',(select max(ID) from DB)::BIGINT);\n" +
                "select setval('DB_TYPE_ID_seq',(select max(ID) from DB_TYPE)::BIGINT);\n" +
                "select setval('DEV_OPS_PROGRAM_TEMPLATE_TYPE_ID_seq',(select max(ID) from DEV_OPS_PROGRAM_TEMPLATE_TYPE)::BIGINT);\n" +
                "select setval('DOOR_APP_APP_ID_seq',(select max(APP_ID) from DOOR_APP)::BIGINT);\n" +
                "select setval('LOG_ERROR_ID_seq',(select max(ID) from LOG_ERROR)::BIGINT);\n" +
                "select setval('MDIY_DICT_DICT_ID_seq',(select max(DICT_ID) from MDIY_DICT)::BIGINT);\n" +
                "select setval('MDIY_MODEL_ID_seq',(select max(ID) from MDIY_MODEL)::BIGINT);\n" +
                "select setval('MDIY_PAGE_PAGE_ID_seq',(select max(PAGE_ID) from MDIY_PAGE)::BIGINT);\n" +
                "select setval('MDIY_POST_FEEDBACK_ID_seq',(select max(ID) from MDIY_POST_FEEDBACK)::BIGINT);\n" +
                "select setval('MDIY_TAG_ID_seq',(select max(ID) from MDIY_TAG)::BIGINT);\n" +
                "select setval('MDIY_TAG_SQL_COPY1_ID_seq',(select max(ID) from MDIY_TAG_SQL_COPY1)::BIGINT);\n" +
                "select setval('MDIY_TAG_SQL_ID_seq',(select max(ID) from MDIY_TAG_SQL)::BIGINT);\n" +
                "select setval('MEMBER_ID_seq',(select max(ID) from MEMBER)::BIGINT);\n" +
                "select setval('MEMBER_ROLE_ID_seq',(select max(ID) from MEMBER_ROLE)::BIGINT);\n" +
                "select setval('MOBILE_LOW_CODE_ID_seq',(select max(ID) from MOBILE_LOW_CODE)::BIGINT);\n" +
                "select setval('MOBILE_LOW_CODE_JS_FUN_ID_seq',(select max(ID) from MOBILE_LOW_CODE_JS_FUN)::BIGINT);\n" +
                "select setval('MOBILE_LOW_CODE_JS_PANEL_ID_seq',(select max(ID) from MOBILE_LOW_CODE_JS_PANEL)::BIGINT);\n" +
                "select setval('MODEL_MODEL_ID_seq',(select max(MODEL_ID) from MODEL)::BIGINT);\n" +
                "select setval('MODULE_DATA_COPY1_ID_seq',(select max(ID) from MODULE_DATA_COPY1)::BIGINT);\n" +
                "select setval('MODULE_DATA_COPY2_ID_seq',(select max(ID) from MODULE_DATA_COPY2)::BIGINT);\n" +
                "select setval('MODULE_DATA_ID_seq',(select max(ID) from MODULE_DATA)::BIGINT);\n" +
                "select setval('MODULE_FILE_ID_seq',(select max(ID) from MODULE_FILE)::BIGINT);\n" +
                "select setval('MODULE_OPEN_CAPACITY_ID_seq',(select max(ID) from MODULE_OPEN_CAPACITY)::BIGINT);\n" +
                "select setval('MODULE_OPEN_CAPACITY_NOTICE_LOG_ID_seq',(select max(ID) from MODULE_OPEN_CAPACITY_NOTICE_LOG)::BIGINT);\n" +
                "select setval('MODULE_TYPE_ID_seq',(select max(ID) from MODULE_TYPE)::BIGINT);\n" +
                "select setval('ONL_REPORT_CONFIG_ID_seq',(select max(ID) from ONL_REPORT_CONFIG)::BIGINT);\n" +
                "select setval('ONL_REPORT_DATASET_FIELD_ID_seq',(select max(ID) from ONL_REPORT_DATASET_FIELD)::BIGINT);\n" +
                "select setval('ONL_REPORT_DATASET_ID_seq',(select max(ID) from ONL_REPORT_DATASET)::BIGINT);\n" +
                "select setval('ONL_REPORT_DATASET_PARAM_ID_seq',(select max(ID) from ONL_REPORT_DATASET_PARAM)::BIGINT);\n" +
                "select setval('ONL_REPORT_DATASET_RELATIONSHIP_ID_seq',(select max(ID) from ONL_REPORT_DATASET_RELATIONSHIP)::BIGINT);\n" +
                "select setval('ONL_REPORT_ID_seq',(select max(ID) from ONL_REPORT)::BIGINT);\n" +
                "select setval('PROGRAM_COMPONENT_ID_seq',(select max(ID) from PROGRAM_COMPONENT)::BIGINT);\n" +
                "select setval('PROGRAM_ID_seq',(select max(ID) from PROGRAM)::BIGINT);\n" +
                "select setval('PROGRAM_OPEN_CAPACITY_ID_seq',(select max(ID) from PROGRAM_OPEN_CAPACITY)::BIGINT);\n" +
                "select setval('PROGRAM_SOA_APPLICATION_ID_seq',(select max(ID) from PROGRAM_SOA_APPLICATION)::BIGINT);\n" +
                "select setval('PROGRAM_TEMPLATE_CATEGORY_ID_seq',(select max(ID) from PROGRAM_TEMPLATE_CATEGORY)::BIGINT);\n" +
                "select setval('PROGRAM_TEMPLATE_COMPONENT_ID_seq',(select max(ID) from PROGRAM_TEMPLATE_COMPONENT)::BIGINT);\n" +
                "select setval('PROGRAM_TEMPLATE_CUSTOM_FIELD_ID_seq',(select max(ID) from PROGRAM_TEMPLATE_CUSTOM_FIELD)::BIGINT);\n" +
                "select setval('PROGRAM_TEMPLATE_CUSTOM_FIELD_MULTI_ELEMENT_ID_seq',(select max(ID) from PROGRAM_TEMPLATE_CUSTOM_FIELD_MULTI_ELEMENT)::BIGINT);\n" +
                "select setval('PROGRAM_TEMPLATE_CUSTOM_FIELD_MULTI_ELEMENT_INPUT_ID_seq',(select max(ID) from PROGRAM_TEMPLATE_CUSTOM_FIELD_MULTI_ELEMENT_INPUT)::BIGINT);\n" +
                "select setval('PROGRAM_TEMPLATE_CUSTOM_FIELD_SAME_AS_ELEMENT_ID_seq',(select max(ID) from PROGRAM_TEMPLATE_CUSTOM_FIELD_SAME_AS_ELEMENT)::BIGINT);\n" +
                "select setval('PROGRAM_TEMPLATE_CUSTOM_FIELD_SAME_AS_ELEMENT_INPUT_ID_seq',(select max(ID) from PROGRAM_TEMPLATE_CUSTOM_FIELD_SAME_AS_ELEMENT_INPUT)::BIGINT);\n" +
                "select setval('PROGRAM_TEMPLATE_CUSTOM_FIELD_SINGLE_ELEMENT_ID_seq',(select max(ID) from PROGRAM_TEMPLATE_CUSTOM_FIELD_SINGLE_ELEMENT)::BIGINT);\n" +
                "select setval('PROGRAM_TEMPLATE_CUSTOM_FIELD_SINGLE_ELEMENT_INPUT_ID_seq',(select max(ID) from PROGRAM_TEMPLATE_CUSTOM_FIELD_SINGLE_ELEMENT_INPUT)::BIGINT);\n" +
                "select setval('PROGRAM_TEMPLATE_FIXED_FIELD_ID_seq',(select max(ID) from PROGRAM_TEMPLATE_FIXED_FIELD)::BIGINT);\n" +
                "select setval('PROGRAM_TEMPLATE_ID_seq',(select max(ID) from PROGRAM_TEMPLATE)::BIGINT);\n" +
                "select setval('PROGRAM_TEMPLATE_VERSION_ID_seq',(select max(ID) from PROGRAM_TEMPLATE_VERSION)::BIGINT);\n" +
                "select setval('PROGRAM_YT_APP_ID_seq',(select max(ID) from PROGRAM_YT_APP)::BIGINT);\n" +
                "select setval('PROJECT_ID_seq',(select max(ID) from PROJECT)::BIGINT);\n" +
                "select setval('ROLE_PERMISSION_ID_seq',(select max(ID) from ROLE_PERMISSION)::BIGINT);\n" +
                "select setval('SRD_REPOSITORY_ID_seq',(select max(ID) from SRD_REPOSITORY)::BIGINT);\n" +
                "select setval('TEMPLATE_LANGUAGE_CODE_ID_seq',(select max(ID) from TEMPLATE_LANGUAGE_CODE)::BIGINT);\n" +
                "select setval('TEMPLATE_LANGUAGE_ID_seq',(select max(ID) from TEMPLATE_LANGUAGE)::BIGINT);\n" +
                "select setval('TEMPLATE_TYPE_ID_seq',(select max(ID) from TEMPLATE_TYPE)::BIGINT);\n" +
                "select setval('TEMPLATE_USE_CODE_ID_seq',(select max(ID) from TEMPLATE_USE_CODE)::BIGINT);\n" +
                "select setval('TEMPLATE_USE_ID_seq',(select max(ID) from TEMPLATE_USE)::BIGINT);\n" +
                "select setval('TENANT_ID_seq',(select max(ID) from TENANT)::BIGINT);\n" +
                "select setval('TT_ORDER_ID_seq',(select max(ID) from TT_ORDER)::BIGINT);\n" +
                "select setval('LIKE_ID_seq',(select max(ID) from \"LIKE\")::BIGINT);\n" +
                "select setval('USER_PROJECT_ID_seq',(select max(ID) from USER_PROJECT)::BIGINT);\n";
        List<String> seqs = List.of(seq.replace("\n", "").split(";"));
        for (String s : seqs) {
            String id = s.split("max\\(")[1].split("from")[0];
            id = id.substring(0, id.lastIndexOf(")"));
            String seqName = s.substring(s.indexOf("'") + 1, s.lastIndexOf("'"));
            String tableName = s.split("from")[1].split("\\)")[0].replace(" ", "").replace("\"", "");
            System.out.printf((template) + "%n", tableName, schemaName, tableName, id, id, seqName);
        }

    }

    private static void getSeq() {
        String initial = "BIG_PROJECT_COURSE_ID_seq\n" +
                "COMMENT_ID_seq\n" +
                "CSCP_APP_INFO_ID_seq\n";
        String[] sequenceList = initial.split("\n");
        for (String sequence : sequenceList) {
            String s = sequence.replace("_ID_seq", "");
            System.out.println("select setval('" + sequence + "',(select max(ID) from " + s + ")::BIGINT);");
        }
    }
}
