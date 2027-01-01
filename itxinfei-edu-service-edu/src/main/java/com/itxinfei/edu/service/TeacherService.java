package com.itxinfei.edu.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.edu.entity.Teacher;

/**
 * <p>
 * 讲师 服务类
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2020-05-02
 */
public interface TeacherService extends IService<Teacher> {

    /**
     * C端讲师分页查询
     * @param teacherPage 分页对象
     * @return 分页结果集
     */
    Page<Teacher> getTeacherFrontList(Page<Teacher> teacherPage);
}
