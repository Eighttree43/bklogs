package com.eighttree.bklogs.user.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.eighttree.bklogs.user.entity.UserInfo;
import com.eighttree.bklogs.user.service.UserInfoService;
import com.eighttree.common.util.ApiResult;
import com.eighttree.common.util.CommonResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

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
        String date = userInfo.getCreateTime().toString();
        userInfoService.userCreate(userInfo);
        return success();
    }

    /**
     * 分页获取用户信息
     *
     * @param pageNum  当前页
     * @param pageSize 页面大小
     * @return page
     */
    @GetMapping("/getPage")
    public CommonResult<IPage<HashMap<String, Object>>> getPage(@RequestParam("pageNum") Integer pageNum,
                                                                @RequestParam("pageSize") Integer pageSize) {
        log.debug("@分页获取用户信息.................controller.................");
        IPage<HashMap<String, Object>> page = userInfoService.getPage(pageNum, pageSize);
        return success(page);
    }
}

