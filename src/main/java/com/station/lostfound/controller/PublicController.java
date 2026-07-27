package com.station.lostfound.controller;

import com.station.lostfound.entity.FoundItem;
import com.station.lostfound.entity.Notice;
import com.station.lostfound.service.FoundItemService;
import com.station.lostfound.service.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 公开页面控制器（网上失物招领）
 */
@Controller
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private FoundItemService foundItemService;

    @Autowired
    private NoticeService noticeService;

    /**
     * 旅客首页
     */
    @GetMapping("/index")
    public String index(Model model) {
        // 获取最新公告
        List<Notice> notices = noticeService.findPublished();
        model.addAttribute("notices", notices);
        
        // 获取最新可认领物品
        Map<String, Object> params = new HashMap<>();
        List<FoundItem> items = foundItemService.findPublicList(params);
        model.addAttribute("items", items);
        
        return "public/index";
    }

    /**
     * 失物查询页面
     */
    @GetMapping("/search")
    public String search(@RequestParam(required = false) String category,
                         @RequestParam(required = false) String itemName,
                         Model model) {
        Map<String, Object> params = new HashMap<>();
        params.put("category", category);
        params.put("itemName", itemName);
        
        List<FoundItem> items = foundItemService.findPublicList(params);
        model.addAttribute("items", items);
        model.addAttribute("category", category);
        model.addAttribute("itemName", itemName);
        return "public/search";
    }

    /**
     * 物品详情（公开）
     */
    @GetMapping("/item/{id}")
    public String itemDetail(@PathVariable Long id, Model model) {
        FoundItem item = foundItemService.findById(id);
        model.addAttribute("item", item);
        return "public/item-detail";
    }

    /**
     * 公告列表
     */
    @GetMapping("/notices")
    public String notices(Model model) {
        List<Notice> notices = noticeService.findPublished();
        model.addAttribute("notices", notices);
        return "public/notices";
    }
}
