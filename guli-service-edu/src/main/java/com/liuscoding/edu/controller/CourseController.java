package com.liuscoding.edu.controller;

import com.liuscoding.commonutils.vo.ResultVo;
import com.liuscoding.edu.entity.Course;
import com.liuscoding.edu.enums.CourseStatusEnum;
import com.liuscoding.edu.model.form.CourseInfoForm;
import com.liuscoding.edu.model.vo.CourseInfoVo;
import com.liuscoding.edu.model.vo.CoursePublishVo;
import com.liuscoding.edu.service.CourseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 课程 前端控制器
 * </p>
 *
 * @author liusCoding
 * @since 2020-05-10
 */
@RestController
@RequestMapping("/edu/course")
//@CrossOrigin

public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping("/addCourseInfo")
    public ResultVo addCourseInfo(@RequestBody CourseInfoForm courseInfoForm){

        String courseId = courseService.saveCourseInfo(courseInfoForm);
        return ResultVo.ok().data("courseId",courseId);
    }

    @GetMapping("/getCourseInfo/{courseId}")
    public ResultVo getCourseInfo(@PathVariable String courseId){
        CourseInfoVo courseInfoVo = courseService.getCourseInfoByCourseId(courseId);
        return ResultVo.ok().data("courseInfo",courseInfoVo);
    }

    @PutMapping("updateCourseInfo")
    public ResultVo updateCourseInfo(@RequestBody CourseInfoForm courseInfoForm){
        courseService.updateCourse(courseInfoForm);
        return ResultVo.ok();
    }

    @GetMapping("/getPublishCourseInfo/{id}")
    public ResultVo getPublishCourseInfo(@PathVariable String id){
        CoursePublishVo coursePublishVo = courseService.publishCourseInfo(id);

        return ResultVo.ok().data("coursePublishInfo",coursePublishVo);
    }

    @PostMapping("/publishCourse/{id}")
    public ResultVo publishCourse(@PathVariable String id){
        Course course = new Course();
        course.setId(id);
        course.setStatus(CourseStatusEnum.NORMAL.getDesc());

        courseService.updateById(course);
        return ResultVo.ok();
    }

    @GetMapping
    public ResultVo getCourseList(){

        //TODO 完善条件查询带分页
        List<Course> list = courseService.list();
        return ResultVo.ok().data("list",list);
    }

    @DeleteMapping("/{courseId}")
    public ResultVo deleteCourse(@PathVariable String courseId){

        //TODO 前端实现
        courseService.deleteCourse(courseId);
        return ResultVo.ok();
    }

}

