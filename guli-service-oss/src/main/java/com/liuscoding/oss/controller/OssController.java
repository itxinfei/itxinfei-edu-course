package com.liuscoding.oss.controller;

import com.liuscoding.commonutils.vo.ResultVo;
import com.liuscoding.oss.service.IOssService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * @className: OssController
 * @description:
 * @author: liusCoding
 * @create: 2020-05-09 16:16
 */

@RestController
@RequestMapping("/eduoss/file")
@CrossOrigin
public class OssController {

    private final IOssService ossService;

    public OssController(IOssService ossService) {
        this.ossService = ossService;
    }

    @PostMapping
    public ResultVo uploadOssFile( MultipartFile file){

        String url = ossService.uploadFileAvatar(file);
        return ResultVo.ok().data("url",url);
    }
}
