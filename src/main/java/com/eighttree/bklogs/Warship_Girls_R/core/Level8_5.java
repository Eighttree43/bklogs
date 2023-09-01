package com.eighttree.bklogs.Warship_Girls_R.core;

import com.eighttree.bklogs.common.exception.CustomException;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

import static com.eighttree.bklogs.Warship_Girls_R.core.CoreUtils.hasStr;

/**
 * Level8_5
 * <p>
 * 舰队平均航速 <= 27节
 * <p>
 * 舰队最低航速 <= 21节
 *
 * @author zhangzihang
 * @since 2023-07-28 17:50
 */
@Slf4j
public class Level8_5 {

    public static void begin(boolean isContinue, boolean checkMaxLevelWarship) throws InterruptedException {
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
        CoreUtils.phaseTwo(false, 15000);

        if (isContinue) {
            log.info("继续前进");
            CmdUtils.click(Constant.TAP_QIANJIN);
            //索敌
            suoState = CoreUtils.phaseOne(checkMaxLevelWarship);
            //选择阵型
            if (suoState) {
                //索敌成功
                CmdUtils.click(Constant.TAP_KAISHIZHANDOU);
                CmdUtils.click(Constant.TAP_TIXINGZHEN);
            } else {
                //索敌失败
                CmdUtils.click(Constant.TAP_TIXINGZHEN);
            }
            //战斗
            phaseTwo(null);
        }
    }

    /**
     * 阶段二：战斗阶段(直接到达关底)
     *
     * @param fightTime 战斗持续时间
     */
    public static void phaseTwo(Integer fightTime) throws InterruptedException {
        log.info("开始战斗");
        //执行次数上限
        int maxLimit = 25;
        //执行次数
        int times = 1;
        //判断完成后是否点击屏幕，防止跳过打捞舰船界面失败
        boolean click = false;
        //先休眠
        if (fightTime == null) {
            fightTime = 20000;
        }
        Thread.sleep(fightTime);

        while (times <= maxLimit) {
            log.info("第" + times + "判断是否结束战斗");

            List<String> words = CoreUtils.getWords();

            if (hasStr(words, "战斗结果")) {
                log.info("战斗结算中...");
                for (int i = 0; i < 5; i++) {
                    CmdUtils.click(Constant.TAP_PINGMU);
                }
                click = true;
            }

            if (hasStr(words, "开始出征")) {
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
