package com.eighttree.bklogs.Warship_Girls_R.core.activity2;

import com.eighttree.bklogs.Warship_Girls_R.core.CmdUtils;
import com.eighttree.bklogs.Warship_Girls_R.core.Constant;
import com.eighttree.bklogs.Warship_Girls_R.core.CoreUtils;
import lombok.extern.slf4j.Slf4j;

/**
 * Ex_10 夜战练级点
 * 无带队要求
 *
 * @author zhangzihang
 * @since 2023-10-08 15:33
 */
@Slf4j
public class Ex_10 {
    public static void begin(boolean checkMaxLevelWarship) throws InterruptedException {
        log.info("出击准备");
        CmdUtils.click(Constant.TAP_CHUJIZHUNBEI);
        //索敌
        boolean suoState = CoreUtils.phaseOne(checkMaxLevelWarship);
        //选择阵型
        log.info("选择阵型 梯形阵");
        if (suoState) {
            //索敌成功
            CmdUtils.click(Constant.TAP_KAISHIZHANDOU);
            CmdUtils.click(Constant.TAP_TIXINGZHEN);
        } else {
            //索敌失败
            CmdUtils.click(Constant.TAP_TIXINGZHEN);
        }
        //战斗
        CoreUtils.phaseTwo(false, null);


        log.info("回港");
        CmdUtils.click(Constant.TAP_FANGQI);
    }
}
