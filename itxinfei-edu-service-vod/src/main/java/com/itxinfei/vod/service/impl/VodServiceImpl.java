package com.itxinfei.vod.service.impl;

import com.aliyuncs.DefaultAcsClient;
import com.aliyuncs.vod.model.v20170321.DeleteVideoRequest;
import com.itxinfei.commonutils.result.ResultCode;
import com.itxinfei.servicebase.exceptionhandler.exception.BusinessException;
import com.itxinfei.vod.constants.InitAliyunClient;
import com.itxinfei.vod.constants.VodConstants;
import com.itxinfei.vod.service.VodService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

/**
 * @className: VodServiceImpl
 * @description:
 * @author itxinfei（心飞为你飞）
 * @create: 2020-05-14 14:49
 */
@Service
public class VodServiceImpl implements VodService {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(VodServiceImpl.class);

    /**
     * 上传视频到阿里云
     *
     * @param file 视频文件
     * @return 视频id
     */
    @Override
    public String uploadVideoToAliyun(MultipartFile file) throws IOException {

        // NOTE: com.aliyun:aliyun-java-vod-upload:1.4.12 is not published in any public
        // Maven repository. Install the jar from Aliyun console first:
        //   mvn install:install-file -Dfile=aliyun-java-vod-upload-1.4.12.jar
        //     -DgroupId=com.aliyun -DartifactId=aliyun-java-vod-upload
        //     -Dversion=1.4.12 -Dpackaging=jar
        // then uncomment the dependency in itxinfei-edu-service-vod/pom.xml and restore this method.
        throw new UnsupportedOperationException(
                "aliyun-java-vod-upload 1.4.12 not installed in local maven repository");
    }

    /**
     * 批量删除阿里云视频
     *
     * @param videoIdList 多个视频id
     */
    @Override
    public void deleteBatch(List<String> videoIdList) {
        try {
            //初始化对象
            DefaultAcsClient client = InitAliyunClient.initVodClient(VodConstants.ACCESS_KEY_ID, VodConstants.ACCESS_KEY_SECRET);
            //创建删除视频request对象
            DeleteVideoRequest request = new DeleteVideoRequest();

            //videoIdList值转换成 1,2,3
            String videoIds = StringUtils.join(videoIdList.toArray(), ",");

            //向request设置视频id
            request.setVideoIds(videoIds);
            //调用初始化对象的方法实现删除
            client.getAcsResponse(request);
        }catch(Exception e) {
            log.error("批量删除阿里云视频失败", e);
            throw BusinessException.from(ResultCode.DELETE_ERROR);
        }
    }

//    public static void main(String[] args) {
//        List<String> list = new ArrayList<>();
//        list.add("11");
//        list.add("22");
//        list.add("33");
//        // 11,22,33
//       // String join = StringUtils.join(list.toArray(), ",");
//
//        String join = list.stream().collect(Collectors.joining(","));
//        System.out.println(join);
//    }
}
