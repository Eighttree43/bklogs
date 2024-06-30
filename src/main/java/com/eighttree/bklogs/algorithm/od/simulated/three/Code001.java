package com.eighttree.bklogs.algorithm.od.simulated.three;

import java.util.HashSet;
import java.util.Set;

/**
 * 'O' 用 'X' 填充
 *
 * @author zhangzihang
 * @since 2024-06-30 22:33
 */
public class Code001 {
    private Set<String> set = new HashSet<>();

    public static void main(String[] args) {
        char[][] board = {
                {'X', 'X', 'X', 'X'},
                {'X', 'O', 'O', 'X'},
                {'X', 'X', 'O', 'X'},
                {'X', 'O', 'X', 'X'}
        };
        Code001 code001 = new Code001();
        for (int i = 0; i < board[0].length; i++) {
            if ('O' == board[0][i]) {
                code001.aaa(board, i, 0);
            }
        }
        for (int i = 0; i < board.length; i++) {
            if ('O' == board[i][0]) {
                code001.aaa(board, 0, i);
            }
        }
        for (int i = 0; i < board[0].length; i++) {
            if ('O' == board[board.length - 1][i]) {
                code001.aaa(board, i, board.length - 1);
            }
        }
        for (int i = 0; i < board.length; i++) {
            if ('O' == board[i][board[0].length - 1]) {
                code001.aaa(board, board[0].length - 1, i);
            }
        }
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (!code001.set.contains(j + "," + i)) {
                    System.out.print("X");
                } else {
                    System.out.print(board[i][j]);
                }
            }
            System.out.println();
        }
    }

    private void aaa(char[][] board, int x, int y) {
        if (set.contains(x + "," + y)) {
            return;
        }
        set.add(x + "," + y);
        if (x - 1 >= 0 && 'O' == board[y][x - 1]) {
            aaa(board, x - 1, y);
        }
        if (x + 1 < board[y].length && 'O' == board[y][x + 1]) {
            aaa(board, x + 1, y);
        }
        if (y - 1 >= 0 && 'O' == board[y - 1][x]) {
            aaa(board, x, y - 1);
        }
        if (y + 1 < board.length && 'O' == board[y + 1][x]) {
            aaa(board, x, y + 1);
        }
    }
}
