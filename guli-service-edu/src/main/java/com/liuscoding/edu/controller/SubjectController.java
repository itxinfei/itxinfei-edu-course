package com.liuscoding.edu.controller;

import com.liuscoding.commonutils.result.ResultCode;
import com.liuscoding.commonutils.vo.ResultVo;
import com.liuscoding.edu.entity.subject.OneSubject;
import com.liuscoding.edu.enums.EduResultCode;
import com.liuscoding.edu.service.SubjectService;
import com.liuscoding.servicebase.exceptionhandler.exception.GuiException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

/**
 * <p>
 * 课程科目 前端控制器
 * </p>
 *
 * @author liusCoding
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

        file = Optional.ofNullable(file).orElseThrow(() -> GuiException.from(ResultCode.FILE_EMPTY));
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

