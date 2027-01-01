package com.itxinfei.order.client;

import com.itxinfei.commonutils.model.vo.CourseOrderVo;
import com.itxinfei.commonutils.result.ResultCode;
import com.itxinfei.servicebase.exceptionhandler.exception.BusinessException;
import org.springframework.stereotype.Component;

/**
 * @className: CourseClientImpl
 * @description:
 * @author itxinfei（心飞为你飞）
 * @create: 2020-05-18 13:45
 */
@Component
public class CourseClientImpl implements CourseClient {
    /**
     * 根据课程id 查询课程信息
     *
     * @param id 课程id
     * @return CourseOrderVo 课程基本信息
     */
    @Override
    public CourseOrderVo getCourseInfoOrder(String id) {
       throw BusinessException.from(ResultCode.REMOTE_CALL_COURSE);
    }
}
