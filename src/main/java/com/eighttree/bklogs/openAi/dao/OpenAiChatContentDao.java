package com.eighttree.bklogs.openAi.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.eighttree.bklogs.openAi.entity.OpenAiChatContent;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * (OpenAiChatContent)表数据库访问层
 *
 * @author Eighttree
 * @since 2023-03-09 14:44:32
 */
public interface OpenAiChatContentDao extends BaseMapper<OpenAiChatContent> {

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<OpenAiChatContent> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<OpenAiChatContent> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<OpenAiChatContent> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<OpenAiChatContent> entities);

}

