package com.itxinfei.edu.controller;

import com.itxinfei.commonutils.result.ResultCode;
import com.itxinfei.commonutils.vo.ResultVo;
import com.itxinfei.edu.client.VodClient;
import com.itxinfei.edu.entity.Video;
import com.itxinfei.edu.enums.EduResultCode;
import com.itxinfei.edu.model.form.VideoForm;
import com.itxinfei.edu.service.VideoService;
import com.itxinfei.servicebase.exceptionhandler.exception.BusinessException;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 课程视频 前端控制器
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2020-05-10
 */
@RestController
@RequestMapping("/edu/video")
//@CrossOrigin

public class VideoController {

    private final VideoService videoService;

    private final VodClient vodClient;

    public VideoController(VideoService videoService, VodClient vodClient) {
        this.videoService = videoService;
        this.vodClient = vodClient;
    }

    @PostMapping("/addVideo")
    public ResultVo addVideo(@RequestBody VideoForm videoForm){
        Video video = new Video();
        BeanUtils.copyProperties(videoForm,video);

        boolean saveResult = videoService.save(video);
        if (!saveResult){
            throw BusinessException.from(ResultCode.SAVE_ERROR);
        }
        return  ResultVo.ok();
    }

    @PutMapping("/updateVideo")
    public ResultVo updateVideo(@RequestBody VideoForm videoForm){
        Video video = new Video();
        BeanUtils.copyProperties(videoForm,video);

        boolean updateResult = videoService.updateById(video);
        if (!updateResult){
            throw BusinessException.from(ResultCode.UPDATE_ERROR);
        }
        return  ResultVo.ok();
    }

    @GetMapping("/{id}")
    public ResultVo getVideoById(@PathVariable String id){
        Video video = videoService.getById(id);
        return ResultVo.ok().data("video",video);
    }

    @DeleteMapping("/{id}")
    /**
     * 删除小节，同时删除对应的阿里云视频
     */
    public ResultVo deleteVideo(@PathVariable  String id){

        //1.根据小节id获取视频id，调用方法实现删除
        Video video = videoService.getById(id);
        String videoSourceId = video.getVideoSourceId();

        if(StringUtils.isNotBlank(videoSourceId)){
            //根据视频id  远程调用实现视频删除
            ResultVo resultVo = vodClient.removeAliyunVideo(videoSourceId);
            if(resultVo.getCode().equals(ResultCode.ERROR.getCode())){
                throw BusinessException.from(ResultCode.ERROR);
            }
        }

        //2.删除小节
        videoService.removeById(id);
        return ResultVo.ok();
    }
}

