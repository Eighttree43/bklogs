package com.eighttree.bklogs.sudoku.dto;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * sudokuCellDto 类
 *
 * @author Eighttree
 * @since 2023/3/28 11:21
 */
@Data
public class SudokuCellDTO {
    private List<Integer> one;
    private List<Integer> two;
    private List<Integer> three;
    private List<Integer> four;
    private List<Integer> five;
    private List<Integer> six;
    private List<Integer> seven;
    private List<Integer> eight;
    private List<Integer> nine;

    public List<List<Integer>> toList() {
        List<List<Integer>> list = new ArrayList<>(9);
        list.add(one);
        list.add(two);
        list.add(three);
        list.add(four);
        list.add(five);
        list.add(six);
        list.add(seven);
        list.add(eight);
        list.add(nine);
        return list;
    }

    public String toString() {
        return this.toList().toString();
    }
}
