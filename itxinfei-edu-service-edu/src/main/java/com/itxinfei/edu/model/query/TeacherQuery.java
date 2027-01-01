package com.itxinfei.edu.model.query;

import lombok.Data;

/**
 * @className: TeacherQuery
 * @description:
 * @author itxinfei（心飞为你飞）
 * @create: 2020-05-02 11:03
 */

@Data

public class TeacherQuery {

    private String name;

    private Integer level;

    /**
     * 注意，这里使用的是String类型，前端传过来的数据无需进行类型转换。
     */
    private String begin;

    private String end;
}
