package com.itxinfei.servicebase.exceptionhandler;

import com.itxinfei.commonutils.result.ResultCode;
import com.itxinfei.commonutils.vo.ResultVo;
import com.itxinfei.servicebase.exceptionhandler.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.IOException;

/**
 * @className: GlobalExceptionHandler
 * @description: 全局异常处理
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    /**
     * 指定出现什么异常执行这个方法
     */
    @ExceptionHandler(Exception.class)
    public ResultVo error(Exception e) {
        log.error("服务器内部异常", e);
        return ResultVo.error().message("服务器又耍流氓了..");
    }

    /**
     * 自定义异常处理
     *
     * @param e
     * @return ResultVo
     */
    @ExceptionHandler(BusinessException.class)
    public ResultVo error(BusinessException e) {
        log.error("异常信息：{}", e);
        return ResultVo.error().code(e.getCode()).message(e.getMsg());
    }

    @ExceptionHandler(IOException.class)
    public ResultVo error(IOException e) {
        log.error("异常信息", e);
        throw BusinessException.from(ResultCode.UPLOAD_FILE_ERROR);
    }
}
