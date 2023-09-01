package com.eighttree.bklogs.Warship_Girls_R.service;

import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import com.eighttree.bklogs.Warship_Girls_R.core.CoreUtils;
import com.eighttree.bklogs.Warship_Girls_R.core.Level8_5;
import com.eighttree.bklogs.Warship_Girls_R.core.Level9_1;
import com.eighttree.bklogs.Warship_Girls_R.core.activity1.Ex_10;
import com.eighttree.bklogs.Warship_Girls_R.dao.WarshipGirlsRDao;
import com.eighttree.bklogs.Warship_Girls_R.entity.WarshipGirlsR;
import com.eighttree.bklogs.common.exception.CustomException;
import com.eighttree.bklogs.common.exception.WarshipGirlsException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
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
                Ex_10.begin(checkMaxLevelWarship);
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
