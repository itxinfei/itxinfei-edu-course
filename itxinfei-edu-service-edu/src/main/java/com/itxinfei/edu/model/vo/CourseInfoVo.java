package com.itxinfei.edu.model.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @className: CourseInfoVo
 * @description: 课程Vo
 * @author itxinfei（心飞为你飞）
 * @create: 2020-05-13 13:06
 */
@Data

public class CourseInfoVo {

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
