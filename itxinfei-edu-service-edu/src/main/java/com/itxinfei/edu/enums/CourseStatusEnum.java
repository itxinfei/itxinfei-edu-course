package com.itxinfei.edu.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author itxinfei（心飞为你飞）
 *
 * 课程状态
 */

@AllArgsConstructor
@Getter
public enum CourseStatusEnum {

    DRAFT("Draft"),

    NORMAL("Normal");

    private String desc;

}
