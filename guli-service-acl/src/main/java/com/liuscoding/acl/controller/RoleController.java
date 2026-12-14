package com.liuscoding.acl.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.liuscoding.acl.entity.Role;
import com.liuscoding.acl.service.RoleService;
import com.liuscoding.commonutils.vo.ResultVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author testjava
 * @since 2020-01-12
 */
@RestController
@RequestMapping("/admin/acl/role")
/*@CrossOrigin*/
public class RoleController {

    @Autowired
    private RoleService roleService;

    @GetMapping("{page}/{limit}")
    public ResultVo index(

            @PathVariable Long page,

            @PathVariable Long limit,
            Role role) {
        Page<Role> pageParam = new Page<>(page, limit);
        QueryWrapper<Role> wrapper = new QueryWrapper<>();
        if(!StringUtils.isEmpty(role.getRoleName())) {
            wrapper.like("role_name",role.getRoleName());
        }
        roleService.page(pageParam,wrapper);
        return ResultVo.ok().data("items", pageParam.getRecords()).data("total", pageParam.getTotal());
    }

    @GetMapping("get/{id}")
    public ResultVo get(@PathVariable String id) {
        Role role = roleService.getById(id);
        return ResultVo.ok().data("item", role);
    }

    @PostMapping("save")
    public ResultVo save(@RequestBody Role role) {
        roleService.save(role);
        return ResultVo.ok();
    }

    @PutMapping("update")
    public ResultVo updateById(@RequestBody Role role) {
        roleService.updateById(role);
        return ResultVo.ok();
    }

    @DeleteMapping("remove/{id}")
    public ResultVo remove(@PathVariable String id) {
        roleService.removeById(id);
        return ResultVo.ok();
    }

    @DeleteMapping("batchRemove")
    public ResultVo batchRemove(@RequestBody List<String> idList) {
        roleService.removeByIds(idList);
        return ResultVo.ok();
    }
}

