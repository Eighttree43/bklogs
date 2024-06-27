package com.eighttree.bklogs.algorithm.od;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 开源项目热榜
 *
 * @author zhangzihang
 * @since 2024-06-27 16:19
 */
public class Code004 {
    private static class Node {
        String name;
        Integer hot;
    }

    private void input(List<String> input) {
        int index = 0;
        int s1 = Integer.parseInt(input.get(index));
        index++;
        List<Integer> weight = Arrays.stream(input.get(index).split(" ")).map(Integer::parseInt).collect(Collectors.toList());
        index++;
        List<Node> nodes = new ArrayList<>();
        for (int i = 0; i < s1; i++, index++) {
            String[] s2 = input.get(index).split(" ");
            Node node = new Node();
            node.name = s2[0];
            node.hot = 0;
            for (int j = 1; j < s2.length; j++) {
                node.hot = node.hot + Integer.parseInt(s2[j]) * weight.get(j - 1);
            }
            nodes.add(node);
        }
        nodes.sort((o1, o2) -> {
            if (o1.hot.equals(o2.hot)) {
                return o1.name.toLowerCase().compareTo(o2.name.toLowerCase());
            }
            return o1.hot.compareTo(o2.hot);
        });
        nodes.forEach(node -> System.out.println(node.name));
    }

    public static void main(String[] args) {
        List<String> input = new ArrayList<>();
        input.add("4");
        input.add("8 6 2 8 6");
        input.add("camila 66 70 46 158 80");
        input.add("victoria 94 76 86 189 211");
        input.add("anthony 29 17 83 21 48");
        input.add("emily 53 97 1 19 218");
        new Code004().input(input);
    }
}
