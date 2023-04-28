package com.eighttree.bklogs.sudoku.service.impl;

import cn.hutool.core.util.HashUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.eighttree.bklogs.sudoku.dao.SudokuNotesDao;
import com.eighttree.bklogs.sudoku.dto.SudokuCellDTO;
import com.eighttree.bklogs.sudoku.entity.SudokuNotes;
import com.eighttree.bklogs.sudoku.service.SudokuNotesService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * (SudokuNotes)表服务实现类
 *
 * @author Eighttree
 * @since 2023-03-28 11:17:53
 */
@Service
public class SudokuNotesServiceImpl extends ServiceImpl<SudokuNotesDao, SudokuNotes> implements SudokuNotesService {
    @Resource
    SudokuNotesDao sudokuNotesDao;
    @Resource
    SudokuCore sudokuCore;

    @Override
    public String getAnswer(SudokuCellDTO sudokuCellDTO) {
        List<List<Integer>> askSudoku = sudokuCellDTO.toList();
        String hash = String.valueOf(HashUtil.oneByOneHash(askSudoku.toString()));
        SudokuNotes notes = this.selectSudoku(hash);
        if (notes == null) {
            notes = new SudokuNotes();
            notes.setAskSudoku(askSudoku.toString());
            //求解
            List<List<Integer>> answerList = sudokuCore.solve(askSudoku, 3);
            notes.setAnswerSudoku(answerList.toString());
            notes.setHashCode(hash);
            this.sudokuNotesDao.insert(notes);
            return answerList.toString();
        } else {
            return notes.getAnswerSudoku();
        }

    }

    public SudokuNotes selectSudoku(String hashCode) {
        LambdaQueryWrapper<SudokuNotes> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SudokuNotes::getHashCode, hashCode);
        return sudokuNotesDao.selectOne(wrapper);
    }
}

