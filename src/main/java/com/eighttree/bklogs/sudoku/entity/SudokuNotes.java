package com.eighttree.bklogs.sudoku.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * (SudokuNotes)表实体类
 *
 * @author Eighttree
 * @since 2023-03-28 11:17:52
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class SudokuNotes extends Model<SudokuNotes> {
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 哈希值
     */
    private String hashCode;
    /**
     * 原数独
     */
    private String askSudoku;
    /**
     * 结果数独
     */
    private String answerSudoku;

    /**
     * 获取主键值
     *
     * @return 主键值
     */
    @Override
    public Serializable pkVal() {
        return this.id;
    }
}

