package com.eighttree.bklogs.dome;


import com.eighttree.bklogs.auth.entity.UserAuth;
import com.eighttree.bklogs.auth.util.UserAuthUtil;
import com.eighttree.bklogs.common.result.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 请求测试接口
 *
 * @author zzh
 * @since 2023-02-10 17:08:08
 */
@Slf4j
@RestController
@Api(tags = "请求测试接口")
@RequestMapping("/api/dome")
public class DomeController {
    @GetMapping("/hello")
    @ApiOperation("hello")
    public Result<?> hello() {
        UserAuth userAuth = UserAuthUtil.getUserAuth();
        return Result.ok("我是" + userAuth.getUsername());
    }
}

