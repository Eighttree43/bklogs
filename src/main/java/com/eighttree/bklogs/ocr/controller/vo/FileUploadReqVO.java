package com.eighttree.bklogs.ocr.controller.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

/**
 * FileUploadReqVO
 *
 * @author zhangzihang
 * @since 2023-06-15 10:54
 */
@Data
public class FileUploadReqVO {

    @Schema(description = "文件附件")
    private MultipartFile file;
}
