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
        Word07Writer word = WordUtil.getWriter(new File("E:\\tttttt\\123.docx"));
        //获取段落
        List<XWPFParagraph> paragraphs = word.getDoc().getParagraphs();
        //标题所在段落
        String title = null;
        boolean isOk = false;

        for (int i = 0; i < paragraphs.size(); i++) {
            //获取段落文字
            String text = getText(paragraphs.get(i));

            if (text.contains("程序功能描述")) {
                int x = 2;
                while (title == null) {
                    title = getText(paragraphs.get(i - x));
                    x++;
                }
                isOk = true;
                continue;
            }
            if (text.contains("输入：") && isOk) {
                List<XWPFRun> runs = paragraphs.get(i).getRuns();
                runs.get(runs.size() - 1).addBreak();
                runs.get(runs.size() - 1).setText("表前缀" + title + "-输入");
                continue;
            }
            if (text.contains("输出：") && isOk) {
                List<XWPFRun> runs = paragraphs.get(i).getRuns();
                runs.get(runs.size() - 1).addBreak();
                runs.get(runs.size() - 1).setText("表前缀" + title + "-输出");
                continue;
            }
            if (text.contains("界面设计") && isOk) {
                List<XWPFRun> runs = paragraphs.get(i).getRuns();
                runs.get(runs.size() - 1).addBreak();
                runs.get(runs.size() - 1).setText("图前缀" + title);
                isOk = false;
                title = null;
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
