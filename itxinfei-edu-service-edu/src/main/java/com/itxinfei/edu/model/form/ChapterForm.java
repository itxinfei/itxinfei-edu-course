package com.itxinfei.edu.model.form;

import lombok.Data;

import java.io.Serializable;

/**
 * @className: ChapterForm
 * @description:
 * @author itxinfei（心飞为你飞）
 * @create: 2020-05-13 15:42
 */

@Data
public class ChapterForm implements Serializable {

    private String id;

    private String courseId;

    private String title;

    private Integer sort;
}
