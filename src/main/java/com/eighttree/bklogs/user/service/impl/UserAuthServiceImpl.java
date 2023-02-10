package com.eighttree.bklogs.user.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.eighttree.bklogs.user.dao.UserAuthDao;
import com.eighttree.bklogs.user.entity.UserAuth;
import com.eighttree.bklogs.user.service.UserAuthService;
import org.springframework.stereotype.Service;

/**
 * (UserAuth)表服务实现类
 *
 * @author zzh
 * @since 2023-02-10 17:08:09
 */
@Service("userAuthService")
public class UserAuthServiceImpl extends ServiceImpl<UserAuthDao, UserAuth> implements UserAuthService {

}

