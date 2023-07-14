package com.eighttree.bklogs.ocr.service;

import com.eighttree.bklogs.ocr.controller.vo.FileUploadReqVO;

import java.util.List;

/**
 * OcrServer
 *
 * @author zhangzihang
 * @since 2023-07-14 13:33
 */
public interface OcrServer {

    List<String> recognitionText(FileUploadReqVO vo);
}
