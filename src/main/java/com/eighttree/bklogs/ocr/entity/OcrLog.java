package com.eighttree.bklogs.ocr.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;

/**
 * OcrLog
 *
 * @author zhangzihang
 * @since 2023-08-30 16:34
 */
@Data
public class OcrLog {
    /**
     * 主键id
     */
    @TableId(type = IdType.AUTO)
    Long id;
    /**
     * 识别时间/毫秒
     */
    Long time;

    /**
     * 识别文字
     */
    String words;

    /**
     * 创建时间
     */
    Date createTime;

    /**
     * 创建人
     */
    Long createUser;
    /**
     * 修改时间
     */
    Date updateTime;
}
