package com.eighttree.bklogs.Warship_Girls_R.controller;


import com.eighttree.bklogs.Warship_Girls_R.service.WarshipGirlsRService;
import com.eighttree.bklogs.common.result.Result;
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
    WarshipGirlsRService warshipGirlsRService;

    @GetMapping("/begin")
    public Result<String> begin(@RequestParam("type") String type, @RequestParam("isContinue") boolean isContinue) {
        if (Objects.equals(type, "level91")) {
            this.warshipGirlsRService.level91(isContinue);
        } else if (Objects.equals(type, "activity1Ex10")) {
            this.warshipGirlsRService.activity1Ex10();
        }
        return Result.ok();
    }

}
