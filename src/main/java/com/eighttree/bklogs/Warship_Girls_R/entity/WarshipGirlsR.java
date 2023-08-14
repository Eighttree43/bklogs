package com.eighttree.bklogs.Warship_Girls_R.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * WarshipGirlsR
 *
 * @author zhangzihang
 * @since 2023-08-14 14:32
 */
@TableName(value = "warship_girls_r")
@Data
public class WarshipGirlsR {
    /**
     * 主键id
     */
    @TableId(type = IdType.AUTO)
    Long id;
    /**
     * 出征次数
     */
    Integer times;
    /**
     * 平均用时 ms
     */
    Long avgTime;
    /**
     * 地图类型
     */
    String mapType;
    /**
     * 地图名
     */
    String map;
    /**
     * 一次出征的战斗次数
     */
    Integer battleTimes;
    /**
     * 创建时间
     */
    Date createTime;
    /**
     * 修改时间
     */
    Date updateTime;
}
