package com.eighttree.bklogs.Warship_Girls_R.service;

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
     * 主线 9-1
     *
     * @param isContinue 是否二战
     */
    void level91(boolean isContinue);

    /**
     * 卓越行动 Ex-10
     */
    void activity1Ex10();
}
