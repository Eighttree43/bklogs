package com.eighttree.bklogs.ocr.service.impl;

import cn.hutool.core.img.ImgUtil;
import com.eighttree.bklogs.ocr.controller.vo.FileUploadReqVO;
import com.eighttree.bklogs.ocr.core.BaiduOcr;
import com.eighttree.bklogs.ocr.service.OcrServer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.List;

/**
 * OcrBaiduServerImpl
 *
 * @author zhangzihang
 * @since 2023-07-14 13:34
 */
@Service
@Slf4j
public class OcrBaiduServerImpl implements OcrServer {


    @Override
    public List<String> recognitionText(FileUploadReqVO vo) {
        BaiduOcr ocr = new BaiduOcr();
        List<String> result = null;
        try {
            InputStream in = vo.getFile().getInputStream();
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            ImgUtil.gray(in, out);
            result = ocr.getWords(out.toByteArray());
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return result;
    }
}
