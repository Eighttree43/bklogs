package com.eighttree.bklogs.util.excel.easyexcel;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.read.listener.PageReadListener;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Easyexcel001
 *
 * @author zhangzihang
 * @since 2024-08-15 09:59
 */
public class EasyExcel001 {
    public static void main(String[] args) {
        new EasyExcel001().read();
    }

    public void read() {
        File file = new File("C:\\AAA\\tttttt\\123.xlsx");

        List<EasyExcelEntity001> list = new ArrayList<>();
        try {
            EasyExcel.read(new FileInputStream(file), EasyExcelEntity001.class, new PageReadListener<EasyExcelEntity001>(dataList -> {
                        for (EasyExcelEntity001 item : dataList) {
                            check(item);
                            list.add(item);
                        }
                    }))
                    .autoCloseStream(true)
                    .doReadAllSync();
        } catch (Exception e) {
            System.out.println("文件读取失败：" + e.getMessage());
            e.printStackTrace();
        }
        System.out.println(list);
    }

    public void check(EasyExcelEntity001 entity) {
        if (!"事件".equals(entity.getType()) && !"属性".equals(entity.getType())) {
            throw new RuntimeException("类型错误");
        }
    }
}
