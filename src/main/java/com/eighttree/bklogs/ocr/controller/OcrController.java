package com.eighttree.bklogs.ocr.controller;

import com.eighttree.bklogs.common.result.Result;
import com.eighttree.bklogs.ocr.controller.vo.FileUploadReqVO;
import com.eighttree.bklogs.ocr.service.OcrServer;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * OcrController
 *
 * @author zhangzihang
 * @since 2023-07-14 14:20
 */
@Slf4j
@RestController
@Api(tags = "ocr图片文字识别")
@RequestMapping("/openApi/ocr")
public class OcrController {
    @Resource
    OcrServer ocrServer;

    @PostMapping("/getWord")
    public Result<List<String>> getWord(FileUploadReqVO vo) {
        return Result.ok(ocrServer.recognitionText(vo));
    }
}
