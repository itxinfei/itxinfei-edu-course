package com.itxinfei.order.controller;

import com.itxinfei.commonutils.result.ResultCode;
import com.itxinfei.commonutils.vo.ResultVo;
import com.itxinfei.order.service.PayLogService;
import com.itxinfei.servicebase.exceptionhandler.exception.BusinessException;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

/**
 * <p>
 * 支付日志表 前端控制器
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2020-05-18
 */
@RestController
@RequestMapping("/order/pay")
@CrossOrigin
public class PayLogController {
    private final PayLogService payLogService;

    public PayLogController(PayLogService payLogService) {
        this.payLogService = payLogService;
    }

    @GetMapping("/createNative/{orderNo}")
    public ResultVo createWxNativePay(@PathVariable String orderNo){
        //返回的信息包括二维码地址，还需要其他的信息

        Map<String,Object> map = payLogService.createWxNativePay(orderNo);
        return ResultVo.ok().data(map);
    }

    @GetMapping("/queryPayStatus/{orderNo}")
    public ResultVo queryPayStatus(@PathVariable String orderNo){
        Optional.ofNullable(orderNo).orElseThrow(()-> BusinessException.from(ResultCode.PARAMS_ERROR));
       Map<String,String> map =  payLogService.queryPayStatus(orderNo);

       if(CollectionUtils.isEmpty(map)){
           return ResultVo.error().message("支付出错了");
       }

       //如果返回的map不为空，通过map获取订单内容
       if("SUCCESS".equals(map.get("trade_state"))){
           //添加记录到支付表，更新订单表订单状态
           payLogService.updateOrderStatus(map);
           return ResultVo.ok().message("支付成功");
       }
        return ResultVo.ok().code(25000).message("支付中");
    }

}

