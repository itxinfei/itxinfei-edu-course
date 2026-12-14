package com.liuscoding.acl.controller;

import com.liuscoding.acl.entity.Permission;
import com.liuscoding.acl.service.PermissionService;
import com.liuscoding.commonutils.vo.ResultVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 权限 菜单管理
 * </p>
 *
 * @author testjava
 * @since 2020-01-12
 */
@RestController
@RequestMapping("/admin/acl/permission")
/*@CrossOrigin*/
public class PermissionController {

    @Autowired
    private PermissionService permissionService;

    //获取全部菜单

    @GetMapping
    public ResultVo indexAllPermission() {
        List<Permission> list =  permissionService.queryAllMenuGuli();
        return ResultVo.ok().data("children",list);
    }

    @DeleteMapping("remove/{id}")
    public ResultVo remove(@PathVariable String id) {
        permissionService.removeChildByIdGuli(id);
        return ResultVo.ok();
    }

    @PostMapping("/doAssign")
    public ResultVo doAssign(String roleId,String[] permissionId) {
        permissionService.saveRolePermissionRealtionShipGuli(roleId,permissionId);
        return ResultVo.ok();
    }

    @GetMapping("toAssign/{roleId}")
    public ResultVo toAssign(@PathVariable String roleId) {
        List<Permission> list = permissionService.selectAllMenu(roleId);
        return ResultVo.ok().data("children", list);
    }

    @PostMapping("save")
    public ResultVo save(@RequestBody Permission permission) {
        permissionService.save(permission);
        return ResultVo.ok();
    }

    @PutMapping("update")
    public ResultVo updateById(@RequestBody Permission permission) {
        permissionService.updateById(permission);
        return ResultVo.ok();
    }

}

