package com.eighttree.bklogs.dome;

import cn.hutool.core.date.CalendarUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;

import java.util.Date;
import java.util.Locale;

/**
 * Dome003
 *
 * @author zhangzihang
 * @since 2024-11-18 17:56
 */
public class Dome003 {
    public static void main(String[] args) {
        String s = "May 31, 2024 10:20:36 AM";
        String s2 = "2024-05-31 10:20:36";
        try {
            Date date = new DateTime(CalendarUtil.parseByPatterns(s, Locale.ENGLISH, "MMM dd, yyyy hh:mm:ss a", "yyyy-MM-dd HH:mm:ss"));
            Date date2 = new DateTime(CalendarUtil.parseByPatterns(s2, Locale.ENGLISH, "MMM dd, yyyy hh:mm:ss a", "yyyy-MM-dd HH:mm:ss"));
            System.out.println(DateUtil.format(date, "yyyy-MM-dd HH:mm:ss"));
            System.out.println(DateUtil.format(date2, "yyyy-MM-dd HH:mm:ss"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
