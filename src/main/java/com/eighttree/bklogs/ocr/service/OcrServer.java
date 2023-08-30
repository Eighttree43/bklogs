package com.eighttree.bklogs.ocr.service;

import com.eighttree.bklogs.ocr.controller.vo.FileUploadReqVO;
import com.eighttree.bklogs.ocr.entity.OcrLog;

import java.io.File;
import java.util.List;

/**
 * OcrServer
 *
 * @author zhangzihang
 * @since 2023-07-14 13:33
 */
public interface OcrServer {
    /**
     * 文字识别
     *
     * @param vo FileUploadReqVO
     * @return 文字
     */
    List<String> recognitionText(FileUploadReqVO vo);

    /**
     * 文字识别
     *
     * @param file 图片文件
     * @return 文字
     */
    List<String> recognitionText(File file);

    /**
     * 创建日志
     */
    void createLog(List<OcrLog> logs);
}
