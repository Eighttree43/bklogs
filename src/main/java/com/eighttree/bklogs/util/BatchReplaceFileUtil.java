package com.eighttree.bklogs.util;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * 批量替换文件中的字符串
 *
 * @author zhangzihang
 * @since 2025-03-19 14:22
 */
public class BatchReplaceFileUtil {

    public static void main(String[] args) {
        // 使用前请修改为实际目录路径
        String targetDirectory = "C:\\AAA\\work\\project\\project\\zhejin\\yangpu\\EngiFile";
        processDirectory(new File(targetDirectory));
    }

    private static void processDirectory(File dir) {
        // 先处理子项
        File[] children = dir.listFiles();
        if (children != null) {
            for (File child : children) {
                if (child.isDirectory()) {
                    processDirectory(child); // 递归处理子目录
                } else {
                    processFile(child);      // 处理文件
                }
            }
        }

        // 最后处理当前目录名称
        renameFile(dir);
    }

    private static void processFile(File file) {
        replaceContent(file); // 处理文件内容
        renameFile(file);     // 处理文件名
    }

    private static void replaceContent(File file) {
        try {
            if (file.isFile()) {
                if (!file.getName().endsWith(".java")
                        && !file.getName().endsWith(".xml")
                        && !file.getName().endsWith(".md")
                        && !file.getName().endsWith(".properties")
                        && !file.getName().endsWith(".yaml")
                        && !file.getName().endsWith(".yml")
                        && !file.getName().endsWith(".sh")
                        && !file.getName().endsWith(".txt")
                        && !file.getName().endsWith(".gradle")
                        && !file.getName().endsWith(".sql")
                        && !file.getName().endsWith(".json")
                ) {
                    return;
                }
            }
            // 使用临时文件确保数据安全
            Path path = file.toPath();
            Path tempFile = Files.createTempFile("temp", ".tmp");

            // 读取并替换内容
            String content = Files.readString(path);
            content = content.replace("ruoyi", "engifile")
                    .replace("Ruoyi", "Engifile")
                    .replace("RuoYi", "EngiFile")
            ;

            // 写入临时文件
            Files.writeString(tempFile, content);

            // 替换原文件
            Files.delete(path);
            Files.move(tempFile, path);

            System.out.println("已处理文件内容：" + path);
        } catch (IOException e) {
            System.err.println("处理文件内容失败：" + file.getAbsolutePath());
            e.printStackTrace();
        }
    }

    private static void renameFile(File file) {
        String newName = file.getName().replace("ruoyi", "engifile")
                .replace("Ruoyi", "Engifile")
                .replace("RuoYi", "EngiFile");
        if (!newName.equals(file.getName())) {
            File newFile = new File(file.getParentFile(), newName);
            if (file.renameTo(newFile)) {
                System.out.println("重命名成功：" + file + " -> " + newFile);
            } else {
                System.err.println("重命名失败：" + file.getAbsolutePath());
            }
        }
    }
}
