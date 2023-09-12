package com.eighttree.bklogs.Warship_Girls_R.controller;


import com.eighttree.bklogs.Warship_Girls_R.service.WarshipGirlsRService;
import com.eighttree.bklogs.common.result.Result;
import io.swagger.v3.oas.annotations.Parameter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Map;

/**
 * WarshipGirlsRController
 *
 * @author zhangzihang
 * @since 2023-08-14 15:19
 */
@Slf4j
@RestController
@RequestMapping("/openApi/Warship-Girls-R")
public class WarshipGirlsRController {

    @Resource
    WarshipGirlsRService warshipGirlsService;

    @GetMapping("/begin")
    @Parameter(name = "type", description = "关卡名", required = true, example = "level91")
    @Parameter(name = "isContinue", description = "二战", required = true, example = "true")
    @Parameter(name = "checkMaxLevelWarship", description = "是否检测满级战舰", required = true, example = "false")
    public Result<String> begin(
            @RequestParam("type") String type,
            @RequestParam("isContinue") boolean isContinue,
            @RequestParam("checkMaxLevelWarship") boolean checkMaxLevelWarship) {
        this.warshipGirlsService.begin(type, isContinue, checkMaxLevelWarship);
        return Result.ok();
    }

    @GetMapping("/stop")
    public Result<String> stop() {
        this.warshipGirlsService.stop();
        return Result.ok();
    }

    @GetMapping("/dataAnalysis")
    public Result<Map<String, Object>> dataAnalysis() {

        return Result.ok(this.warshipGirlsService.dataAnalysis());
    }

}
