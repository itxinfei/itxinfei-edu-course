package com.itxinfei.edu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.edu.entity.Teacher;
import com.itxinfei.edu.mapper.TeacherMapper;
import com.itxinfei.edu.service.TeacherService;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 讲师 服务实现类
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2020-05-02
 */
@Service
public class TeacherServiceImpl extends ServiceImpl<TeacherMapper, Teacher> implements TeacherService {

    /**
     * C端讲师分页查询
     *
     * @param teacherPage 分页对象
     * @return 分页结果集
     */
    @Override
    public Page<Teacher> getTeacherFrontList(Page<Teacher> teacherPage) {

        LambdaQueryWrapper<Teacher> teacherQuery = new LambdaQueryWrapper<>();
        teacherQuery.orderByDesc(Teacher::getId);

        teacherPage = (Page<Teacher>) this.page(teacherPage,teacherQuery);
        return teacherPage;
    }
}
