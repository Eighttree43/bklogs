package com.eighttree.bklogs.Warship_Girls_R.service;

import java.util.Map;

/**
 * WarshipGirlsRService
 *
 * @author zhangzihang
 * @since 2023-08-14 14:41
 */
public interface WarshipGirlsRService {
    /**
     * 终止执行
     * 非立即停止，需等待执行当前的出征
     */
    void stop();

    /**
     * 出征
     *
     * @param type                 地图
     * @param isContinue           是否二战
     * @param checkMaxLevelWarship 是否检测满级战舰
     */
    void begin(String type, boolean isContinue, boolean checkMaxLevelWarship);

    /**
     * 数据分析
     *
     * @return 数据分析
     */
    Map<String, Object> dataAnalysis();
}
