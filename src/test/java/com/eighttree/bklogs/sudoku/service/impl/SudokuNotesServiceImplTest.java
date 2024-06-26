package com.eighttree.bklogs.sudoku.service.impl;

import com.eighttree.bklogs.sudoku.entity.SudokuNotes;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

/**
 * SudokuNotesServiceImplTest
 *
 * @author zhangzihang
 * @since 2024-06-12 11:15
 */
@SpringBootTest
public class SudokuNotesServiceImplTest {
    @Resource
    private SudokuNotesServiceImpl sudokuNotesService;

    @Test
    public void test() {
        SudokuNotes s = sudokuNotesService.selectSudoku("1");
        System.out.println("=======================================================================");
        System.out.println(s);
        System.out.println("=======================================================================");
    }
}
