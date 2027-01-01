package com.itxinfei.edu.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.edu.entity.Course;
import com.itxinfei.edu.model.form.CourseInfoForm;
import com.itxinfei.edu.model.query.CourseQuery;
import com.itxinfei.edu.model.vo.CourseInfoVo;
import com.itxinfei.edu.model.vo.CoursePublishVo;
import com.itxinfei.edu.model.vo.CourseWebVo;

import java.util.Map;

/**
 * <p>
 * 课程 服务类
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2020-05-10
 */
public interface CourseService extends IService<Course> {

    /**
     *  保存课程信息
     * @param courseInfoForm 课程信息
     * @return String 课程id
     */
    String saveCourseInfo(CourseInfoForm courseInfoForm);

    /**
     * 根据课程id 查询课程信息
     * @param courseId
     * @return
     */
    CourseInfoVo getCourseInfoByCourseId(String courseId);

    /**
     * 修改课程信息
     * @param courseInfoForm
     */
    void updateCourse(CourseInfoForm courseInfoForm);

    /**
     * 根据课程id查询课程确认信息
     * @param id 课程id
     * @return CoursePublishVo
     */
    CoursePublishVo publishCourseInfo(String id);

    /**
     * 根据课程id删除课程信息
     * @param courseId 课程id
     */
    void deleteCourse(String courseId);

    /**
     * 条件查询带分页查询课程
     * @param coursePage 分页对象
     * @param courseQuery 条件查询
     * @return 查询结果
     */
    Map<String, Object> getCourseFrontList(Page<Course> coursePage, CourseQuery courseQuery);

    /**
     * 查询课程基本信息
     * @param courseId
     * @return
     */
    CourseWebVo getBaseCourseInfo(String courseId);
}
