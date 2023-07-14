package com.eighttree.bklogs.dome;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.ZipUtil;

import java.io.File;

/**
 * ZipUtil
 *
 * @author zhangzihang
 * @since 2023-06-16 17:29
 */
public class ZipUtils {
    public static void main(String[] args) {

        File file = FileUtil.file("C:\\Users\\43126\\Downloads\\file.apk.1.1.1.trustapk");
        ZipUtil.unzip(file);
        System.out.println(FileUtil.getType(file));
//        ZipUtil.unzip("C:\\Users\\43126\\Downloads\\file.apk.1.1.1.zip");
    }
}
