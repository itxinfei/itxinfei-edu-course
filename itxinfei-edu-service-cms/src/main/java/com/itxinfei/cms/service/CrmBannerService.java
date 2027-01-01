package com.itxinfei.cms.service;

import com.itxinfei.cms.entity.CrmBanner;
import com.baomidou.mybatisplus.spring.service.IService;

import java.util.List;

/**
 * <p>
 * 首页banner表 服务类
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2020-05-15
 */
public interface CrmBannerService extends IService<CrmBanner> {

    /**
     * 查询所有Banner
     * @return
     */
    List<CrmBanner> selectAllBanner();
}
