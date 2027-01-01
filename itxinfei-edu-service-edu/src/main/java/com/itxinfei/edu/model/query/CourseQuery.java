package com.itxinfei.edu.model.query;

import lombok.Data;

/**
 * @className: CourseQuery
 * @description: 课程查询对象
 * @author itxinfei（心飞为你飞）
 * @create: 2020-05-17 11:25
 */

@Data
public class CourseQuery {

    private String title;

    private String teacherId;

    private String subjectParentId;

    private String subjectId;

    private String buyCountSort;

    private String gmtCreateSort;

    private String priceSort;
}
