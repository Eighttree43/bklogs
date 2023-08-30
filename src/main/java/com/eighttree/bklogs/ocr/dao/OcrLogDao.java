package com.eighttree.bklogs.ocr.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.eighttree.bklogs.ocr.entity.OcrLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * OcrLogDao
 *
 * @author zhangzihang
 * @since 2023-08-30 16:55
 */
@Mapper
public interface OcrLogDao extends BaseMapper<OcrLog> {

}
