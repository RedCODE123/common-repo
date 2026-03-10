package com.common.scaffold.samples.controller;

import com.common.scaffold.common.response.CommonResponse;
import com.common.scaffold.samples.req.CreateUserHttpReq;
import com.common.scaffold.samples.req.UpdateUserHttpReq;
import com.common.scaffold.samples.service.UserService;
import com.common.scaffold.samples.vo.UserVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户管理控制器
 */
@Tag(name = "USER_MANAGE", description = "用户管理")
@RestController
@RequestMapping("/samples/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * 根据ID获取用户
     */
    @Operation(summary = "user_get")
    @GetMapping("/getUser")
    public CommonResponse<UserVO> getUser(@Parameter(description = "用户ID") @RequestParam Long id) {
        UserVO user = userService.getUserById(id);
        return CommonResponse.success(user);
    }

    /**
     * 获取所有用户
     */
    @Operation(summary = "user_list")
    @GetMapping("/listUsers")
    public CommonResponse<List<UserVO>> listUsers() {
        List<UserVO> users = userService.getAllUsers();
        return CommonResponse.success(users);
    }

    /**
     * 创建用户
     */
    @Operation(summary = "user_insert")
    @PostMapping("/createUser")
    public CommonResponse<UserVO> createUser(@RequestBody CreateUserHttpReq req) {
        UserVO user = userService.createUser(req);
        return CommonResponse.success(user);
    }

    /**
     * 更新用户
     */
    @Operation(summary = "user_update")
    @PostMapping("/updateUser")
    public CommonResponse<UserVO> updateUser(@RequestBody UpdateUserHttpReq req) {
        UserVO user = userService.updateUser(req);
        return CommonResponse.success(user);
    }

    /**
     * 删除用户
     */
    @Operation(summary = "user_delete")
    @PostMapping("/deleteUser")
    public CommonResponse<Void> deleteUser(@RequestParam Long id) {
        userService.deleteUser(id);
        return CommonResponse.success(null);
    }
}
