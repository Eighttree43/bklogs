package com.eighttree.bklogs.Warship_Girls_R.core;

import lombok.extern.slf4j.Slf4j;

/**
 * Level9_1
 * <p>
 * 驱逐 >= 2
 * <p>
 * 最高航速 >= 40
 *
 * @author zhangzihang
 * @since 2023-07-28 17:50
 */
@Slf4j
public class Level9_1 {

    public static void begin(boolean isContinue, boolean checkMaxLevelWarship) throws InterruptedException {
        //索敌
        boolean suoState = CoreUtils.phaseOne(checkMaxLevelWarship);
        //选择阵型
        log.info("选择阵型 单横阵");
        if (suoState) {
            //索敌成功
            CmdUtils.click(Constant.TAP_KAISHIZHANDOU);
            CmdUtils.click(Constant.TAP_DANHENGZHEN);
        } else {
            //索敌失败
            CmdUtils.click(Constant.TAP_DANHENGZHEN);
        }
        //战斗
        CoreUtils.phaseTwo(false, null);

        if (isContinue) {
            log.info("继续前进");
            CmdUtils.click(Constant.TAP_QIANJIN);
            //索敌
            suoState = CoreUtils.phaseOne(checkMaxLevelWarship);
            //选择阵型
            if (suoState) {
                //索敌成功
                CmdUtils.click(Constant.TAP_KAISHIZHANDOU);
                CmdUtils.click(Constant.TAP_DANHENGZHEN);
            } else {
                //索敌失败
                CmdUtils.click(Constant.TAP_DANHENGZHEN);
            }
            //战斗
            CoreUtils.phaseTwo(false, null);
        }

        log.info("撤退回港");
        CmdUtils.click(Constant.TAP_FANGQI);
    }
}
