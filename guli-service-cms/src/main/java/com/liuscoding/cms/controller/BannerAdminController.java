package com.liuscoding.cms.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.liuscoding.cms.entity.CrmBanner;
import com.liuscoding.cms.service.CrmBannerService;
import com.liuscoding.commonutils.vo.ResultVo;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 首页banner表 前端控制器
 * </p>
 *
 * @author liusCoding
 * @since 2020-05-15
 */
@RestController

@RequestMapping("/cms/crmAdmin")
@CrossOrigin
public class BannerAdminController {
    private final CrmBannerService crmBannerService;

    public BannerAdminController(CrmBannerService crmBannerService) {
        this.crmBannerService = crmBannerService;
    }

    @GetMapping("/pageBanner/{page}/{size}")

    public ResultVo pageBanner(@PathVariable("page") Integer page,@PathVariable("size") Long size){
        Page<CrmBanner> pageBanner = new Page<>(page, size);
        crmBannerService.page(pageBanner, null);
        return ResultVo.ok().data("item",pageBanner.getRecords()).data("total",pageBanner.getTotal());
    }

    @PostMapping("/addBanner")
    public ResultVo addBanner(@RequestBody CrmBanner crmBanner){
        crmBannerService.save(crmBanner);
        return ResultVo.ok();
    }

    @PutMapping("/updateBanner")
    public ResultVo updateBanner(@RequestBody CrmBanner crmBanner){
        crmBannerService.updateById(crmBanner);
        return ResultVo.ok();
    }

    @DeleteMapping("/remove/{id}")
    public ResultVo removeBanner(@PathVariable String id){
        crmBannerService.removeById(id);
        return ResultVo.ok();
    }

}

