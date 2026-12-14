package com.liuscoding.acl.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.liuscoding.acl.entity.User;
import com.liuscoding.acl.service.RoleService;
import com.liuscoding.acl.service.UserService;
import com.liuscoding.commonutils.MD5;
import com.liuscoding.commonutils.vo.ResultVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 用户表 前端控制器
 * </p>
 *
 * @author testjava
 * @since 2020-01-12
 */
@RestController
@RequestMapping("/admin/acl/user")
/*@CrossOrigin*/
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;

    @GetMapping("{page}/{limit}")
    public ResultVo index(

            @PathVariable Long page,

            @PathVariable Long limit,

                    User userQueryVo) {
        Page<User> pageParam = new Page<>(page, limit);
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        if(!StringUtils.isEmpty(userQueryVo.getUsername())) {
            wrapper.like("username",userQueryVo.getUsername());
        }

        IPage<User> pageModel = userService.page(pageParam, wrapper);
        return ResultVo.ok().data("items", pageModel.getRecords()).data("total", pageModel.getTotal());
    }

    @PostMapping("save")
    public ResultVo save(@RequestBody User user) {
        user.setPassword(MD5.encrypt(user.getPassword()));
        userService.save(user);
        return ResultVo.ok();
    }

    @PutMapping("update")
    public ResultVo updateById(@RequestBody User user) {
        userService.updateById(user);
        return ResultVo.ok();
    }

    @DeleteMapping("remove/{id}")
    public ResultVo remove(@PathVariable String id) {
        userService.removeById(id);
        return ResultVo.ok();
    }

    @DeleteMapping("batchRemove")
    public ResultVo batchRemove(@RequestBody List<String> idList) {
        userService.removeByIds(idList);
        return ResultVo.ok();
    }

    @GetMapping("/toAssign/{userId}")
    public ResultVo toAssign(@PathVariable String userId) {
        Map<String, Object> roleMap = roleService.findRoleByUserId(userId);
        return ResultVo.ok().data(roleMap);
    }

    @PostMapping("/doAssign")
    public ResultVo doAssign(@RequestParam String userId,@RequestParam String[] roleId) {
        roleService.saveUserRoleRealtionShip(userId,roleId);
        return ResultVo.ok();
    }
}

