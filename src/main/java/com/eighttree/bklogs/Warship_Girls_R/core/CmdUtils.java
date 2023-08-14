package com.eighttree.bklogs.Warship_Girls_R.core;

import com.eighttree.bklogs.common.exception.CustomException;
import lombok.extern.slf4j.Slf4j;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * CmdUtils
 *
 * @author zhangzihang
 * @since 2023-07-28 13:49
 */
@Slf4j
public class CmdUtils {
    public static void screenshot(String imgPath) {
        BufferedReader br;
        try {
            //获取执行进程
            Process process = Runtime.getRuntime().exec("cmd /c adb exec-out screencap -p > " + imgPath);
            // 等待process进程的输出流都被处理
            process.waitFor();
            CustomException.throwBy(process.exitValue() != 0, "失败");
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("失败：" + e.getMessage());
        }
    }

    public static void click(String tap) {
        try {
            //获取执行进程
            Process process = Runtime.getRuntime().exec("cmd /c adb shell input tap " + tap);
            // 等待process进程的输出流都被处理
            process.waitFor();
            CustomException.throwBy(process.exitValue() != 0, "失败");
            Thread.sleep(500);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("失败：" + e.getMessage());
        }
    }

    public static void connection(String address) {
        log.info("开始连接模拟器==> {}", address);
        BufferedReader br;
        try {
            //获取执行进程
            Process process = Runtime.getRuntime().exec("cmd /c adb connect " + address);
            // 等待process进程的输出流都被处理
            process.waitFor();

            br = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            StringBuilder b = new StringBuilder();
            while ((line = br.readLine()) != null) {
                b.append(line);
            }
            log.info("执行结果==> {}", b);
            //对结果进行判断
            line = b.toString();
            CustomException.throwBy(!line.contains("connected"), "模拟器连接失败");
            CustomException.throwBy(process.exitValue() != 0, "失败");
            log.info("模拟器连接成功");
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("失败：" + e.getMessage());
        }
    }
}
