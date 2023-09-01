package com.eighttree.bklogs.Warship_Girls_R.core.activity1;

import com.eighttree.bklogs.Warship_Girls_R.core.CmdUtils;
import com.eighttree.bklogs.Warship_Girls_R.core.Constant;
import com.eighttree.bklogs.Warship_Girls_R.core.CoreUtils;
import com.eighttree.bklogs.common.exception.CustomException;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * Ex_10 夜战练级点
 * <p>
 * 战列 >= 1
 * <p>
 * 重巡 >= 2
 *
 * @author zhangzihang
 * @since 2023-08-12 15:34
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


        log.info("继续前进");
        CmdUtils.click(Constant.TAP_QIANJIN);
        //索敌
        suoState = CoreUtils.phaseOne(checkMaxLevelWarship);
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
        phaseTwo();
    }

    public static void phaseTwo() throws InterruptedException {
        log.info("开始战斗");
        //执行次数上限
        int maxLimit = 25;
        //执行次数
        int times = 1;
        //判断完成后是否点击屏幕，防止跳过打捞舰船界面失败
        boolean click = false;
        //先休眠
        Thread.sleep(20000);

        while (times <= maxLimit) {
            log.info("第" + times + "判断是否结束战斗");

            List<String> words = CoreUtils.getWords();

            if (CoreUtils.hasStr(words, "战斗结果")) {
                log.info("战斗结算中...");
                for (int i = 0; i < 5; i++) {
                    CmdUtils.click(Constant.TAP_PINGMU);
                }
                click = true;
            }

            if (CoreUtils.hasStr(words, "出击准备")) {
                log.info("战斗完成");
                return;
            }
            if (click) {
                CmdUtils.click(Constant.TAP_PINGMU);
            }
            times += 1;
        }
        throw new CustomException("未正常结束战斗", true);
    }
}
