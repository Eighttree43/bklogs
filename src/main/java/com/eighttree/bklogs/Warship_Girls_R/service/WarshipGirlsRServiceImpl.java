package com.eighttree.bklogs.Warship_Girls_R.service;

import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.eighttree.bklogs.Warship_Girls_R.core.CoreUtils;
import com.eighttree.bklogs.Warship_Girls_R.core.Level8_5;
import com.eighttree.bklogs.Warship_Girls_R.core.Level9_1;
import com.eighttree.bklogs.Warship_Girls_R.dao.WarshipGirlsRDao;
import com.eighttree.bklogs.Warship_Girls_R.entity.WarshipGirlsR;
import com.eighttree.bklogs.common.exception.CustomException;
import com.eighttree.bklogs.common.exception.WarshipGirlsException;
import com.eighttree.bklogs.ocr.dao.OcrLogDao;
import com.eighttree.bklogs.ocr.entity.OcrLog;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * WarshipGirlsRServiceImpl
 *
 * @author zhangzihang
 * @since 2023-08-14 14:41
 */
@Slf4j
@Service
public class WarshipGirlsRServiceImpl implements WarshipGirlsRService {
    /**
     * 线程运行标识
     */
    private boolean threadRun;

    @Resource
    WarshipGirlsRDao warshipGirlsDao;
    @Resource
    OcrLogDao ocrLogDao;

    @Override
    public void stop() {
        this.threadRun = false;
    }

    @Async("pool1")
    @Override
    public void begin(String type, boolean isContinue, boolean checkMaxLevelWarship) {
        try {
            if (this.threadRun) {
                throw new WarshipGirlsException("正在出征中，不可重复出征！");
            }
            this.threadRun = true;
            if (Objects.equals(type, "level91")) {
                this.level91(isContinue, checkMaxLevelWarship);
            } else if (Objects.equals(type, "activity1Ex10")) {
                this.activity1Ex10(checkMaxLevelWarship);
            } else if (Objects.equals(type, "level85")) {
                this.level85(isContinue, checkMaxLevelWarship);
            } else if (Objects.equals(type, "activity2Ex10")) {
                this.activity2Ex10(checkMaxLevelWarship);
            } else {
                throw new CustomException("地图未识别", false);
            }
        } catch (WarshipGirlsException e) {
            log.error(e.getMessage(), e);
        } catch (Exception e) {
            this.threadRun = false;
            log.error(e.getMessage(), e);
        }
    }

    @Override
    public Map<String, Object> dataAnalysis() {
        Map<String, Object> result = new HashMap<>();

        List<OcrLog> ocrLogs = this.ocrLogDao.selectList(new LambdaQueryWrapper<>());
        if (!ocrLogs.isEmpty()) {
            Map<Character, Integer> charCount = new HashMap<>();
            for (OcrLog ocrLog : ocrLogs) {
                String words = ocrLog.getWords();
                char[] chars = words.toCharArray();
                for (char c : chars) {
                    if (isChinese(c)) {
                        if (charCount.containsKey(c)) {
                            charCount.put(c, charCount.get(c) + 1);
                        } else {
                            charCount.put(c, 1);
                        }
                    }
                }
            }
            Iterator<Map.Entry<Character, Integer>> i = charCount.entrySet().iterator();
            class CharCount {
                public final Character c;
                public final Integer i;

                public CharCount(Character c, Integer i) {
                    this.c = c;
                    this.i = i;
                }
            }
            List<CharCount> list = new ArrayList<>();
            while (i.hasNext()) {
                Map.Entry<Character, Integer> entry = i.next();
                CharCount c = new CharCount(entry.getKey(), entry.getValue());
                list.add(c);
            }
            list.sort((o1, o2) -> o2.i.compareTo(o1.i));
            result.put("字符统计", list);
        }
        return result;
    }

    private boolean isChinese(char c) {
        Character.UnicodeBlock ub = Character.UnicodeBlock.of(c);
        return ub == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS
                || ub == Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS
                || ub == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A
                || ub == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_B;
    }

    public void level91(boolean isContinue, boolean checkMaxLevelWarship) {
        //战斗次数
        int battleTimes = 0;
        //连接模拟器
        CoreUtils.connection();
        Date beginDate = new Date();
        WarshipGirlsR r = new WarshipGirlsR();
        r.setTimes(battleTimes);
        if (isContinue) {
            r.setBattleTimes(2);
        } else {
            r.setBattleTimes(1);
        }
        r.setMapType("主线地图");
        r.setMap("9-1-b");
        r.setCreateTime(beginDate);
        r.setUpdateTime(beginDate);
        this.warshipGirlsDao.insert(r);

        while (threadRun) {
            battleTimes += 1;
            log.info("==========开始第" + battleTimes + "次战斗===========");
            try {
                Level9_1.begin(isContinue, checkMaxLevelWarship);
            } catch (Exception e) {
                log.error(e.getMessage(), e);
                CoreUtils.warnWithSound();
                throw new CustomException(e.getMessage(), false);
            }
            this.updateHandle(battleTimes, beginDate, r);
        }
        log.info("==========出征结束===========");
    }

    public void level85(boolean isContinue, boolean checkMaxLevelWarship) {
        //战斗次数
        int battleTimes = 0;
        //连接模拟器
        CoreUtils.connection();
        Date beginDate = new Date();
        WarshipGirlsR r = new WarshipGirlsR();
        r.setTimes(battleTimes);
        if (isContinue) {
            r.setBattleTimes(2);
        } else {
            r.setBattleTimes(1);
        }
        r.setMapType("主线地图");
        r.setMap("8-5-a");
        r.setCreateTime(beginDate);
        r.setUpdateTime(beginDate);
        this.warshipGirlsDao.insert(r);

        while (threadRun) {
            battleTimes += 1;
            log.info("==========开始第" + battleTimes + "次战斗===========");
            try {
                Level8_5.begin(isContinue, checkMaxLevelWarship);
            } catch (Exception e) {
                log.error(e.getMessage(), e);
                CoreUtils.warnWithSound();
                throw new CustomException(e.getMessage(), false);
            }
            this.updateHandle(battleTimes, beginDate, r);
        }
        log.info("==========出征结束===========");
    }

    public void activity1Ex10(boolean checkMaxLevelWarship) {
        this.threadRun = true;
        //战斗次数
        int battleTimes = 0;
        //连接模拟器
        CoreUtils.connection();
        Date beginDate = new Date();
        WarshipGirlsR r = new WarshipGirlsR();
        r.setTimes(battleTimes);
        r.setBattleTimes(2);
        r.setMapType("卓越行动");
        r.setMap("Ex-10");
        r.setCreateTime(beginDate);
        r.setUpdateTime(beginDate);
        this.warshipGirlsDao.insert(r);

        while (threadRun) {
            battleTimes += 1;
            log.info("==========开始第" + battleTimes + "次战斗===========");
            try {
                com.eighttree.bklogs.Warship_Girls_R.core.activity1.Ex_10.begin(checkMaxLevelWarship);
            } catch (Exception e) {
                log.error(e.getMessage(), e);
                CoreUtils.warnWithSound();
                throw new CustomException(e.getMessage(), false);
            }
            this.updateHandle(battleTimes, beginDate, r);
        }
        log.info("==========出征结束===========");
    }

    public void activity2Ex10(boolean checkMaxLevelWarship) {
        this.threadRun = true;
        //战斗次数
        int battleTimes = 0;
        //连接模拟器
        CoreUtils.connection();
        Date beginDate = new Date();
        WarshipGirlsR r = new WarshipGirlsR();
        r.setTimes(battleTimes);
        r.setBattleTimes(1);
        r.setMapType("进取行动");
        r.setMap("Ex-10");
        r.setCreateTime(beginDate);
        r.setUpdateTime(beginDate);
        this.warshipGirlsDao.insert(r);

        while (threadRun) {
            battleTimes += 1;
            log.info("==========开始第" + battleTimes + "次战斗===========");
            try {
                com.eighttree.bklogs.Warship_Girls_R.core.activity2.Ex_10.begin(checkMaxLevelWarship);
            } catch (Exception e) {
                log.error(e.getMessage(), e);
                CoreUtils.warnWithSound();
                throw new CustomException(e.getMessage(), false);
            }
            this.updateHandle(battleTimes, beginDate, r);
        }
        log.info("==========出征结束===========");
    }

    private void updateHandle(int battleTimes, Date beginDate, WarshipGirlsR r) {
        Date endDate = new Date();
        long ms = DateUtil.between(beginDate, endDate, DateUnit.MS) / battleTimes;
        log.info("平均花费时间---- {} ----秒", ms / 1000);
        r.setTimes(battleTimes);
        r.setUpdateTime(endDate);
        r.setAvgTime(ms);
        this.warshipGirlsDao.updateById(r);
    }
}
