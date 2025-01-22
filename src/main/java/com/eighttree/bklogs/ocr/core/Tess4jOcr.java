package com.eighttree.bklogs.ocr.core;

import lombok.extern.slf4j.Slf4j;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

import java.awt.*;
import java.io.File;
import java.util.Collections;

/**
 * Tess4jOcr
 *
 * @author zhangzihang
 * @since 2024-11-27 17:20
 */
@Slf4j
public class Tess4jOcr {
    private static final Tesseract tesseract = new Tesseract();

    static {
        tesseract.setDatapath("src/main/resources/tessdata");
        tesseract.setOcrEngineMode(1);
        tesseract.setLanguage("eng");
    }
    public static String getWords(String imgPath) throws TesseractException {
        log.info("进行图片文字识别");
        File image = new File(imgPath);
        String result = tesseract.doOCR(image);
        log.info("图片文字识别结束：{}", result);
        return result;
    }

    public static String getWords(String imgPath, Rectangle rectangle) throws TesseractException {
        log.info("进行图片文字识别");
        File image = new File(imgPath);
        String result = tesseract.doOCR(image, Collections.singletonList(rectangle));
        log.info("图片文字识别结束：{}", result);
        return result;
    }

    public static String getWords(String imgPath, Rectangle rectangle, String language) throws TesseractException {
        log.info("进行图片文字识别");
        File image = new File(imgPath);
        tesseract.setLanguage(language);
        String result = tesseract.doOCR(image, Collections.singletonList(rectangle));
        log.info("图片文字识别结束：{}", result);
        return result;
    }

    public static void main(String[] args) throws TesseractException {
        System.out.println(Tess4jOcr.getWords("C:\\idea\\project\\python_script\\sudoku\\img\\img\\img_0_0.png"));
    }
}
