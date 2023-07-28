package com.eighttree.bklogs.Warship_Girls_R;

import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import lombok.extern.slf4j.Slf4j;

import java.util.Date;

/**
 * Level9_1
 *
 * @author zhangzihang
 * @since 2023-07-28 17:50
 */
@Slf4j
public class Level9_1 {

    public static void main(String[] args) {
        //战斗次数
        int battleTimes = 0;
        //是否追击
        boolean isContinue = false;

        //连接模拟器
        CoreUtils.connection();

        Date beginDate = new Date();

        while (true) {
            battleTimes += 1;
            try {
                log.info("==========开始第" + battleTimes + "次战斗===========");
                //索敌
                boolean suoState = CoreUtils.phaseOne();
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
                CoreUtils.phaseTwo(false);

                if (isContinue) {
                    log.info("继续前进");
                    CmdUtils.click(Constant.TAP_QIANJIN);
                    //索敌
                    suoState = CoreUtils.phaseOne();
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
                    CoreUtils.phaseTwo(false);
                }

                log.info("撤退回港");
                CmdUtils.click(Constant.TAP_FANGQI);

                Date endDate = new Date();

                log.info("平均花费时间---- {} ----秒", DateUtil.between(beginDate, endDate, DateUnit.SECOND) / battleTimes);
            } catch (Exception e) {
                log.error(e.getMessage());
                CoreUtils.warnWithSound();
                break;
            }
        }
    }
}
