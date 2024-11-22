package com.eighttree.bklogs.util;

import cn.hutool.core.img.ImgUtil;
import cn.hutool.core.io.FileUtil;
import com.eighttree.bklogs.ocr.core.BaiduOcr;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.List;

/**
 * OcrUtil
 *
 * @author zhangzihang
 * @since 2024-11-22 15:54
 */
public class OcrUtil {

    public static List<String> getWords(String imgPath) {
        File file = FileUtil.file(imgPath);
        InputStream in = FileUtil.getInputStream(file);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImgUtil.gray(in, out);
        return new BaiduOcr().getWords(out.toByteArray());
    }
}
