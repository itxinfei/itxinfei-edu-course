package com.itxinfei.ucenter.mapper;

import com.itxinfei.ucenter.entity.Member;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * <p>
 * 会员表 Mapper 接口
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2020-05-16
 */
public interface MemberMapper extends BaseMapper<Member> {

    /**
     * 查询指定day的注册人数
     * @param day 指定日期
     * @return 注册日期
     */
    Integer countRegisterDay(String day);
}
