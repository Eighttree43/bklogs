package com.eighttree.bklogs.sudoku.controller;

import cn.hutool.core.date.DateUtil;
import com.eighttree.bklogs.common.result.Result;
import com.eighttree.bklogs.sudoku.dto.SudokuCellDTO;
import com.eighttree.bklogs.sudoku.service.SudokuNotesService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * (SudokuNotes)表控制层
 *
 * @author Eighttree
 * @since 2023-03-28 11:17:52
 */
@Api(tags = "数独")
@Slf4j
@RestController
@RequestMapping("/api/sudokuNotes")
public class SudokuNotesController {
    /**
     * 服务对象
     */
    @Resource
    private SudokuNotesService sudokuNotesService;


    @ApiOperation(value = "解数独")
    @PostMapping("/getAnswer")
    public Result<?> getAnswer(@RequestBody SudokuCellDTO sudokuCellDTO) {
        log.debug("请求数独=====>{}", sudokuCellDTO.toString());
        Date begin = new Date();
        String ls = this.sudokuNotesService.getAnswer(sudokuCellDTO);
        Date end = new Date();
        log.debug("数独解析完成=====>{}", ls);
        log.debug("耗时::::{}毫秒", DateUtil.betweenMs(begin, end));
        Map<String, String> map = new HashMap<>(1);
        map.put("answerSudoku", ls);
        return Result.ok(map);
    }
}

