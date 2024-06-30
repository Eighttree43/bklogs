package com.eighttree.bklogs.algorithm.od.simulated.one;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Stack;

/**
 * 括号是否匹配
 *
 * @author zhangzihang
 * @since 2024-06-30 15:38
 */
public class Code001 {
    public static void main(String[] args) {
        Map<Character, Character> lr = new HashMap<>();
        lr.put('(', ')');
        lr.put('{', '}');
        lr.put('[', ']');
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        sc.close();
        char[] chars = s.toCharArray();
        if (chars[0] != '(' && chars[0] != '{' && chars[0] != '[') {
            System.out.println("false");
            return;
        }
        Stack<Character> stack = new Stack<>();
        for (char c : chars) {
            if (c == '(' || c == '{' || c == '[') {
                stack.add(lr.get(c));
            } else {
                if (stack.isEmpty() || stack.peek() != c) {
                    System.out.println("false");
                    return;
                } else {
                    stack.pop();
                }
            }
        }
        if (stack.isEmpty()) {
            System.out.println("true");
        }else {
            System.out.println("false");
        }
    }
}
