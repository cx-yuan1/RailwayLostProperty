package com.station.lostfound.controller;

import com.station.lostfound.service.ClaimService;
import com.station.lostfound.service.FoundItemService;
import com.station.lostfound.service.LostItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * 管理员控制器
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private FoundItemService foundItemService;

    @Autowired
    private LostItemService lostItemService;

    @Autowired
    private ClaimService claimService;

    /**
     * 管理员首页
     */
    @GetMapping("/index")
    public String index(Model model) {
        // 统计数据
        model.addAttribute("foundTotal", foundItemService.countTotal());
        model.addAttribute("lostTotal", lostItemService.countTotal());
        model.addAttribute("pendingClaims", claimService.countPending());
        model.addAttribute("successClaims", claimService.countSuccess());
        return "admin/index";
    }
}
