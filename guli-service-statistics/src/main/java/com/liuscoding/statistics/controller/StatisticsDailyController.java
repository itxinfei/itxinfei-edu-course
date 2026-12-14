package com.liuscoding.statistics.controller;

import com.liuscoding.commonutils.vo.ResultVo;
import com.liuscoding.statistics.service.StatisticsDailyService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * <p>
 * 网站统计日数据 前端控制器
 * </p>
 *
 * @author liusCoding
 * @since 2020-05-19
 */
@RestController
@RequestMapping("/statistics")
@CrossOrigin

public class StatisticsDailyController {
    private final StatisticsDailyService statisticsDailyService;

    public StatisticsDailyController(StatisticsDailyService statisticsDailyService) {
        this.statisticsDailyService = statisticsDailyService;
    }

    @GetMapping("/countRegister/{day}")
    public ResultVo countRegister(@PathVariable String day){
        statisticsDailyService.countRegister(day);
        return ResultVo.ok();
    }

    @GetMapping("/showData/{type}/{begin}/{end}")
    public ResultVo showData(@PathVariable String type,@PathVariable String begin,
                             @PathVariable String end){
       Map<String,Object> resultMap = statisticsDailyService.showData(type,begin,end);

       return ResultVo.ok().data(resultMap);
    }
}

