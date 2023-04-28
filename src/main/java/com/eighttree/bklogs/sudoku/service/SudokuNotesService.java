package com.eighttree.bklogs.sudoku.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.eighttree.bklogs.sudoku.dto.SudokuCellDTO;
import com.eighttree.bklogs.sudoku.entity.SudokuNotes;

/**
 * (SudokuNotes)表服务接口
 *
 * @author Eighttree
 * @since 2023-03-28 11:17:53
 */
public interface SudokuNotesService extends IService<SudokuNotes> {
    /**
     * 解数独
     *
     * @param sudokuCellDTO 数独
     * @return 解
     */
    String getAnswer(SudokuCellDTO sudokuCellDTO);
}

