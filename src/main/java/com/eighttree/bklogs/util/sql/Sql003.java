package com.eighttree.bklogs.util.sql;

/**
 * kingbase生成重建序列语句
 *
 * @author zhangzihang
 * @since 2023-12-27 15:11
 */
public class Sql003 {
    public static void main(String[] args) {
        String initial = "BIG_PROJECT_COURSE_ID_seq\n" +
                "COMMENT_ID_seq\n" +
                "CSCP_APP_INFO_ID_seq\n" +
                "CSCP_APP_USER_ID_seq\n" +
                "CSCP_APPLICATION__PRODUCT_ID_seq\n" +
                "CSCP_APPLICATION_ID_seq\n" +
                "CSCP_AUTO_BUILD_INFO_ID_seq\n" +
                "CSCP_BUILD_INFO_ID_seq\n" +
                "CSCP_BUILD_PREFIX_ID_seq\n" +
                "CSCP_BUILD_SUFFIX_ID_seq\n" +
                "CSCP_CODE_DIFF_NUM_ID_seq\n" +
                "CSCP_GIT_DATA_ID_seq\n" +
                "CSCP_GIT_STAT_ID_seq\n" +
                "CSCP_LOG_LOGIN_ID_seq\n" +
                "CSCP_LOG_OPERATION_ID_seq\n" +
                "CSCP_LOG_OPERATION_NEW_ID_seq\n" +
                "CSCP_MENUS_COPY1_ID_seq\n" +
                "CSCP_MENUS_ID_seq\n" +
                "CSCP_METRIC_CALCULATE_ID_seq\n" +
                "CSCP_MICRO_SERVICE_OPERATION_ID_seq\n" +
                "CSCP_MICRO_SERVICE_VERSION_ID_seq\n" +
                "CSCP_MICRO_SERVICE_VERSION_PARAM_ID_seq\n" +
                "CSCP_OBJECT_ATTACHMENT_ID_seq\n" +
                "CSCP_ORG_COPY1_ID_seq\n" +
                "CSCP_ORG_ID_seq\n" +
                "CSCP_PERMISSIONS_ID_seq\n" +
                "CSCP_PREFIX_DATA_COLLECTION_ID_seq\n" +
                "CSCP_PREFIX_DATA_GROUP_EMAIL_ID_seq\n" +
                "CSCP_PROJECT_APPLICATION_ID_seq\n" +
                "CSCP_PROJECT_RESOURCE_QUOTAS_ID_seq\n" +
                "CSCP_PROMTHEUS_RULES_ID_seq\n" +
                "CSCP_QUERY_FORM_ID_seq\n" +
                "CSCP_RELEASE_RESOURCE_ID_seq\n" +
                "CSCP_RESOURCE_QUOTAS_ID_seq\n" +
                "CSCP_ROLE_MENU_COPY1_ID_seq\n" +
                "CSCP_ROLE_MENU_ID_seq\n" +
                "CSCP_ROLE_PERMISSIONS_ID_seq\n" +
                "CSCP_ROLES_ID_seq\n" +
                "CSCP_SHIFT_COLUMN_ID_seq\n" +
                "CSCP_SYNC_BATCH_SWITCH_ID_seq\n" +
                "CSCP_SYNC_GITLIB_LOG_ID_seq\n" +
                "CSCP_SYNCDATA_LOG_ID_seq\n" +
                "CSCP_USER_ALERT_CFG_ID_seq\n" +
                "CSCP_USER_BINDING_ID_seq\n" +
                "CSCP_USER_DETAIL_EXTEND_ID_seq\n" +
                "CSCP_USER_DETAIL_ID_seq\n" +
                "CSCP_USER_ID_seq\n" +
                "CSCP_USER_ORG_ID_seq\n" +
                "CSCP_USER_QUERY_FORM_ID_seq\n" +
                "CSCP_USER_ROLE_ID_seq\n" +
                "CSCP_USER_WORK_GROUP_ID_seq\n" +
                "CSCP_VERSION_RECORD_ID_seq\n" +
                "CSCP_VERSION_RECORD_READ_LOG_ID_seq\n" +
                "CSCP_WORK_GROUP_ID_seq\n" +
                "CSCP_WORK_GROUP_ORG_ID_seq\n" +
                "CSCP_ZT_RESOURCE_ID_seq\n" +
                "EFFICIENCY_OPERATE_INDICATOR_ID_seq\n" +
                "FEEDBACK_PROBLEM_ID_seq\n" +
                "GIT_STAT_ID_seq\n" +
                "GIT_STAT_WEEK_ID_seq\n" +
                "LIKE_ID_seq\n" +
                "LZ_CODELINES_ANALYSIS_ID_seq\n" +
                "LZ_PIPELINE_ANALYSIS_ID_seq\n" +
                "LZ_PIPELINE_CONFIG_ID_seq\n" +
                "LZ_PIPELINE_RECORD_ID_seq\n" +
                "LZ_PROJECT_ID_seq\n" +
                "LZ_SONAR_ANALYSIS_ID_seq\n" +
                "MESSAGE_TYPE_ID_seq\n" +
                "NAVI_BAR0727_2_ID_seq\n" +
                "NAVI_BAR_ID_seq\n" +
                "OPEN_NOTICE_ID_seq\n" +
                "PERFORMANCE_ANALYSIS_GIT_CODECHECK_ID_seq\n" +
                "PERFORMANCE_ANALYSIS_GIT_CODESTATISTIC_ID_seq\n" +
                "PERFORMANCE_ANALYSIS_GIT_COLLECTION_ID_seq\n" +
                "PERFORMANCE_ANALYSIS_GROUP_EMAIL_ID_seq\n" +
                "QC_BUILD_STORY_ID_seq\n" +
                "QC_QUALITY_MON_REPORT_INDEX_SCORE_SCORE_ID_seq\n" +
                "QC_QUALITY_MON_REPORT_QA_SCORE_SCORE_ID_seq\n" +
                "QC_QUALITY_QUARTER_REPORT_INDEX_SCORE_SCORE_ID_seq\n" +
                "QC_QUALITY_QUARTER_REPORT_QA_SCORE_SCORE_ID_seq\n" +
                "QC_QUALITY_YEAR_REPORT_INDEX_SCORE_SCORE_ID_seq\n" +
                "QC_QUALITY_YEAR_REPORT_QA_SCORE_SCORE_ID_seq\n" +
                "QC_REPORT_INDEX_CONFIG_CFG_ID_seq\n" +
                "QC_TELECOMMUTE_GIT_COLLECTION_ID_seq\n" +
                "QC_TELECOMMUTE_GIT_DATA_ID_seq\n" +
                "QC_TELECOMMUTE_SVN_COLLECTION_ID_seq\n" +
                "QC_TELECOMMUTE_SVN_DATA_ID_seq\n" +
                "QC_WH_DETAIL20200915_DETAIL_ID_seq\n" +
                "QC_WH_DETAIL_DETAIL_ID_seq\n" +
                "QC_WH_SUMMARY20200915_SUMMARY_ID_seq\n" +
                "QC_WH_SUMMARY_SUMMARY_ID_seq\n" +
                "QC_WH_TASK_TYPE_ID_seq\n" +
                "QUESTION_DIC_ID_seq\n" +
                "QUESTION_USER_ANSWER_ID_seq\n" +
                "REGEXREGISTEREDSERVICE_ID_seq\n" +
                "REGEXREGISTEREDSERVICEPROPERTY_ID_seq\n" +
                "REGISTEREDSERVICEIMPLCONTACT_ID_seq\n" +
                "SAMLMETADATADOCUMENT_ID_seq\n" +
                "WORKER_NODE_ID_seq\n" +
                "ZT_ACTION_ID_seq\n" +
                "ZT_ASSET_ID_seq\n" +
                "ZT_ATTEND_ID_seq\n" +
                "ZT_ATTENDSTAT_ID_seq\n" +
                "ZT_BLOCK_ID_seq\n" +
                "ZT_BRANCH_ID_seq\n" +
                "ZT_BUG_ID_seq\n" +
                "ZT_BUILD_ID_seq\n" +
                "ZT_CASE_ID_seq\n" +
                "ZT_CASESTEP_ID_seq\n" +
                "ZT_COMPANY_ID_seq\n" +
                "ZT_CONFIG_ID_seq\n" +
                "ZT_CRON_ID_seq\n" +
                "ZT_DEPLOY_ID_seq\n" +
                "ZT_DEPLOYSTEP_ID_seq\n" +
                "ZT_DEPT_COPY1_ID_seq\n" +
                "ZT_DEPT_ID_seq\n" +
                "ZT_DEPT_PROD_ID_seq\n" +
                "ZT_DOC_COPY1_ID_seq\n" +
                "ZT_DOC_ID_seq\n" +
                "ZT_DOCCONTENT_ID_seq\n" +
                "ZT_DOCLIB_ID_seq\n" +
                "ZT_EFFORT_ID_seq\n" +
                "ZT_ENTRY_ID_seq\n" +
                "ZT_EXTENSION_ID_seq\n" +
                "ZT_FEEDBACK_ID_seq\n" +
                "ZT_FILE_ID_seq\n" +
                "ZT_GROUP_ID_seq\n" +
                "ZT_HISTORY_ID_seq\n" +
                "ZT_HOLIDAY_ID_seq\n" +
                "ZT_HOST_ID_seq\n" +
                "ZT_IM_CHAT_ID_seq\n" +
                "ZT_IM_CHATUSER_ID_seq\n" +
                "ZT_IM_MESSAGE_ID_seq\n" +
                "ZT_LANG_ID_seq\n" +
                "ZT_LEAVE_ID_seq\n" +
                "ZT_LIEU_ID_seq\n" +
                "ZT_LOG_ID_seq\n" +
                "ZT_MAILQUEUE_ID_seq\n" +
                "ZT_MODULE_COPY_ID_seq\n" +
                "ZT_MODULE_ID_seq\n" +
                "ZT_NOTIFY_ID_seq\n" +
                "ZT_OVERTIME_ID_seq\n" +
                "ZT_PRODUCT_ID_seq\n" +
                "ZT_PRODUCTPLAN_ID_seq\n" +
                "ZT_PROJECT_ID_seq\n" +
                "ZT_PROJECT_SYNC_ID_seq\n" +
                "ZT_RELATIONOFTASKS_ID_seq\n" +
                "ZT_RELEASE_ID_seq\n" +
                "ZT_REPO_ID_seq\n" +
                "ZT_REPOFILES_ID_seq\n" +
                "ZT_REPOHISTORY_ID_seq\n" +
                "ZT_REPORT_ID_seq\n" +
                "ZT_SCORE_ID_seq\n" +
                "ZT_SEARCHINDEX_ID_seq\n" +
                "ZT_SERVERROOM_ID_seq\n" +
                "ZT_SERVICE_ID_seq\n" +
                "ZT_STORY_ID_seq\n" +
                "ZT_TASK_ID_seq\n" +
                "ZT_TASKESTIMATE_ID_seq\n" +
                "ZT_TEAM_COPY_ID_seq\n" +
                "ZT_TEAM_ID_seq\n" +
                "ZT_TESTREPORT_ID_seq\n" +
                "ZT_TESTRESULT_ID_seq\n" +
                "ZT_TESTRUN_ID_seq\n" +
                "ZT_TESTSUITE_ID_seq\n" +
                "ZT_TESTTASK_ID_seq\n" +
                "ZT_TODO_ID_seq\n" +
                "ZT_TRIP_ID_seq\n" +
                "ZT_USER_COPY1_ID_seq\n" +
                "ZT_USER_COPY_ID_seq\n" +
                "ZT_USER_ID_seq\n" +
                "ZT_USER_NEW_ID_seq\n" +
                "ZT_USER_PASSWORD_CHANGE_LOG_ID_seq\n" +
                "ZT_USERCONTACT_ID_seq\n" +
                "ZT_USERQUERY_ID_seq\n" +
                "ZT_USERTPL_ID_seq\n" +
                "ZT_WEBHOOK_ID_seq";
        String[] sequenceList = initial.split("\n");
        for (String sequence : sequenceList) {
//            String[] s = sequence.replace("_seq", "").split("%");
//            System.out.println("select setval('" + sequence.replace("%", "_") + "',(select max(" + s[1] + ") from " + s[0] + ")::BIGINT);");
            String s = sequence.replace("_ID_seq", "");
            System.out.println("select setval('" + sequence + "',(select max(ID) from " + s + ")::BIGINT);");
        }
    }
}
