package com.station.lostfound.controller;

import com.station.lostfound.common.Constants;
import com.station.lostfound.common.Result;
import com.station.lostfound.entity.User;
import com.station.lostfound.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 用户管理控制器
 */
@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;
    
    @Value("${app.upload-path}")
    private String uploadPath;

    /**
     * 用户列表
     */
    @GetMapping("/list")
    public String list(@RequestParam(required = false) String username,
                       @RequestParam(required = false) Integer role,
                       @RequestParam(required = false) Integer status,
                       Model model) {
        User query = new User();
        query.setUsername(username);
        query.setRole(role);
        query.setStatus(status);
        
        List<User> users = userService.findList(query);
        model.addAttribute("users", users);
        model.addAttribute("username", username);
        model.addAttribute("role", role);
        model.addAttribute("status", status);
        return "admin/user-list";
    }

    /**
     * 添加用户页面
     */
    @GetMapping("/add")
    public String addPage() {
        return "admin/user-add";
    }

    /**
     * 添加用户
     */
    @PostMapping("/add")
    @ResponseBody
    public Result<Void> add(User user) {
        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            return Result.error("请输入用户名");
        }
        if (user.getPassword() == null || user.getPassword().length() < 6) {
            return Result.error("密码长度不能少于6位");
        }
        
        if (userService.add(user)) {
            return Result.success("添加成功", null);
        }
        return Result.error("添加失败，用户名可能已存在");
    }

    /**
     * 编辑用户页面
     */
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        User user = userService.findById(id);
        model.addAttribute("user", user);
        return "admin/user-edit";
    }

    /**
     * 更新用户
     */
    @PostMapping("/edit")
    @ResponseBody
    public Result<Void> edit(User user) {
        if (userService.update(user)) {
            return Result.success("更新成功", null);
        }
        return Result.error("更新失败");
    }

    /**
     * 删除用户
     */
    @PostMapping("/delete/{id}")
    @ResponseBody
    public Result<Void> delete(@PathVariable Long id, HttpSession session) {
        User currentUser = (User) session.getAttribute(Constants.SESSION_USER);
        if (currentUser.getId().equals(id)) {
            return Result.error("不能删除当前登录用户");
        }
        
        if (userService.delete(id)) {
            return Result.success("删除成功", null);
        }
        return Result.error("删除失败");
    }

    /**
     * 重置密码
     */
    @PostMapping("/resetPwd")
    @ResponseBody
    public Result<Void> resetPassword(@RequestParam Long id,
                                      @RequestParam String newPassword) {
        if (newPassword == null || newPassword.length() < 6) {
            return Result.error("密码长度不能少于6位");
        }
        
        if (userService.resetPassword(id, newPassword)) {
            return Result.success("密码重置成功", null);
        }
        return Result.error("密码重置失败");
    }

    /**
     * 修改密码页面
     */
    @GetMapping("/changePwd")
    public String changePwdPage() {
        return "common/change-pwd";
    }

    /**
     * 修改密码
     */
    @PostMapping("/changePwd")
    @ResponseBody
    public Result<Void> changePassword(@RequestParam String oldPassword,
                                       @RequestParam String newPassword,
                                       HttpSession session) {
        if (newPassword == null || newPassword.length() < 6) {
            return Result.error("新密码长度不能少于6位");
        }
        
        User user = (User) session.getAttribute(Constants.SESSION_USER);
        if (userService.changePassword(user.getId(), oldPassword, newPassword)) {
            return Result.success("密码修改成功，请重新登录", null);
        }
        return Result.error("原密码错误");
    }

    /**
     * 个人信息页面
     */
    @GetMapping("/profile")
    public String profilePage(HttpSession session, Model model) {
        User sessionUser = (User) session.getAttribute(Constants.SESSION_USER);
        // 从数据库获取最新用户信息
        User fullUser = userService.findById(sessionUser.getId());
        // 同步Session中的头像信息
        sessionUser.setAvatar(fullUser.getAvatar());
        session.setAttribute(Constants.SESSION_USER, sessionUser);
        model.addAttribute("user", fullUser);
        return "common/profile";
    }

    /**
     * 更新个人信息
     */
    @PostMapping("/profile")
    @ResponseBody
    public Result<Void> updateProfile(@RequestParam String realName,
                                      @RequestParam(required = false) String phone,
                                      @RequestParam(required = false) MultipartFile avatarFile,
                                      @RequestParam(required = false) String deleteAvatar,
                                      HttpSession session) {
        User sessionUser = (User) session.getAttribute(Constants.SESSION_USER);
        
        User updateUser = new User();
        updateUser.setId(sessionUser.getId());
        updateUser.setRealName(realName);
        updateUser.setPhone(phone);
        
        String newAvatarUrl = null;
        
        // 处理头像上传（优先处理上传）
        if (avatarFile != null && !avatarFile.isEmpty()) {
            System.out.println("收到头像文件: " + avatarFile.getOriginalFilename() + ", 大小: " + avatarFile.getSize());
            newAvatarUrl = uploadFile(avatarFile);
            if (newAvatarUrl != null) {
                updateUser.setAvatar(newAvatarUrl);
                System.out.println("头像URL设置为: " + newAvatarUrl);
            } else {
                System.err.println("头像上传失败");
            }
        } else if ("true".equals(deleteAvatar)) {
            // 删除头像（只有没上传新头像时才删除）
            updateUser.setAvatar("");
            newAvatarUrl = "";
            System.out.println("删除头像");
        } else {
            System.out.println("没有上传新头像，也没有删除头像");
        }
        
        boolean updateResult = userService.update(updateUser);
        System.out.println("数据库更新结果: " + updateResult);
        
        if (updateResult) {
            // 更新Session中的用户信息
            sessionUser.setRealName(realName);
            sessionUser.setPhone(phone);
            if (newAvatarUrl != null) {
                sessionUser.setAvatar(newAvatarUrl.isEmpty() ? null : newAvatarUrl);
            }
            session.setAttribute(Constants.SESSION_USER, sessionUser);
            return Result.success("更新成功", null);
        }
        return Result.error("更新失败");
    }
    
    /**
     * 上传文件
     */
    private String uploadFile(MultipartFile file) {
        try {
            String originalFilename = file.getOriginalFilename();
            String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
            String newFilename = java.util.UUID.randomUUID().toString() + suffix;
            
            // 构建相对路径 (相对于项目根目录)
            String projectPath = System.getProperty("user.dir");
            java.io.File uploadDir = new java.io.File(projectPath, uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }
            
            java.io.File destFile = new java.io.File(uploadDir, newFilename);
            file.transferTo(destFile);
            
            System.out.println("文件上传成功: " + destFile.getAbsolutePath());
            System.out.println("返回URL: /images/" + newFilename);
            
            return "/images/" + newFilename;
        } catch (Exception e) {
            System.err.println("文件上传失败: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}
