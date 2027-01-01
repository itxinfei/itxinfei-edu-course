package com.itxinfei.edu.service;

import com.itxinfei.edu.entity.Video;
import com.baomidou.mybatisplus.spring.service.IService;

/**
 * <p>
 * 课程视频 服务类
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2020-05-10
 */
public interface VideoService extends IService<Video> {

    /**
     * 根据课程id删除视频
     * @param courseId
     */
    void deleteVideoByCourseId(String courseId);
}
