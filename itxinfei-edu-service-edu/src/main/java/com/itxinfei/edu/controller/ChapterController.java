package com.itxinfei.edu.controller;

import com.itxinfei.commonutils.result.ResultCode;
import com.itxinfei.commonutils.vo.ResultVo;
import com.itxinfei.edu.entity.Chapter;
import com.itxinfei.edu.enums.EduResultCode;
import com.itxinfei.edu.model.form.ChapterForm;
import com.itxinfei.edu.model.vo.ChapterVo;
import com.itxinfei.edu.service.ChapterService;
import com.itxinfei.servicebase.exceptionhandler.exception.BusinessException;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 课程 前端控制器
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2020-05-10
 */
@RestController
@RequestMapping("/edu/chapter")

//@CrossOrigin
public class ChapterController {

    private final ChapterService chapterService;

    public ChapterController(ChapterService chapterService) {
        this.chapterService = chapterService;
    }

    @GetMapping("/getChapterVideo/{courseId}")
    public ResultVo getChapterVideo(@PathVariable String courseId) {

        List<ChapterVo> chapterVoList = chapterService.getChapterVideoByCourseId(courseId);
        return ResultVo.ok().data("allChapterVideo", chapterVoList);
    }

    @PostMapping("/addChapter")
    public ResultVo addChapter(@RequestBody ChapterForm chapterForm) {
        Chapter chapter = new Chapter();
        BeanUtils.copyProperties(chapterForm, chapter);
        boolean saveResult = chapterService.save(chapter);
        if (!saveResult) {
            throw BusinessException.from(ResultCode.SAVE_ERROR);
        }
        return ResultVo.ok();
    }

    @GetMapping("getChapterInfo/{chapterId}")
    public ResultVo getChapterInfo(@PathVariable String chapterId) {
        Chapter chapter = chapterService.getById(chapterId);
        return ResultVo.ok().data("chapter", chapter);
    }

    @PutMapping("/updateChapter")
    public ResultVo updateChapter(@RequestBody ChapterForm chapterForm) {
        Chapter chapter = new Chapter();
        BeanUtils.copyProperties(chapterForm, chapter);
        boolean updateResult = chapterService.updateById(chapter);
        if (!updateResult) {
            throw BusinessException.from(ResultCode.UPDATE_ERROR);
        }
        return ResultVo.ok();

    }

    @DeleteMapping("/{chapterId}")
    public ResultVo deleteChapter(@PathVariable String chapterId) {
        chapterService.deleteChapter(chapterId);
        return ResultVo.ok();
    }

}

