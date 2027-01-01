package com.itxinfei.order.client;

import com.itxinfei.commonutils.model.vo.MemberOrderVo;
import com.itxinfei.commonutils.result.ResultCode;
import com.itxinfei.servicebase.exceptionhandler.exception.BusinessException;
import org.springframework.stereotype.Component;

/**
 * @className: MemberClientImpl
 * @description:
 * @author itxinfei（心飞为你飞）
 * @create: 2020-05-18 13:48
 */
@Component
public class MemberClientImpl implements MemberClient {
    /**
     * 根据会员id  查询会员信息
     *
     * @param id 会员id
     * @return MemberOrderVo 会员信息
     */
    @Override
    public MemberOrderVo getMemberInfoOrderById(String id) {
       throw BusinessException.from(ResultCode.REMOTE_CALL_MEMBER);
    }
}
