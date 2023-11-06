package com.eighttree.bklogs.util.excel;

import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.xwpf.extractor.XWPFWordExtractor;
import org.apache.poi.xwpf.usermodel.XWPFDocument;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Excel004
 *
 * @author zhangzihang
 * @since 2023-09-15 10:47
 */
@Slf4j
public class Excel004 {

    public static void main(String[] args) {

        try {
            FileInputStream fs = new FileInputStream("E:\\tttttt\\开发平台-软件需求规格说明书-读取.docx");
            XWPFDocument document = new XWPFDocument(fs);
            XWPFWordExtractor extractor = new XWPFWordExtractor(document);
            String s = extractor.getText();

            extractor.close();
            document.close();
            fs.close();

            List<List<String>> list = new ArrayList<>();
            String[] strings = s.split("\n");
            for (int i = 0; i < strings.length; i++) {
                String str = strings[i];
                if (str.contains("KFPT-PRD")) {
                    List<String> temp = new ArrayList<>();
                    String bh;
                    if (hasNumber(strings[i - 2])) {
                        bh = strings[i - 2];
                    } else if (hasNumber(strings[i - 3])) {
                        bh = strings[i - 3];
                    } else {
                        bh = strings[i - 4];
                    }
                    String a = StrUtil.subBefore(bh, " ", false);
                    String b = StrUtil.subAfter(bh, " ", false);
                    String c = StrUtil.subAfter(str, "\t", false);
                    temp.add(c);
                    temp.add(a);
                    temp.add(b);
                    list.add(temp);
                }
            }
            for (List<String> one : list) {
                for (String two : one) {
                    System.out.print(two);
                    System.out.print("\t");
                }
                System.out.println();
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }


    }

    private static boolean hasNumber(String s) {
        return s.contains("1")
                || s.contains("2")
                || s.contains("3")
                || s.contains("4")
                || s.contains("5")
                || s.contains("6")
                || s.contains("7")
                || s.contains("8")
                || s.contains("9");
    }
}
