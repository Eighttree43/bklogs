package com.eighttree.bklogs.dome;

import lombok.Data;

import java.util.Date;

/**
 * WrAlarmDTO
 *
 * @author zhangzihang
 * @since 2024-11-04 16:32
 */
@Data
public class WrAlarmDTO {
    /**
     * 此次预警唯一标识
     */
    private String id;
    /**
     * 此次预警设备唯一标识
     */
    private String camera_id;
    /**
     * 此次预警设备名称
     */
    private String camera_name;
    /**
     * 此次预警类型
     */
    private String type;
    /**
     * 此次预警时间
     */
    private Date time;

    private Integer status;
}
