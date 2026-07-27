package com.station.lostfound.controller;

import com.station.lostfound.common.Constants;
import com.station.lostfound.common.Result;
import com.station.lostfound.entity.FoundItem;
import com.station.lostfound.entity.User;
import com.station.lostfound.service.FoundItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * 捡拾物品控制器
 */
@Controller
@RequestMapping("/found")
public class FoundItemController {

    @Autowired
    private FoundItemService foundItemService;

    @Value("${app.upload-path}")
    private String uploadPath;

    /**
     * 物品列表页面
     */
    @GetMapping("/list")
    public String list(@RequestParam(required = false) String category,
                       @RequestParam(required = false) String itemName,
                       @RequestParam(required = false) Integer status,
                       @RequestParam(required = false) Long locationId,
                       Model model) {
        Map<String, Object> params = new HashMap<>();
        params.put("category", category);
        params.put("itemName", itemName);
        params.put("status", status);
        params.put("locationId", locationId);
        
        List<FoundItem> items = foundItemService.findList(params);
        model.addAttribute("items", items);
        model.addAttribute("category", category);
        model.addAttribute("itemName", itemName);
        model.addAttribute("status", status);
        model.addAttribute("locationId", locationId);
        return "staff/found-list";
    }

    /**
     * 添加物品页面
     */
    @GetMapping("/add")
    public String addPage() {
        return "staff/found-add";
    }

    /**
     * 添加物品
     */
    @PostMapping("/add")
    @ResponseBody
    public Result<Void> add(FoundItem item,
                            @RequestParam(required = false) MultipartFile imageFile,
                            HttpSession session) {
        User user = (User) session.getAttribute(Constants.SESSION_USER);
        item.setFinderId(user.getId());
        
        // 处理图片上传
        if (imageFile != null && !imageFile.isEmpty()) {
            String imageUrl = uploadFile(imageFile);
            if (imageUrl != null) {
                item.setImageUrl(imageUrl);
            }
        }
        
        if (item.getFoundTime() == null) {
            item.setFoundTime(LocalDateTime.now());
        }
        
        if (foundItemService.add(item)) {
            return Result.success("添加成功", null);
        }
        return Result.error("添加失败");
    }

    /**
     * 编辑物品页面
     */
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        FoundItem item = foundItemService.findById(id);
        if (item == null) {
            return "redirect:/found/list";
        }
        model.addAttribute("item", item);
        return "staff/found-edit";
    }

    /**
     * 更新物品
     */
    @PostMapping("/edit")
    @ResponseBody
    public Result<Void> edit(FoundItem item,
                             @RequestParam(required = false) MultipartFile imageFile) {
        // 处理图片上传
        if (imageFile != null && !imageFile.isEmpty()) {
            String imageUrl = uploadFile(imageFile);
            if (imageUrl != null) {
                item.setImageUrl(imageUrl);
            }
        }
        
        if (foundItemService.update(item)) {
            return Result.success("更新成功", null);
        }
        return Result.error("更新失败");
    }

    /**
     * 删除物品
     */
    @PostMapping("/delete/{id}")
    @ResponseBody
    public Result<Void> delete(@PathVariable Long id) {
        if (foundItemService.delete(id)) {
            return Result.success("删除成功", null);
        }
        return Result.error("删除失败");
    }

    /**
     * 更新物品状态
     */
    @PostMapping("/updateStatus")
    @ResponseBody
    public Result<Void> updateStatus(@RequestParam Long id, @RequestParam Integer status) {
        if (foundItemService.updateStatus(id, status)) {
            return Result.success("状态更新成功", null);
        }
        return Result.error("状态更新失败");
    }

    /**
     * 物品详情
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        FoundItem item = foundItemService.findById(id);
        model.addAttribute("item", item);
        return "staff/found-detail";
    }

    /**
     * 上传图片接口（供前端AJAX调用）
     */
    @PostMapping("/upload")
    @ResponseBody
    public Result<String> upload(@RequestParam("file") MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return Result.error("请选择文件");
        }
        String imageUrl = uploadFile(file);
        if (imageUrl != null) {
            return Result.success(imageUrl);
        }
        return Result.error("上传失败");
    }

    /**
     * 上传文件
     */
    private String uploadFile(MultipartFile file) {
        try {
            String originalFilename = file.getOriginalFilename();
            String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
            String newFilename = UUID.randomUUID().toString() + suffix;
            
            // 构建相对路径 (相对于项目根目录)
            String projectPath = System.getProperty("user.dir");
            File uploadDir = new File(projectPath, uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }
            
            File destFile = new File(uploadDir, newFilename);
            file.transferTo(destFile);
            
            System.out.println("文件上传成功: " + destFile.getAbsolutePath());
            
            return "/images/" + newFilename;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
