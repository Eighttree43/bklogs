package com.eighttree.bklogs.ocr.util;

import com.eighttree.bklogs.ocr.entity.OcrLog;
import com.eighttree.bklogs.ocr.service.OcrServer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.PreDestroy;
import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * CreateOcrLogScheduled
 *
 * @author zhangzihang
 * @since 2023-08-30 16:49
 */

@Component
@Slf4j
@Configuration
public class CreateOcrLogScheduled {
    @Resource
    OcrServer ocrServer;
    public static final List<OcrLog> OCR_LOGS = new ArrayList<>();

    /**
     * 定时存储图片识别日志
     * 每5分钟执行
     */
    @Scheduled(cron = "0 0/5 * * * ?")
    public void createOcrLog() {
        synchronized (OCR_LOGS) {
            log.info("======================================================");
            log.info("储存文字识别日志，{}条日志", OCR_LOGS.size());
            log.info("======================================================");
            List<OcrLog> ocrLogs = new ArrayList<>(OCR_LOGS);
            OCR_LOGS.clear();
            this.ocrServer.createLog(ocrLogs);
        }
    }

    @PreDestroy
    public void onclose() {
        this.createOcrLog();
    }
}
