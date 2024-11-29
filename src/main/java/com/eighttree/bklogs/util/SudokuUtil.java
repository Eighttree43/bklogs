package com.eighttree.bklogs.util;

import com.eighttree.bklogs.ocr.core.Tess4jOcr;
import com.eighttree.bklogs.sudoku.service.impl.SudokuCore;

import java.awt.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Sudoku
 *
 * @author zhangzihang
 * @since 2024-11-27 14:39
 */
public class SudokuUtil {
    public static void main(String[] args) throws Exception {
        two("C:\\Users\\43126\\Downloads\\Screenshot-小米15 pro-20241129160819.png");
    }

    public static void two(String imgPath) throws Exception {
        Date start = new Date();
        List<List<Integer>> sudoku = getSudokuFromFlyTalk(imgPath);
        List<List<Integer>> answerList = solveSudoku(sudoku);
        print(sudoku, answerList);
        Date end = new Date();
        System.out.println("耗时：" + (end.getTime() - start.getTime()) + "ms");
    }

    public static void one() {
        Date start = new Date();
        Integer[][] sudoku1 = {
                {0, 6, 0, 9, 7, 0, 0, 0, 8},
                {3, 4, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 9, 8, 0, 0, 0, 0, 0},
                {0, 0, 0, 5, 0, 3, 4, 0, 0},
                {0, 0, 0, 0, 6, 0, 0, 5, 0},
                {0, 0, 6, 0, 1, 0, 2, 0, 9},
                {0, 7, 4, 3, 9, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 9, 0},
                {0, 9, 0, 7, 0, 5, 0, 2, 0}
        };
        List<List<Integer>> sudoku = ArrayUtil.toList(sudoku1);
        List<List<Integer>> answerList = solveSudoku(sudoku);
        print(sudoku, answerList);
        Date end = new Date();
        System.out.println("耗时：" + (end.getTime() - start.getTime()) + "ms");
    }

    public static void print(List<List<Integer>> sudoku, List<List<Integer>> answerList) {
        System.out.println("------------------------");
        for (int i = 0; i < answerList.size(); i++) {
            for (int j = 0; j < answerList.get(i).size(); j++) {
                if (j % 3 == 0) {
                    System.out.print("| ");
                }
                if (sudoku.get(i).get(j) == 0) {
                    System.out.print("\033[32;1m" + answerList.get(i).get(j) + "\033[0m ");
                } else {
                    System.out.print(answerList.get(i).get(j) + " ");
                }
            }
            System.out.print("|");
            System.out.println();
            if (i % 3 == 2) {
                System.out.println("-------------------------");
            }
        }
    }

    /**
     * 全民数独
     */
    public static List<List<Integer>> getSudokuFromFlyTalk(String imgPath) throws Exception {
        int x = 55;
        int y = 325;
        int width = 145;
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            List<Integer> temp = new ArrayList<>();
            for (int j = 0; j < 9; j++) {
                if (j != 0 && j % 3 == 0) {
                    x = x + 10;
                }
                Rectangle rectangle = new Rectangle(x + (width * j), y + (width * i), 145, 145);
                String word = Tess4jOcr.getWords(imgPath, rectangle);
                if (word == null || word.isEmpty()) {
                    temp.add(0);
                } else {
                    word = word.replace("\n", "");
                    if ("h".equals(word) || "hb".equals(word) || "b".equals(word)) {
                        temp.add(5);
                    } else if ("Q".equals(word)) {
                        temp.add(9);
                    } else {
                        try {
                            temp.add(Integer.parseInt(word));
                        } catch (NumberFormatException e) {
                            temp.add(0);
                        }
                    }
                }
            }
            x = 55;
            if (i % 3 == 2) {
                y = y + 10;
            }
            res.add(temp);
        }
        return res;
    }

    public static List<List<Integer>> solveSudoku(List<List<Integer>> sudoku) {
        SudokuCore sudokuCore = new SudokuCore();
        return sudokuCore.solve(sudoku, 3);

    }
}
