package com.itxinfei.msm.controller;

import com.itxinfei.commonutils.result.ResultCode;
import com.itxinfei.commonutils.vo.ResultVo;
import com.itxinfei.msm.service.MsmService;
import com.itxinfei.msm.utils.RandomUtil;
import com.itxinfei.servicebase.exceptionhandler.exception.BusinessException;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * @className: MsmController
 * @description: 短信Controller
 * @author itxinfei（心飞为你飞）
 * @create: 2020-05-16 11:03
 */

@RestController
@RequestMapping("/msm")

@CrossOrigin
public class MsmController {
    private final MsmService msmService;
    private final StringRedisTemplate redisTemplate;

    public MsmController(MsmService msmService, StringRedisTemplate redisTemplate) {
        this.msmService = msmService;
        this.redisTemplate = redisTemplate;
    }

    @GetMapping("/send/{phone}")

    public ResultVo sendMsm(@PathVariable("phone") String phone){

        //从redis获取验证码，如果能获取的到直接返回
        String code = redisTemplate.opsForValue().get(phone);
        if (StringUtils.isNotBlank(code)){
           return ResultVo.ok().data("code",code);
        }
        //生成随机数，传递给阿里云进行发送
        code = RandomUtil.getFourBitRandom();

        Map<String,Object> param = new HashMap<>(16);
        param.put("code", code);

        boolean isSend = msmService.send(param,phone);
        if(!isSend){
            throw  BusinessException.from(ResultCode.VALID_CODE_SEND_FAIL);
        }
        //发送成功，把发送的验证码放到redis里面
        redisTemplate.opsForValue().set(phone,code,5, TimeUnit.MINUTES);
        return ResultVo.ok().data("code",code);
    }
}
