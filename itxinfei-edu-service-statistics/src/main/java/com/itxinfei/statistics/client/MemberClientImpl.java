package com.itxinfei.statistics.client;

import com.itxinfei.commonutils.result.ResultCode;
import com.itxinfei.servicebase.exceptionhandler.exception.BusinessException;
import org.springframework.stereotype.Component;

/**
 *
 */
@Component
public class MemberClientImpl implements MemberClient {
    /**
     * 查询指定日期的注册人数
     *
     * @param day 指定日期
     * @return 注册人数
     */
    @Override
    public Integer countRegister(String day) {
        throw BusinessException.from(ResultCode.REMOTE_CALL_MEMBER);
    }
}
