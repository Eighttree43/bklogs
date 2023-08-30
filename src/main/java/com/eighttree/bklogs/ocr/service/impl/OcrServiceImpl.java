package com.eighttree.bklogs.ocr.service.impl;

import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.img.ImgUtil;
import cn.hutool.core.io.FileUtil;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import com.eighttree.bklogs.ocr.controller.vo.FileUploadReqVO;
import com.eighttree.bklogs.ocr.core.BaiduOcr;
import com.eighttree.bklogs.ocr.dao.OcrLogDao;
import com.eighttree.bklogs.ocr.entity.OcrLog;
import com.eighttree.bklogs.ocr.service.OcrServer;
import com.eighttree.bklogs.ocr.util.CreateOcrLogScheduled;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.Date;
import java.util.List;

/**
 * OcrService
 *
 * @author zhangzihang
 * @since 2023-08-30 16:31
 */
@Service
@Slf4j
public class OcrServiceImpl implements OcrServer {
    @Resource
    OcrLogDao ocrLogDao;

    @Override
    public List<String> recognitionText(FileUploadReqVO vo) {
        List<String> result = null;
        try {
            File file = vo.getFile().getResource().getFile();
            result = this.recognitionText(file);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return result;
    }

    @Override
    public List<String> recognitionText(File file) {
        BaiduOcr ocr = new BaiduOcr();
        List<String> result = null;
        try {
            InputStream in = FileUtil.getInputStream(file);
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            ImgUtil.gray(in, out);
            OcrLog ocrLog = new OcrLog();
            Date begin = new Date();

            result = ocr.getWords(out.toByteArray());

            Date end = new Date();
            ocrLog.setCreateTime(begin);
            ocrLog.setUpdateTime(end);
            ocrLog.setTime(DateUtil.between(begin, end, DateUnit.MS));
            ocrLog.setWords(result.toString());
            CreateOcrLogScheduled.OCR_LOGS.add(ocrLog);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return result;
    }

    @Override
    public void createLog(List<OcrLog> logs) {
        Db.saveBatch(logs);
    }
}
