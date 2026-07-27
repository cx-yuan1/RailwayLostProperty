package com.station.lostfound.controller;

import com.station.lostfound.common.Constants;
import com.station.lostfound.common.Result;
import com.station.lostfound.entity.FoundItem;
import com.station.lostfound.entity.LostItem;
import com.station.lostfound.entity.User;
import com.station.lostfound.service.FoundItemService;
import com.station.lostfound.service.LostItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 遗失物品控制器
 */
@Controller
@RequestMapping("/lost")
public class LostItemController {

    @Autowired
    private LostItemService lostItemService;
    
    @Autowired
    private FoundItemService foundItemService;

    /**
     * 遗失申报列表页面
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
        
        List<LostItem> items = lostItemService.findList(params);
        model.addAttribute("items", items);
        model.addAttribute("category", category);
        model.addAttribute("itemName", itemName);
        model.addAttribute("status", status);
        model.addAttribute("locationId", locationId);
        return "staff/lost-list";
    }

    /**
     * 我的遗失申报
     */
    @GetMapping("/my")
    public String myList(HttpSession session, Model model) {
        User user = (User) session.getAttribute(Constants.SESSION_USER);
        List<LostItem> items = lostItemService.findByReporterId(user.getId());
        model.addAttribute("items", items);
        return "public/my-lost";
    }

    /**
     * 添加遗失申报页面
     */
    @GetMapping("/add")
    public String addPage() {
        return "public/lost-add";
    }

    /**
     * 添加遗失申报
     */
    @PostMapping("/add")
    @ResponseBody
    public Result<Void> add(LostItem item, HttpSession session) {
        User user = (User) session.getAttribute(Constants.SESSION_USER);
        item.setReporterId(user.getId());
        
        if (item.getLostTime() == null) {
            item.setLostTime(LocalDateTime.now());
        }
        
        if (lostItemService.add(item)) {
            return Result.success("申报成功", null);
        }
        return Result.error("申报失败");
    }

    /**
     * 遗失申报详情
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        LostItem item = lostItemService.findById(id);
        model.addAttribute("item", item);
        return "public/lost-detail";
    }

    /**
     * 更新遗失申报状态
     */
    @PostMapping("/updateStatus")
    @ResponseBody
    public Result<Void> updateStatus(@RequestParam Long id, @RequestParam Integer status) {
        if (lostItemService.updateStatus(id, status)) {
            return Result.success("状态更新成功", null);
        }
        return Result.error("状态更新失败");
    }

    /**
     * 关闭遗失申报
     */
    @PostMapping("/close/{id}")
    @ResponseBody
    public Result<Void> close(@PathVariable Long id) {
        if (lostItemService.updateStatus(id, Constants.LostItemStatus.CLOSED)) {
            return Result.success("已关闭申报", null);
        }
        return Result.error("操作失败");
    }

    /**
     * 获取可匹配的捡拾物品列表（状态为已存储且未被匹配的）
     */
    @GetMapping("/matchable-items")
    @ResponseBody
    public Result<List<FoundItem>> getMatchableItems(@RequestParam(required = false) String category) {
        Map<String, Object> params = new HashMap<>();
        params.put("status", Constants.FoundItemStatus.STORED);  // 已存储状态
        if (category != null && !category.isEmpty()) {
            params.put("category", category);
        }
        List<FoundItem> items = foundItemService.findList(params);
        return Result.success("查询成功", items);
    }

    /**
     * 匹配捡拾物品
     */
    @PostMapping("/match")
    @ResponseBody
    public Result<Void> match(@RequestParam Long lostId, @RequestParam Long foundId) {
        // 检查捡拾物品是否可用
        FoundItem foundItem = foundItemService.findById(foundId);
        if (foundItem == null) {
            return Result.error("捡拾物品不存在");
        }
        if (foundItem.getStatus() != Constants.FoundItemStatus.STORED) {
            return Result.error("该物品状态不可匹配");
        }
        
        // 执行匹配
        if (lostItemService.matchFoundItem(lostId, foundId)) {
            // 同时更新捡拾物品状态为已认领
            foundItemService.updateStatus(foundId, Constants.FoundItemStatus.CLAIMED);
            return Result.success("匹配成功", null);
        }
        return Result.error("匹配失败");
    }

    /**
     * 取消匹配
     */
    @PostMapping("/unmatch/{id}")
    @ResponseBody
    public Result<Void> unmatch(@PathVariable Long id) {
        LostItem lostItem = lostItemService.findById(id);
        if (lostItem == null) {
            return Result.error("遗失申报不存在");
        }
        
        Long foundId = lostItem.getMatchedFoundId();
        if (lostItemService.unmatch(id)) {
            // 恢复捡拾物品状态为已存储
            if (foundId != null) {
                foundItemService.updateStatus(foundId, Constants.FoundItemStatus.STORED);
            }
            return Result.success("已取消匹配", null);
        }
        return Result.error("操作失败");
    }
}
