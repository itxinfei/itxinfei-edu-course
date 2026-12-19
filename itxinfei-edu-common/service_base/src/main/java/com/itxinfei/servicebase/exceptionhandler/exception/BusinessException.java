package com.itxinfei.servicebase.exceptionhandler.exception;

import com.itxinfei.commonutils.result.ResultCode;
import lombok.Data;

/**
 * @className: BusinessException
 * @description: 自定义异常处理
 */

@Data
public class BusinessException extends RuntimeException {

    private Integer code;

    private String msg;

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    private BusinessException(Integer code, String msg) {
        super(msg);
        this.code = code;
        this.msg = msg;
    }

    private BusinessException(String msg) {
        super(msg);
        this.msg = msg;
    }

    public static BusinessException from(ResultCode resultCode) {
        return new BusinessException(resultCode.getCode(), resultCode.getMsg());
    }

    public static BusinessException from(String msg) {
        return new BusinessException(msg);
    }

    @Override
    public String toString() {
        return "BusinessException{" +
                "code=" + code +
                ", msg='" + msg + '\'' +
                '}';
    }

}
