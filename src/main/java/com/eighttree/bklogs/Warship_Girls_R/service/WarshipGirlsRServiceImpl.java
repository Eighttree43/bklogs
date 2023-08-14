package com.eighttree.bklogs.Warship_Girls_R.service;

import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import com.eighttree.bklogs.Warship_Girls_R.core.CoreUtils;
import com.eighttree.bklogs.Warship_Girls_R.core.Level9_1;
import com.eighttree.bklogs.Warship_Girls_R.core.activity1.Ex_10;
import com.eighttree.bklogs.Warship_Girls_R.dao.WarshipGirlsRDao;
import com.eighttree.bklogs.Warship_Girls_R.entity.WarshipGirlsR;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;

/**
 * WarshipGirlsRServiceImpl
 *
 * @author zhangzihang
 * @since 2023-08-14 14:41
 */
@Slf4j
@Service
public class WarshipGirlsRServiceImpl implements WarshipGirlsRService {
    @Resource
    WarshipGirlsRDao warshipGirlsRDao;

    @Override
    public void level91(boolean isContinue) {
        //战斗次数
        int battleTimes = 0;
        //连接模拟器
        CoreUtils.connection();
        Date beginDate = new Date();
        WarshipGirlsR warshipGirlsR = new WarshipGirlsR();
        warshipGirlsR.setTimes(battleTimes);

        if (isContinue) {
            warshipGirlsR.setBattleTimes(2);
        } else {
            warshipGirlsR.setBattleTimes(1);
        }
        warshipGirlsR.setMapType("主线地图");
        warshipGirlsR.setMap("9-1");
        warshipGirlsR.setCreateTime(beginDate);
        warshipGirlsR.setUpdateTime(beginDate);
        this.warshipGirlsRDao.insert(warshipGirlsR);

        while (true) {
            battleTimes += 1;
            log.info("==========开始第" + battleTimes + "次战斗===========");
            try {
                Level9_1.begin(isContinue);
            } catch (Exception e) {
                log.error(e.getMessage(), e);
                CoreUtils.warnWithSound();
                break;
            }
            Date endDate = new Date();
            long ms = DateUtil.between(beginDate, endDate, DateUnit.MS) / battleTimes;
            log.info("平均花费时间---- {} ----秒", ms / 1000);
            warshipGirlsR.setTimes(battleTimes);
            warshipGirlsR.setUpdateTime(endDate);
            warshipGirlsR.setAvgTime(ms);
            this.warshipGirlsRDao.updateById(warshipGirlsR);
        }

    }

    @Override
    public void activity1Ex10() {
        //战斗次数
        int battleTimes = 0;
        //连接模拟器
        CoreUtils.connection();
        Date beginDate = new Date();
        WarshipGirlsR warshipGirlsR = new WarshipGirlsR();
        warshipGirlsR.setTimes(battleTimes);
        warshipGirlsR.setBattleTimes(2);
        warshipGirlsR.setMapType("卓越行动");
        warshipGirlsR.setMap("Ex-10");
        warshipGirlsR.setCreateTime(beginDate);
        warshipGirlsR.setUpdateTime(beginDate);
        this.warshipGirlsRDao.insert(warshipGirlsR);

        while (true) {
            battleTimes += 1;
            log.info("==========开始第" + battleTimes + "次战斗===========");
            try {
                Ex_10.begin();
            } catch (Exception e) {
                log.error(e.getMessage(), e);
                CoreUtils.warnWithSound();
                break;
            }
            Date endDate = new Date();
            long ms = DateUtil.between(beginDate, endDate, DateUnit.MS) / battleTimes;
            log.info("平均花费时间---- {} ----秒", ms / 1000);
            warshipGirlsR.setTimes(battleTimes);
            warshipGirlsR.setUpdateTime(endDate);
            warshipGirlsR.setAvgTime(ms);
            this.warshipGirlsRDao.updateById(warshipGirlsR);
        }

    }
}
