package com.itxinfei.edu.controller;

import com.itxinfei.commonutils.result.ResultCode;
import com.itxinfei.commonutils.vo.ResultVo;
import com.itxinfei.edu.entity.subject.OneSubject;
import com.itxinfei.edu.enums.EduResultCode;
import com.itxinfei.edu.service.SubjectService;
import com.itxinfei.servicebase.exceptionhandler.exception.BusinessException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

/**
 * <p>
 * 课程科目 前端控制器
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2020-05-10
 */
@RestController
@RequestMapping("/edu/subject")
//@CrossOrigin

public class SubjectController {

    private final SubjectService subjectService;

    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    @PostMapping("/addSubject")

    public ResultVo addSubject(MultipartFile file){

        file = Optional.ofNullable(file).orElseThrow(() -> BusinessException.from(ResultCode.FILE_EMPTY));
        //上传过来的excel文件
        subjectService.saveSubject(file,subjectService);
        return ResultVo.ok();
    }

    @GetMapping("/findAllSubject")
    public ResultVo findAllSubject(){
        List<OneSubject> allOneAndTwoSubject = subjectService.getAllOneAndTwoSubject();

        return ResultVo.ok().data("items",allOneAndTwoSubject);
    }

}

