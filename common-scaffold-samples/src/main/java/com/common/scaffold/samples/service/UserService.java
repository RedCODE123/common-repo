package com.common.scaffold.samples.service;

import com.common.scaffold.samples.mapper.UserMapper;
import com.common.scaffold.samples.model.UserDO;
import com.common.scaffold.samples.req.CreateUserHttpReq;
import com.common.scaffold.samples.req.UpdateUserHttpReq;
import com.common.scaffold.samples.vo.UserVO;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户服务层
 */
@Service
public class UserService {

    private final UserMapper userMapper;

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    /**
     * 根据ID获取用户
     */
    public UserVO getUserById(Long id) {
        UserDO userDO = userMapper.selectById(id);
        return convertToVO(userDO);
    }

    /**
     * 获取所有用户
     */
    public List<UserVO> getAllUsers() {
        List<UserDO> userDOList = userMapper.selectAll();
        return userDOList.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    /**
     * 创建用户
     */
    public UserVO createUser(CreateUserHttpReq req) {
        UserDO userDO = new UserDO();
        userDO.setUsername(req.getUsername());
        userDO.setPassword(encryptPassword(req.getPassword()));
        userDO.setNickname(req.getNickname());
        userDO.setEmail(req.getEmail());
        userDO.setPhone(req.getPhone());
        userDO.setStatus(1);
        Date now = new Date();
        userDO.setCreateTime(now);
        userDO.setUpdateTime(now);
        userDO.setCreateBy("system");
        userDO.setUpdateBy("system");

        userMapper.insert(userDO);
        return convertToVO(userDO);
    }

    /**
     * 更新用户
     */
    public UserVO updateUser(UpdateUserHttpReq req) {
        UserDO userDO = userMapper.selectById(req.getId());
        if (userDO == null) {
            throw new IllegalArgumentException("用户不存在");
        }

        if (req.getNickname() != null) {
            userDO.setNickname(req.getNickname());
        }
        if (req.getEmail() != null) {
            userDO.setEmail(req.getEmail());
        }
        if (req.getPhone() != null) {
            userDO.setPhone(req.getPhone());
        }
        if (req.getStatus() != null) {
            userDO.setStatus(req.getStatus());
        }
        userDO.setUpdateTime(new Date());
        userDO.setUpdateBy("system");

        userMapper.update(userDO);
        return convertToVO(userDO);
    }

    /**
     * 删除用户
     */
    public void deleteUser(Long id) {
        userMapper.deleteById(id);
    }

    /**
     * DO转VO
     */
    private UserVO convertToVO(UserDO userDO) {
        if (userDO == null) {
            return null;
        }
        UserVO vo = new UserVO();
        vo.setId(userDO.getId());
        vo.setUsername(userDO.getUsername());
        vo.setNickname(userDO.getNickname());
        vo.setEmail(userDO.getEmail());
        vo.setPhone(userDO.getPhone());
        vo.setStatus(userDO.getStatus());
        vo.setCreateTime(userDO.getCreateTime());
        vo.setUpdateTime(userDO.getUpdateTime());
        return vo;
    }

    /**
     * 简单的密码加密（示例，实际应使用BCrypt等）
     */
    private String encryptPassword(String password) {
        return "encrypted_" + password;
    }
}
