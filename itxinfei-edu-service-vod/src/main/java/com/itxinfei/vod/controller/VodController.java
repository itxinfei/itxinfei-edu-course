package com.itxinfei.vod.controller;

import com.aliyuncs.DefaultAcsClient;
import com.aliyuncs.exceptions.ClientException;
import com.aliyuncs.vod.model.v20170321.DeleteVideoRequest;
import com.aliyuncs.vod.model.v20170321.GetVideoPlayAuthRequest;
import com.aliyuncs.vod.model.v20170321.GetVideoPlayAuthResponse;
import com.itxinfei.commonutils.result.ResultCode;
import com.itxinfei.commonutils.vo.ResultVo;
import com.itxinfei.servicebase.exceptionhandler.exception.BusinessException;
import com.itxinfei.vod.constants.InitAliyunClient;
import com.itxinfei.vod.constants.VodConstants;
import com.itxinfei.vod.service.VodService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

/**
 * @className: VodController
 * @description:
 * @author itxinfei（心飞为你飞）
 * @create: 2020-05-14 14:45
 */

@RestController
@RequestMapping("/eduvod/video")
@CrossOrigin
public class VodController {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(VodController.class);

    private final VodService vodService;

    public VodController(VodService vodService) {
        this.vodService = vodService;
    }

    @PostMapping("/uploadAliyunVideo")
    public ResultVo uploadAliyunVideo(MultipartFile file) throws IOException {
        Optional.ofNullable(file).orElseThrow(()-> BusinessException.from(ResultCode.FILE_EMPTY));
        String videoId = vodService.uploadVideoToAliyun(file);
        return ResultVo.ok().data("videoId",videoId);
    }

    @DeleteMapping("/removeAliyunVideo/{id}")
    public ResultVo removeAliyunVideo(@PathVariable String id){
        //初始化阿里云客户端对象
        DefaultAcsClient client = InitAliyunClient.initVodClient(VodConstants.ACCESS_KEY_ID, VodConstants.ACCESS_KEY_SECRET);

        //创建删除视频的request对象
        DeleteVideoRequest deleteVideoRequest = new DeleteVideoRequest();
        deleteVideoRequest.setVideoIds(id);
        try {
            client.getAcsResponse(deleteVideoRequest);
        } catch (ClientException e) {
            log.error("删除阿里云视频失败", e);
            throw BusinessException.from(ResultCode.DELETE_ERROR);
        }

        return ResultVo.ok();
    }

    @DeleteMapping("/deleteBatch")
    public ResultVo deleteBatch(@RequestParam("videoIdList") List<String> videoIdList){
        vodService.deleteBatch(videoIdList);
        return ResultVo.ok();
    }

    @GetMapping("/getPlayAuth/{id}")
    public ResultVo getPlayAuth(@PathVariable String id ){

        //创建初始化对象
        DefaultAcsClient client = InitAliyunClient.initVodClient(VodConstants.ACCESS_KEY_ID, VodConstants.ACCESS_KEY_SECRET);

        //创建获取凭证的request和response对象
        GetVideoPlayAuthRequest authRequest = new GetVideoPlayAuthRequest();

        //向authRequest设置视频id
        authRequest.setVideoId(id);

        //调用方法得到凭证
        GetVideoPlayAuthResponse acsResponse = null;
        try {
            acsResponse = client.getAcsResponse(authRequest);
        } catch (ClientException e) {
            log.error("获取视频播放凭证失败", e);
            throw BusinessException.from(ResultCode.GET_PLAYAUTH_FAIL);
        }
        String playAuth = acsResponse.getPlayAuth();

        return ResultVo.ok().data("playAuth",playAuth);
    }
}
