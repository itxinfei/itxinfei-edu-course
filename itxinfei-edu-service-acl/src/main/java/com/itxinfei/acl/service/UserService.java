package com.itxinfei.acl.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.acl.entity.User;

/**
 * <p>
 * 用户表 服务类
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-12
 */
public interface UserService extends IService<User> {

    // 从数据库中取出用户信息
    User selectByUsername(String username);
}
