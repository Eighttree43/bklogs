package com.eighttree.bklogs.kingbase.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;

/**
 * table_test_one
 *
 * @author zhangzihang
 * @since 2024-01-02 09:40
 */
@Data
public class TableTestOne {

    @TableId(type = IdType.AUTO)
    Long id;
    String name;
    Date createTime;
    Date updateTime;
    Integer age;
    Date start;
    String type;
    Double score;
}
