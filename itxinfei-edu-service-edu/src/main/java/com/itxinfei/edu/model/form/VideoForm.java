package com.itxinfei.edu.model.form;

import lombok.Data;

import java.io.Serializable;

/**
 * @className: VideoForm
 * @description: 小节视频
 * @author itxinfei（心飞为你飞）
 * @create: 2020-05-13 17:35
 */

@Data
public class VideoForm implements Serializable {

    private String id;

    private String courseId;

    private String chapterId;

    private String title;

    private String videoSourceId;

    private String videoOriginalName;

    private Integer sort;

    private Long playCount;

    private Boolean isFree;

    private Float duration;

    private String status;

    private Long size;

}
