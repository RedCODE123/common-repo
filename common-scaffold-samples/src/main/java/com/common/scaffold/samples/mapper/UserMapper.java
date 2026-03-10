package com.common.scaffold.samples.mapper;

import com.common.scaffold.samples.model.UserDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户Mapper接口
 */
@Mapper
public interface UserMapper {

    /**
     * 根据ID查询用户
     * @param id 用户ID
     * @return 用户信息
     */
    UserDO selectById(@Param("id") Long id);

    /**
     * 根据用户名查询用户
     * @param username 用户名
     * @return 用户信息
     */
    UserDO selectByUsername(@Param("username") String username);

    /**
     * 查询所有用户
     * @return 用户列表
     */
    List<UserDO> selectAll();

    /**
     * 插入用户
     * @param user 用户信息
     * @return 影响行数
     */
    int insert(UserDO user);

    /**
     * 更新用户
     * @param user 用户信息
     * @return 影响行数
     */
    int update(UserDO user);

    /**
     * 删除用户
     * @param id 用户ID
     * @return 影响行数
     */
    int deleteById(@Param("id") Long id);
}
