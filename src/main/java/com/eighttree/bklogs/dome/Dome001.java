package com.eighttree.bklogs.dome;

import cn.hutool.core.util.StrUtil;

/**
 * Dome001
 *
 * @author zhangzihang
 * @since 2023-08-30 17:06
 */
public class Dome001 {

    public static void main(String[] args) {
        addCheck("9999999999999999999");
    }

    private static void addCheck(String str) {
        //检查版本号是否合格
        Long version = null;
        if (str.length() > 18){
            System.out.println("版本号长度不能超过18位");
            return;
        }
        if (StrUtil.endWith(str, ".")) {
            System.out.println("版本号不能以.结尾");
            return;
        }
        try {
            version = arraysToLong(str.split("\\."));
        } catch (Exception e) {
            System.out.println("版本号不符合规则");
            return;
        }
        System.out.println(version);
        System.out.println(Long.MAX_VALUE);
    }

    private static Long arraysToLong(String[] strings) {
        StringBuilder str = new StringBuilder();
        for (String s : strings) {
            str.append(s);
        }
        return Long.valueOf(str.toString());
    }
}
