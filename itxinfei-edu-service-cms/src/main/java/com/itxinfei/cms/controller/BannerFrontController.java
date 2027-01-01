package com.itxinfei.cms.controller;

import com.itxinfei.cms.entity.CrmBanner;
import com.itxinfei.cms.service.CrmBannerService;
import com.itxinfei.commonutils.vo.ResultVo;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 首页banner表 前端控制器
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2020-05-15
 */
@RestController

@RequestMapping("/cms/bannerFront")
@CrossOrigin
public class BannerFrontController {
    private final CrmBannerService crmBannerService;

    public BannerFrontController(CrmBannerService crmBannerService) {
        this.crmBannerService = crmBannerService;
    }

    @GetMapping("/getAllBanner")
    public ResultVo getAllBanner(){
        List<CrmBanner> bannerList = crmBannerService.selectAllBanner();
        return ResultVo.ok().data("list",bannerList);
    }
}

