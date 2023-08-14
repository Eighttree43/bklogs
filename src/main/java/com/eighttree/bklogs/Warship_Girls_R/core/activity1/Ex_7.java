package com.eighttree.bklogs.Warship_Girls_R.core.activity1;

import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import com.eighttree.bklogs.Warship_Girls_R.core.CmdUtils;
import com.eighttree.bklogs.Warship_Girls_R.core.Constant;
import com.eighttree.bklogs.Warship_Girls_R.core.CoreUtils;
import com.eighttree.bklogs.common.exception.CustomException;
import lombok.extern.slf4j.Slf4j;

import java.util.Date;
import java.util.List;

/**
 * Ex_7 刷情报点专用
 *
 * @author zhangzihang
 * @since 2023-08-12 13:19
 */
@Slf4j
public class Ex_7 {
    public static void main(String[] args) {
        //战斗次数
        int battleTimes = 0;
        //连接模拟器
        CoreUtils.connection();

        Date beginDate = new Date();

        while (true) {
            battleTimes += 1;
            try {
                log.info("==========开始第" + battleTimes + "次战斗===========");
                log.info("出击准备");
                Thread.sleep(1000);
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


                log.info("继续前进");
                CmdUtils.click(Constant.TAP_QIANJIN);
                //寻找情报点
                check();
                log.info("情报点选择完成");

                Date endDate = new Date();
                log.info("平均花费时间---- {} ----秒", DateUtil.between(beginDate, endDate, DateUnit.SECOND) / battleTimes);
            } catch (Exception e) {
                log.error(e.getMessage());
                CoreUtils.warnWithSound();
                break;
            }
        }
    }

    private static void check() {
        log.info("开始寻找情报点");
        //执行次数上限
        int maxLimit = 10;
        //执行次数
        int times = 1;
        while (times <= maxLimit) {
            log.info("第" + times + "次判断是否找到情报点");
            List<String> words = CoreUtils.getWords();

            if (CoreUtils.hasStr(words, "大破")) {
                throw new CustomException("发现大破船只", true);
            }

            if (CoreUtils.hasStr(words, "情报")) {
                log.info("发现情报点");
                CmdUtils.click("957 503");
                return;
            }
            CmdUtils.click(Constant.TAP_PINGMU);
            times += 1;
        }
        throw new CustomException("寻找情报点异常", true);
    }
}
