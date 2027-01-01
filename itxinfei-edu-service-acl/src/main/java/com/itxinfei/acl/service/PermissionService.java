package com.itxinfei.acl.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.acl.entity.Permission;

import java.util.List;

/**
 * <p>
 * 权限 服务类
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-12
 */
public interface PermissionService extends IService<Permission> {

    //获取全部菜单
    List<Permission> queryAllMenu();

    //根据角色获取菜单
    List<Permission> selectAllMenu(String roleId);

    //根据用户id获取用户菜单
    List<String> selectPermissionValueByUserId(String id);

    List<JSONObject> selectPermissionByUserId(String id);

    //递归删除菜单
    void removeChildById(String id);

    //给角色分配权限
    void saveRolePermissionRelationShip(String roleId, String[] permissionId);
}
