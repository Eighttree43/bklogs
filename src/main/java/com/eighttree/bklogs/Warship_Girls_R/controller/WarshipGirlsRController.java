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
import java.util.Objects;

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

    private boolean running = false;

    @GetMapping("/begin")
    @Parameter(name = "type", description = "关卡名", required = true, example = "level91")
    @Parameter(name = "isContinue", description = "二战", required = true, example = "true")
    public Result<String> begin(@RequestParam("type") String type, @RequestParam("isContinue") boolean isContinue) {
        try {
            if (this.running) {
                return Result.error("正在出征中，不可重复出征！");
            }
            if (Objects.equals(type, "level91")) {
                this.warshipGirlsService.level91(isContinue);
            } else if (Objects.equals(type, "activity1Ex10")) {
                this.warshipGirlsService.activity1Ex10();
            } else {
                return Result.error("地图未识别");
            }
            this.running = true;
        } catch (Exception e) {
            this.running = false;
            log.error(e.getMessage(), e);
        }
        return Result.ok();
    }

    @GetMapping("/stop")
    public Result<String> stop() {
        this.running = false;
        this.warshipGirlsService.stop();
        return Result.ok();
    }

}
