package com.eighttree.bklogs.sudoku.service.impl;

import com.eighttree.bklogs.common.exception.CustomException;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * SudokuCore 类
 *
 * @author Eighttree
 * @since 2023/3/28 11:20
 */
public class SudokuCore {

    private static List<List<Integer>> cell;

    private static Map<Integer, List<Integer>> blockCells;
    private static int BLOCK_CELL_SIZE;
    private static boolean finished;

    public static List<List<Integer>> solve(List<List<Integer>> solutionCell, int size) {
        //初始化数据
        blockCells = new HashMap<>(9);
        finished = false;
        cell = solutionCell;
        BLOCK_CELL_SIZE = size;
        //提取区块值
        blockCell();
        //检查题目是否符合规则
        check();
        //解数独
        coreMethods(0, 0);
        return cell;
    }

    private static void coreMethods(int row, int col) {
        if (cell.get(row).get(col) == null || cell.get(row).get(col) == 0) {
            for (int i = 1; ; i++) {
                if (i == 10) {
                    return;
                }
                boolean temp = valueSatisfy(row, col, i);
                if (temp) {
                    blockCells.get(getBlockIndexes(row, col)).add(i);
                    cell.get(row).set(col, i);
                    next(row, col);
                }
                if (finished) {
                    break;
                }
                if (temp) {
                    blockCells.get(getBlockIndexes(row, col)).remove(blockCells.get(getBlockIndexes(row, col)).size() - 1);
                    cell.get(row).set(col, 0);
                }
            }
        } else {
            next(row, col);
        }
    }

    private static void next(int row, int col) {
        if (row == cell.size() - 1 && col == cell.size() - 1) {
            finished = true;
            return;
        }
        if (col < cell.size() - 1) {
            coreMethods(row, col + 1);
        } else {
            coreMethods(row + 1, 0);
        }
    }

    private static boolean valueSatisfy(int row, int col, int val) {
        //判断区块
        if (!blockCells.get(getBlockIndexes(row, col)).isEmpty() && blockCells.get(getBlockIndexes(row, col)).contains(val)) {
            return false;
        }
        //判断行
        for (int i = 0; i < cell.size(); i++) {
            if (cell.get(row).get(i) == val && i != col) {
                return false;
            }
        }
        //判断列
        for (int i = 0; i < cell.size(); i++) {
            if (cell.get(i).get(col) == val && i != row) {
                return false;
            }
        }
        return true;
    }

    /**
     * 指定一个位置，获取其所属的区块
     *
     * @param row 行
     * @param col 列
     * @return 区块位置
     */
    public static int getBlockIndexes(int row, int col) {
        return row / BLOCK_CELL_SIZE * BLOCK_CELL_SIZE + col / BLOCK_CELL_SIZE + 1;
    }

    private static void blockCell() {
        //初始化区块
        for (int i = 1; i <= cell.size(); i++) {
            List<Integer> list = new ArrayList<>();
            blockCells.put(i, list);
        }

        for (int i = 0; i < cell.size(); i++) {
            for (int j = 0; j < cell.size(); j++) {
                Integer value = cell.get(i).get(j);
                int index = getBlockIndexes(i, j);
                if (isNotEmpty(value)) {
                    CustomException.throwBy(!valueSatisfy(i, j, value) || value > 9 || value < 1, "题目中存在不符合规则的数字");
                    blockCells.get(index).add(value);
                }
            }
        }
    }

    private static void check() {
        CustomException.throwBy(cell.size() != 9, "暂不支持非9格的数独");
        for (int i = 0; i < cell.size(); i++) {
            CustomException.throwBy(cell.get(i).size() != cell.size(), "请输入标准数独");
        }
    }

    private static boolean isEmpty(Integer value) {
        return value == null || value == 0;
    }

    private static boolean isNotEmpty(Integer value) {
        return !isEmpty(value);
    }

    public static void main(String[] args) {
        System.out.println("=====================================================================");
        List<List<Integer>> list = new ArrayList<>();
        list.add(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9));
        list.add(Arrays.asList(0, 0, 0, 0, 0, 0, 0, 0, 0));
        list.add(Arrays.asList(0, 0, 0, 0, 0, 0, 0, 0, 0));
        list.add(Arrays.asList(0, 0, 0, 0, 0, 0, 0, 0, 0));
        list.add(Arrays.asList(0, 0, 0, 0, 0, 0, 0, 0, 0));
        list.add(Arrays.asList(0, 0, 0, 0, 0, 0, 0, 0, 0));
        list.add(Arrays.asList(0, 0, 0, 0, 0, 0, 0, 0, 0));
        list.add(Arrays.asList(0, 0, 0, 0, 0, 0, 0, 0, 0));
        list.add(Arrays.asList(0, 0, 0, 0, 0, 0, 0, 0, 0));

//        SudokuCore.solve(list, 3);
        BLOCK_CELL_SIZE = 3;
        System.out.println(getBlockIndexes(8, 8));
        System.out.println("=====================================================================");
    }
}
