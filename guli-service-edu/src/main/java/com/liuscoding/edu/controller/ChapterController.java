package com.liuscoding.edu.controller;

import com.liuscoding.commonutils.result.ResultCode;
import com.liuscoding.commonutils.vo.ResultVo;
import com.liuscoding.edu.entity.Chapter;
import com.liuscoding.edu.enums.EduResultCode;
import com.liuscoding.edu.model.form.ChapterForm;
import com.liuscoding.edu.model.vo.ChapterVo;
import com.liuscoding.edu.service.ChapterService;
import com.liuscoding.servicebase.exceptionhandler.exception.GuiException;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 课程 前端控制器
 * </p>
 *
 * @author liusCoding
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
            throw GuiException.from(ResultCode.SAVE_ERROR);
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
            throw GuiException.from(ResultCode.UPDATE_ERROR);
        }
        return ResultVo.ok();

    }

    @DeleteMapping("/{chapterId}")
    public ResultVo deleteChapter(@PathVariable String chapterId) {
        chapterService.deleteChapter(chapterId);
        return ResultVo.ok();
    }

}

