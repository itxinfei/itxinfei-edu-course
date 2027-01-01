package com.itxinfei.edu.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.edu.entity.Subject;
import com.itxinfei.edu.entity.subject.OneSubject;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 课程科目 服务类
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2020-05-10
 */
public interface SubjectService extends IService<Subject> {

    /**
     * 保存科目
     * @param file  xlsx文件
     * @param  subjectService 科目service
     */
    void saveSubject(MultipartFile file,SubjectService subjectService);

    /**
     *   查询所有一级分类和二级分类
     * @return 所有分类
     */
    List<OneSubject> getAllOneAndTwoSubject();

}
