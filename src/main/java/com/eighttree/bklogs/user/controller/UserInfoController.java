package com.eighttree.bklogs.user.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.eighttree.bklogs.user.dto.UserSelectCommand;
import com.eighttree.bklogs.user.entity.UserInfo;
import com.eighttree.bklogs.user.service.UserInfoService;
import com.eighttree.common.util.ApiResult;
import com.eighttree.common.util.CommonResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;

/**
 * (user_info)表控制层
 *
 * @author 八棵树
 * @since 2022-07-20 16:29:53
 */
@Slf4j
@RestController
@RequestMapping("web/user")
public class UserInfoController extends ApiResult {
    /**
     * 服务对象
     */
    @Resource
    private UserInfoService userInfoService;

    /**
     * 新增用户
     *
     * @param userInfo 用户
     */
    @PostMapping("/userCreate")
    public CommonResult<String> userCreate(@Validated @RequestBody UserInfo userInfo) {
        log.debug("@新增用户.................controller.................");
        userInfoService.userCreate(userInfo);
        return success();
    }

    /**
     * 分页获取用户信息
     *
     * @param command 查询命令
     * @return page
     */
    @PostMapping("/getPage")
    public CommonResult<IPage<HashMap<String, Object>>> getPage(@RequestBody UserSelectCommand command) {
        log.debug("@分页获取用户信息.................controller.................");
        IPage<HashMap<String, Object>> page = userInfoService.getPage(command);
        return success(page);
    }
}

