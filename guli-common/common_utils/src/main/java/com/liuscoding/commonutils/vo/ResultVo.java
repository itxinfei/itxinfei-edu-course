package com.liuscoding.commonutils.vo;

import com.liuscoding.commonutils.result.IResultCode;
import com.liuscoding.commonutils.result.ResultCode;
import lombok.Data;

import java.util.HashMap;
import java.util.Map;

/**
 * @className: ResultVo
 * @description: 统一返回结果的类
 */

@Data
public class ResultVo {

    private Boolean success;

    private Integer code;

    private String message;

    private Map<String, Object> data = new HashMap<>();

    /**
     * 构造方法私有化
     */
    private ResultVo() {
    }

    /**
     * 成功的静态方法
     *
     * @return ResultVo
     */
    public static ResultVo ok() {
        ResultVo resultVo = new ResultVo();
        resultVo.setSuccess(true);
        resultVo.setCode(ResultCode.SUCCESS.getCode());
        resultVo.setMessage(ResultCode.SUCCESS.getMsg());
        return resultVo;
    }

    /**
     * 失败的静态方法
     *
     * @return ResultVo
     */
    public static ResultVo error() {
        ResultVo resultVo = new ResultVo();
        resultVo.setSuccess(false);
        resultVo.setCode(ResultCode.ERROR.getCode());
        resultVo.setMessage(ResultCode.ERROR.getMsg());
        return resultVo;
    }

    public ResultVo success(Boolean success) {
        this.setSuccess(success);
        return this;
    }

    public ResultVo message(String message) {
        this.setMessage(message);
        return this;
    }

    public ResultVo code(Integer code) {
        this.setCode(code);
        return this;
    }

    public ResultVo data(String key, Object value) {
        this.data.put(key, value);
        return this;
    }

    public ResultVo data(Map<String, Object> map) {
        this.setData(map);
        return this;
    }

    public ResultVo codeAndMessage(IResultCode resultCode) {
        this.setCode(resultCode.getCode());
        this.setMessage(resultCode.getMsg());
        return this;
    }

}
