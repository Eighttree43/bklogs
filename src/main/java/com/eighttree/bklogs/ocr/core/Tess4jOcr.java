package com.eighttree.bklogs.ocr.core;

import lombok.extern.slf4j.Slf4j;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

import java.awt.*;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Tess4jOcr
 *
 * @author zhangzihang
 * @since 2024-11-27 17:20
 */
@Slf4j
public class Tess4jOcr {
    public static String getWords(String imgPath, Rectangle rectangle) throws TesseractException {
        log.info("进行图片文字识别");
        //加载要识别的图片
        File image = new File(imgPath);
        //设置配置文件夹微视、识别语言、识别模式
        Tesseract tesseract = new Tesseract();
        tesseract.setDatapath("src/main/resources/tessdata");
        //设置识别语言为中文简体，（如果要设置为英文可改为"eng"）
        tesseract.setLanguage("eng");
        //设置引擎模式是神经网络LSTM引擎
        tesseract.setOcrEngineMode(1);
        //开始识别整张图片中的文字
        String result = tesseract.doOCR(image, Collections.singletonList(rectangle));
        log.info("图片文字识别结束：{}", result);
        return result;
    }
}
