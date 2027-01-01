package com.itxinfei.statistics.schedule;

import com.itxinfei.statistics.service.StatisticsDailyService;
import com.itxinfei.statistics.utils.DateUtil;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * @className: Scheule
 * @description: 定时任务
 * @author itxinfei（心飞为你飞）
 * @create: 2020-05-19 09:12
 */

@Component
public class ScheduledTask {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(ScheduledTask.class);

    private final  StatisticsDailyService statisticsDailyService;

    public ScheduledTask(StatisticsDailyService statisticsDailyService) {
        this.statisticsDailyService = statisticsDailyService;
    }

    /**
     * 每隔5秒执行一次这个方法
     */
    // @Scheduled(cron = "0/5 * * * * ?")
    public void task(){
        log.info("task执行");
    }

    /**
     * 在每天凌晨一点，把前一天的数据进行数据查询添加
     */
    @Scheduled(cron = "0 0 1 * * ?")
    public void registerCountTask(){
        statisticsDailyService.countRegister(DateUtil.formatDate(DateUtil.addDays(new Date(),-1)));
    }
}
