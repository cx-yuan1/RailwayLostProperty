package com.station.lostfound.controller;

import com.station.lostfound.common.Constants;
import com.station.lostfound.common.Result;
import com.station.lostfound.entity.User;
import com.station.lostfound.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

/**
 * 登录控制器
 */
@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    /**
     * 登录页面
     */
    @GetMapping("/login")
    public String loginPage(HttpSession session) {
        // 已登录则跳转首页
        if (session.getAttribute(Constants.SESSION_USER) != null) {
            return "redirect:/index";
        }
        return "login";
    }

    /**
     * 登录验证
     * @param username 用户名
     * @param password 密码
     * @param expectedRole 期望的角色（用于验证登录端是否匹配）
     * @param session HTTP会话
     * @return 登录结果
     */
    @PostMapping("/login")
    @ResponseBody
    public Result<User> login(@RequestParam String username,
                              @RequestParam String password,
                              @RequestParam(required = false) Integer expectedRole,
                              HttpSession session) {
        if (username == null || username.trim().isEmpty()) {
            return Result.error("请输入用户名");
        }
        if (password == null || password.trim().isEmpty()) {
            return Result.error("请输入密码");
        }
        
        User user = userService.login(username, password);
        if (user == null) {
            return Result.error("用户名或密码错误，或账号已被禁用");
        }
        
        // 验证登录端是否匹配用户角色
        if (expectedRole != null && !expectedRole.equals(user.getRole())) {
            String portalName = getPortalName(expectedRole);
            String userRoleName = getRoleName(user.getRole());
            return Result.error("您的账号是" + userRoleName + "，请从对应入口登录");
        }
        
        // 存入Session
        session.setAttribute(Constants.SESSION_USER, user);
        return Result.success("登录成功", user);
    }
    
    /**
     * 获取端名称
     */
    private String getPortalName(Integer role) {
        if (role == null) return "未知端";
        switch (role) {
            case Constants.Role.ADMIN: return "管理员端";
            case Constants.Role.STAFF: return "工作人员端";
            case Constants.Role.PASSENGER: return "旅客端";
            default: return "未知端";
        }
    }
    
    /**
     * 获取角色名称
     */
    private String getRoleName(Integer role) {
        if (role == null) return "未知角色";
        switch (role) {
            case Constants.Role.ADMIN: return "管理员";
            case Constants.Role.STAFF: return "工作人员";
            case Constants.Role.PASSENGER: return "旅客";
            default: return "未知角色";
        }
    }

    /**
     * 退出登录
     */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.removeAttribute(Constants.SESSION_USER);
        session.invalidate();
        return "redirect:/login";
    }

    /**
     * 注册页面
     */
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    /**
     * 用户注册
     */
    @PostMapping("/register")
    @ResponseBody
    public Result<Void> register(@RequestParam String username,
                                 @RequestParam String password,
                                 @RequestParam String realName,
                                 @RequestParam(required = false) String phone) {
        if (username == null || username.trim().isEmpty()) {
            return Result.error("请输入用户名");
        }
        if (password == null || password.length() < 6) {
            return Result.error("密码长度不能少于6位");
        }
        if (realName == null || realName.trim().isEmpty()) {
            return Result.error("请输入真实姓名");
        }
        
        // 检查用户名是否存在
        if (userService.findByUsername(username) != null) {
            return Result.error("用户名已存在");
        }
        
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRealName(realName);
        user.setPhone(phone);
        
        if (userService.register(user)) {
            return Result.success("注册成功，请登录", null);
        }
        return Result.error("注册失败，请稍后重试");
    }

    /**
     * 首页
     */
    @GetMapping({"/", "/index"})
    public String index(HttpSession session) {
        User user = (User) session.getAttribute(Constants.SESSION_USER);
        if (user == null) {
            return "redirect:/login";
        }
        // 根据角色跳转不同页面
        switch (user.getRole()) {
            case Constants.Role.ADMIN:
                return "redirect:/admin/index";
            case Constants.Role.STAFF:
                return "redirect:/staff/index";
            default:
                return "redirect:/public/index";
        }
    }
    
    /**
     * 无权限访问页面
     */
    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied";
    }
}
