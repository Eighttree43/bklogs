package com.eighttree.bklogs.sudoku.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.eighttree.bklogs.sudoku.entity.SudokuNotes;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * (SudokuNotes)表数据库访问层
 *
 * @author Eighttree
 * @since 2023-03-28 11:17:52
 */
@Mapper
public interface SudokuNotesDao extends BaseMapper<SudokuNotes> {

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<SudokuNotes> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<SudokuNotes> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<SudokuNotes> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<SudokuNotes> entities);

}

