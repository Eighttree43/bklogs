package com.eighttree.bklogs.util.word;

import cn.hutool.poi.word.Word07Writer;
import cn.hutool.poi.word.WordUtil;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;

import java.io.File;
import java.util.List;

/**
 * Word002
 *
 * @author zhangzihang
 * @since 2023-11-21 17:09
 */
public class Word002 {
    public static void main(String[] args) {
        Word07Writer word = WordUtil.getWriter(new File("E:\\tttttt\\研发云CodeFree.docx"));
        //获取段落
        List<XWPFParagraph> paragraphs = word.getDoc().getParagraphs();
        //找到起始和结束点
        int beginIndex = 0, endIndex = 0;
        for (int i = 0; i < paragraphs.size(); i++) {
            String text = getText(paragraphs.get(i));
            if (text.contains("社区综合信息管理系统")) {
                beginIndex = i;
            }
            if (text.contains("数据库表总清单")) {
                endIndex = i;
                break;
            }
        }

        for (int i = beginIndex; i <= endIndex; i++) {
            if (!paragraphs.get(i).getRuns().isEmpty()) {
                //获取段落文字
                String text = getText(paragraphs.get(i));

                List<XWPFRun> runs = paragraphs.get(i).getRuns();
                runs.get(runs.size() - 1).addBreak();
                runs.get(runs.size() - 1).setText("表前缀" + text);
            }
        }
        word.setDestFile(new File("E:\\tttttt\\1234.docx"));
        word.close();
    }

    private static String getText(XWPFParagraph paragraph) {
        //获取行
        List<XWPFRun> runs = paragraph.getRuns();
        //获取行中所有文字
        StringBuilder stringBuilder = new StringBuilder();
        for (XWPFRun run : runs) {
            stringBuilder.append(run.text());
        }
        return stringBuilder.toString().replaceAll("\\s*", "");
    }
}
