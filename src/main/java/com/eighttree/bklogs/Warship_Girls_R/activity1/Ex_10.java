package com.eighttree.bklogs.Warship_Girls_R.activity1;

import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import com.eighttree.bklogs.Warship_Girls_R.CmdUtils;
import com.eighttree.bklogs.Warship_Girls_R.Constant;
import com.eighttree.bklogs.Warship_Girls_R.CoreUtils;
import com.eighttree.bklogs.common.exception.CustomException;
import lombok.extern.slf4j.Slf4j;

import java.util.Date;
import java.util.List;

/**
 * Ex_10 夜战练级点
 * <p>
 * 战列>=1
 * 重巡 >=2
 *
 * @author zhangzihang
 * @since 2023-08-12 15:34
 */
@Slf4j
public class Ex_10 {
    public static void main(String[] args) {
        //战斗次数
        int battleTimes = 0;
        boolean isContinue = true;
        //连接模拟器
        CoreUtils.connection();

        Date beginDate = new Date();

        while (true) {
            battleTimes += 1;
            try {
                log.info("==========开始第" + battleTimes + "次战斗===========");
                log.info("出击准备");
                CmdUtils.click(Constant.TAP_CHUJIZHUNBEI);
                //索敌
                boolean suoState = CoreUtils.phaseOne();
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
                CoreUtils.phaseTwo(false);

                if (isContinue){
                    log.info("继续前进");
                    CmdUtils.click(Constant.TAP_QIANJIN);
                    //索敌
                    suoState = CoreUtils.phaseOne();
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
                }else {
                    log.info("撤退回港");
                    CmdUtils.click(Constant.TAP_FANGQI);
                }

                Date endDate = new Date();
                log.info("平均花费时间---- {} ----秒", DateUtil.between(beginDate, endDate, DateUnit.SECOND) / battleTimes);
            } catch (Exception e) {
                log.error(e.getMessage());
                CoreUtils.warnWithSound();
                break;
            }
        }
    }

    public static void phaseTwo() throws InterruptedException {
        log.info("开始战斗");
        //执行次数上限
        int maxLimit = 25;
        //执行次数
        int times = 1;
        //先休眠
        Thread.sleep(20000);

        while (times <= maxLimit) {
            log.info("第" + times + "判断是否结束战斗");

            List<String> words = CoreUtils.getWords();

            if (CoreUtils.hasStr(words, "点击继续")) {
                log.info("战斗结算中...");
                for (int i = 0; i < 5; i++) {
                    CmdUtils.click(Constant.TAP_PINGMU);
                }
            }

            if (CoreUtils.hasStr(words, "出击准备")) {
                log.info("战斗完成");
                return;
            }

            times += 1;
        }
        throw new CustomException("未正常结束战斗", true);
    }
}
