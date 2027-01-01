package com.itxinfei.cms;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * @className: CmsApplication
 * @description:
 * @author itxinfei（心飞为你飞）
 * @create: 2020-05-15 14:02
 */

@SpringBootApplication
@ComponentScan("com.itxinfei")
@MapperScan("com.itxinfei.cms.mapper")
public class CmsApplication {
    public static void main(String[] args) {
        SpringApplication.run(CmsApplication.class,args);
    }
}
