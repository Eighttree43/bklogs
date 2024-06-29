package com.eighttree.bklogs.kingbase.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.eighttree.bklogs.kingbase.entity.TableTestOne;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * TableTestOneDao
 *
 * @author zhangzihang
 * @since 2024-01-02 09:43
 */
@Mapper
public interface TableTestOneDao extends BaseMapper<TableTestOne> {

    void createOne(@Param("tableTestOne") TableTestOne tableTestOne);

    List<TableTestOne> selectList(@Param("tableTestOne") TableTestOne tableTestOne);
}
