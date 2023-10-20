package com.eighttree.bklogs.Warship_Girls_R.core;

import cn.hutool.core.io.FileUtil;
import com.eighttree.bklogs.common.exception.CustomException;
import com.eighttree.bklogs.ocr.service.OcrServer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.File;
import java.util.List;

/**
 * CoreUtils
 *
 * @author zhangzihang
 * @since 2023-07-28 15:49
 */
@Slf4j
@Component
public class CoreUtils {
    @Resource
    OcrServer ocrServer;
    private static CoreUtils util;

    @PostConstruct
    public void init() {
        util = this;
        util.ocrServer = this.ocrServer;
    }

    /**
     * 播放告警音
     */
    public static void warnWithSound() {
        File file = FileUtil.file("C:\\Windows\\Media\\Windows Proximity Notification.wav");
        try {
            AudioInputStream in = AudioSystem.getAudioInputStream(file.getAbsoluteFile());
            Clip clip = AudioSystem.getClip();
            clip.open(in);
            clip.start();
            Thread.sleep(clip.getMicrosecondLength() / 1000);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
    }

    /**
     * 截图并获取图片文字
     *
     * @return 文字
     */
    public static List<String> getWords() {
        //截图
        CmdUtils.screenshot(Constant.IMG_PATH);
        return util.ocrServer.recognitionText(FileUtil.file(Constant.IMG_PATH));
    }

    /**
     * 连接模拟器
     */
    public static void connection() {
        CmdUtils.connection(Constant.MUMU_ADDRESS);
    }

    public static boolean hasStr(List<String> list, String str) {
        if (list == null || list.isEmpty()) {
            return true;
        }
        for (String s : list) {
            if (s.contains(str)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 阶段一：索敌阶段
     *
     * @return 索敌状态值
     */
    public static boolean phaseOne(boolean checkMaxLevelWarship) {
        log.info("开始索敌");
        //执行次数上限
        int maxLimit = 10;
        //执行次数
        int times = 1;
        while (times <= maxLimit) {
            log.info("第" + times + "次判断是否结束索敌");
            List<String> words = getWords();

            if (hasStr(words, "大破")) {
                throw new CustomException("发现大破船只", true);
            }

            if (hasStr(words, "舰队遭受严重损害")) {
                throw new CustomException("旗舰大破", true);
            }

            if (checkMaxLevelWarship) {
                //极易误判
                if (hasStr(words, "LV.110") || hasStr(words, "Lv.110") || hasStr(words, "Ly.110")) {
                    log.info("发现满级战舰");
                    throw new CustomException("发现满级战舰", true);
                }
            }

            if (hasStr(words, "开始出征")) {
                CmdUtils.click(Constant.TAP_KAISHICHUZHENG);
            }

            if (hasStr(words, "出征准备")) {
                CmdUtils.click(Constant.TAP_CHUJIZHUNBEI);
            }

            if (hasStr(words, "开始战斗")) {
                log.info("索敌成功");
                return true;
            }

            if (hasStr(words, "选择阵型")) {
                log.info("索敌失败");
                return false;
            }

            if (hasStr(words, "舰船选择")) {
                throw new CustomException("异常索敌", true);
            }

            //适配8-2
            if (hasStr(words, "瞄准")) {
                log.info("选择技能");
                CmdUtils.click(Constant.TAP_MIAOZHUN);
            }

            CmdUtils.click(Constant.TAP_PINGMU);
            times += 1;
        }
        throw new CustomException("异常索敌", true);
    }

    /**
     * 阶段二：战斗阶段
     *
     * @param isContinue 是否夜战
     */
    public static void phaseTwo(boolean isContinue, Integer fightTime) throws InterruptedException {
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
            List<String> words = getWords();

            if (hasStr(words, "追击")) {
                log.info("白天战斗结束");
                if (isContinue) {
                    log.info("进入夜战");
                    CmdUtils.click(Constant.TAP_QIANJIN);
                    Thread.sleep(10000);
                } else {
                    log.info("放弃夜战");
                    CmdUtils.click(Constant.TAP_FANGQI);
                }
                continue;
            }

            if (hasStr(words, "战斗结果")) {
                log.info("战斗结算中...");
                for (int i = 0; i < 6; i++) {
                    CmdUtils.click(Constant.TAP_PINGMU);
                }
                click = true;
            }

            if (hasStr(words, "回港")) {
                log.info("战斗完成");
                //检查是否有大破船只
                if (hasStr(words, "大破")) {
                    throw new CustomException("发现大破船只", true);
                }
                return;
            }
            if (click) {
                CmdUtils.click(Constant.TAP_PINGMU);
            }

            times += 1;
            Thread.sleep(2000);
        }
        throw new CustomException("未正常结束战斗", true);
    }
}
