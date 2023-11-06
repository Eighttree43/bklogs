package com.eighttree.bklogs.util.excel;

import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

/**
 * Word001
 *
 * @author zhangzihang
 * @since 2023-08-10 14:21
 */
@Slf4j
public class Excel003 {
    public static void main(String[] args) {
        create();
    }

    private static void create() {
        Date begin = new Date();
        for (int x = 1; x <= 100; x++) {
            List<String> list = getStrings();
            ExcelWriter writer = ExcelUtil.getWriter("D:\\bbkk\\" + x + ".xlsx");
            writer.write(list);
            writer.close();
            log.info("产生{}个文件", x);
        }
        Date end = new Date();
        log.info("耗时：{}秒", DateUtil.between(begin, end, DateUnit.SECOND));
    }

    @NotNull
    private static List<String> getStrings() {
        List<String> list = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            StringBuilder stringBuffer = new StringBuilder();
            for (int j = 0; j < 10000; j++) {
                char c = getRandomChar();
                if ('绝' == c || '机' == c || '秘' == c || '密' == c || '内' == c || '部' == c || '军' == c) {
                    continue;
                }
                stringBuffer.append(c);
            }
            list.add(stringBuffer.toString());
        }
        return list;
    }

    private static char getRandomChar() {
        String str = "";
        int highPos;
        int lowPos;

        Random random = new Random();

        highPos = (176 + Math.abs(random.nextInt(39)));
        lowPos = (161 + Math.abs(random.nextInt(93)));

        byte[] b = new byte[2];
        b[0] = (Integer.valueOf(highPos)).byteValue();
        b[1] = (Integer.valueOf(lowPos)).byteValue();
        try {
            str = new String(b, "GBK");
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return str.charAt(0);
    }
}
