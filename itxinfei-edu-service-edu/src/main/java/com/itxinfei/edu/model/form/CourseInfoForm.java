package com.itxinfei.edu.model.form;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @className: CourseInfoForm
 * @description: 课程信息
 * @author itxinfei（心飞为你飞）
 * @create: 2020-05-10 19:39
 */

@Data

public class CourseInfoForm {

    private String id;

    private String teacherId;

    private String subjectId;

    private String subjectParentId;

    private String title;

    private BigDecimal price;

    private Integer lessonNum;

    private String cover;

    private String description;
}
