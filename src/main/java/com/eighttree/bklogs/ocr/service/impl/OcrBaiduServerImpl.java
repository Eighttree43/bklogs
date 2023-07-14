package com.eighttree.bklogs.ocr.service.impl;

import com.eighttree.bklogs.ocr.controller.vo.FileUploadReqVO;
import com.eighttree.bklogs.ocr.core.BaiduOcr;
import com.eighttree.bklogs.ocr.service.OcrServer;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * OcrBaiduServerImpl
 *
 * @author zhangzihang
 * @since 2023-07-14 13:34
 */
@Service
public class OcrBaiduServerImpl implements OcrServer {


    @Override
    public List<String> recognitionText(FileUploadReqVO vo) {
        BaiduOcr ocr = new BaiduOcr();
        byte[] imgDate = null;
        List<String> result = null;
        try {
            imgDate = vo.getFile().getBytes();
            result = ocr.getWords(imgDate);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }
}
