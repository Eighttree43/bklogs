package com.eighttree.bklogs.kingbase.controller;

import com.eighttree.bklogs.common.result.Result;
import com.eighttree.bklogs.kingbase.entity.TableTestOne;
import com.eighttree.bklogs.kingbase.service.TableTestOneService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * TableTestOneController
 *
 * @author zhangzihang
 * @since 2024-01-02 09:46
 */
@Slf4j
@RestController
@RequestMapping("/openApi/tableTestOne")
public class TableTestOneController {
    @Resource
    TableTestOneService tableTestOneService;

    @PostMapping("/createOne")
    public Result<?> createOne(@RequestBody TableTestOne tableTestOne) {
        this.tableTestOneService.createOne(tableTestOne);
        return Result.ok();
    }

    @PostMapping("selectList")
    public Result<List<TableTestOne>> selectList(@RequestBody TableTestOne tableTestOne) {
        return Result.ok(this.tableTestOneService.selectList(tableTestOne));
    }

    @PostMapping("update")
    public Result<String> update(@RequestBody TableTestOne tableTestOne) {
        this.tableTestOneService.update(tableTestOne);
        return Result.ok();
    }

    @DeleteMapping("delete")
    public Result<String> delete(@RequestParam("id") Long id) {
        this.tableTestOneService.deleteById(id);
        return Result.ok();
    }
}
