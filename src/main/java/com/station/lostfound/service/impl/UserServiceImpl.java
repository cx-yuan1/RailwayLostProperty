package com.station.lostfound.service.impl;

import com.station.lostfound.common.Constants;
import com.station.lostfound.entity.User;
import com.station.lostfound.mapper.UserMapper;
import com.station.lostfound.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户服务实现类
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User login(String username, String password) {
        User user = userMapper.findByUsername(username);
        if (user == null) {
            return null;
        }
        // 验证密码（明文比对）
        if (!password.equals(user.getPassword())) {
            return null;
        }
        // 验证状态
        if (user.getStatus() != Constants.UserStatus.ENABLED) {
            return null;
        }
        // 清除密码后返回
        user.setPassword(null);
        return user;
    }

    @Override
    public boolean register(User user) {
        // 检查用户名是否存在
        if (userMapper.findByUsername(user.getUsername()) != null) {
            return false;
        }
        // 明文存储密码
        // 设置默认角色为旅客
        user.setRole(Constants.Role.PASSENGER);
        user.setStatus(Constants.UserStatus.ENABLED);
        return userMapper.insert(user) > 0;
    }

    @Override
    public User findById(Long id) {
        return userMapper.findById(id);
    }

    @Override
    public User findByUsername(String username) {
        return userMapper.findByUsername(username);
    }

    @Override
    public List<User> findList(User user) {
        return userMapper.findList(user);
    }

    @Override
    public boolean add(User user) {
        // 检查用户名是否存在
        if (userMapper.findByUsername(user.getUsername()) != null) {
            return false;
        }
        // 明文存储密码
        if (user.getStatus() == null) {
            user.setStatus(Constants.UserStatus.ENABLED);
        }
        return userMapper.insert(user) > 0;
    }

    @Override
    public boolean update(User user) {
        // 不更新密码
        user.setPassword(null);
        return userMapper.update(user) > 0;
    }

    @Override
    public boolean delete(Long id) {
        return userMapper.deleteById(id) > 0;
    }

    @Override
    public boolean resetPassword(Long id, String newPassword) {
        User user = new User();
        user.setId(id);
        user.setPassword(newPassword);
        return userMapper.update(user) > 0;
    }

    @Override
    public boolean changePassword(Long id, String oldPassword, String newPassword) {
        User user = userMapper.findById(id);
        if (user == null) {
            return false;
        }
        // 验证旧密码（明文比对）
        if (!oldPassword.equals(user.getPassword())) {
            return false;
        }
        // 更新新密码（明文存储）
        User updateUser = new User();
        updateUser.setId(id);
        updateUser.setPassword(newPassword);
        return userMapper.update(updateUser) > 0;
    }
}
