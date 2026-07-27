package com.station.lostfound.controller;

import com.station.lostfound.service.ClaimService;
import com.station.lostfound.service.FoundItemService;
import com.station.lostfound.service.LostItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 统计控制器
 */
@Controller
@RequestMapping("/statistics")
public class StatisticsController {

    @Autowired
    private FoundItemService foundItemService;

    @Autowired
    private LostItemService lostItemService;

    @Autowired
    private ClaimService claimService;

    /**
     * 统计概览页面
     */
    @GetMapping("/overview")
    public String overview(Model model) {
        // 捡拾物品总数
        int foundTotal = foundItemService.countTotal();
        // 遗失申报总数
        int lostTotal = lostItemService.countTotal();
        // 待审核认领数
        int pendingClaims = claimService.countPending();
        // 认领成功数
        int successClaims = claimService.countSuccess();
        
        model.addAttribute("foundTotal", foundTotal);
        model.addAttribute("lostTotal", lostTotal);
        model.addAttribute("pendingClaims", pendingClaims);
        model.addAttribute("successClaims", successClaims);
        
        // 类别统计
        List<Map<String, Object>> categoryData = foundItemService.countByCategory();
        model.addAttribute("categoryData", categoryData);
        
        // 状态统计
        List<Map<String, Object>> statusData = foundItemService.countByStatus();
        model.addAttribute("statusData", statusData);
        
        return "admin/statistics";
    }

    /**
     * 获取统计数据（JSON）
     */
    @GetMapping("/data")
    @ResponseBody
    public Map<String, Object> getData() {
        Map<String, Object> data = new HashMap<>();
        
        // 各状态数量
        List<Map<String, Object>> statusData = foundItemService.countByStatus();
        data.put("statusData", statusData);
        
        // 各类别数量
        List<Map<String, Object>> categoryData = foundItemService.countByCategory();
        data.put("categoryData", categoryData);
        
        // 汇总数据
        data.put("foundTotal", foundItemService.countTotal());
        data.put("lostTotal", lostItemService.countTotal());
        data.put("pendingClaims", claimService.countPending());
        data.put("successClaims", claimService.countSuccess());
        
        return data;
    }
}
