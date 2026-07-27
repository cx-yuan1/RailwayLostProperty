package com.station.lostfound.controller;

import com.station.lostfound.common.Constants;
import com.station.lostfound.common.Result;
import com.station.lostfound.entity.ClaimRecord;
import com.station.lostfound.entity.User;
import com.station.lostfound.service.ClaimService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 认领控制器
 */
@Controller
@RequestMapping("/claim")
public class ClaimController {

    @Autowired
    private ClaimService claimService;

    /**
     * 认领列表（工作人员/管理员）
     */
    @GetMapping("/list")
    public String list(@RequestParam(required = false) Integer status, Model model) {
        Map<String, Object> params = new HashMap<>();
        params.put("status", status);
        
        List<ClaimRecord> records = claimService.findList(params);
        model.addAttribute("records", records);
        model.addAttribute("status", status);
        return "staff/claim-list";
    }

    /**
     * 我的认领记录（旅客）
     */
    @GetMapping("/my")
    public String myList(HttpSession session, Model model) {
        User user = (User) session.getAttribute(Constants.SESSION_USER);
        List<ClaimRecord> records = claimService.findByClaimerId(user.getId());
        model.addAttribute("records", records);
        return "public/my-claim";
    }

    /**
     * 提交认领申请
     */
    @PostMapping("/apply")
    @ResponseBody
    public Result<Void> apply(@RequestParam Long foundItemId,
                              @RequestParam(required = false) Long lostItemId,
                              @RequestParam String claimReason,
                              @RequestParam(required = false) String imageUrl,
                              HttpSession session) {
        User user = (User) session.getAttribute(Constants.SESSION_USER);
        
        // 检查是否已申请
        if (claimService.checkExists(foundItemId, user.getId())) {
            return Result.error("您已提交过该物品的认领申请");
        }
        
        ClaimRecord record = new ClaimRecord();
        record.setFoundItemId(foundItemId);
        record.setLostItemId(lostItemId);
        record.setClaimerId(user.getId());
        record.setClaimReason(claimReason);
        record.setImageUrl(imageUrl);
        
        if (claimService.apply(record)) {
            return Result.success("认领申请已提交，请等待审核", null);
        }
        return Result.error("申请提交失败");
    }

    /**
     * 审核认领申请
     */
    @PostMapping("/review")
    @ResponseBody
    public Result<Void> review(@RequestParam Long id,
                               @RequestParam Integer status,
                               @RequestParam(required = false) String remark,
                               HttpSession session) {
        User user = (User) session.getAttribute(Constants.SESSION_USER);
        
        if (claimService.review(id, status, user.getId(), remark)) {
            return Result.success("审核完成", null);
        }
        return Result.error("审核失败");
    }

    /**
     * 确认领取
     */
    @PostMapping("/confirm/{id}")
    @ResponseBody
    public Result<Void> confirm(@PathVariable Long id) {
        if (claimService.confirmCollect(id)) {
            return Result.success("已确认领取", null);
        }
        return Result.error("操作失败");
    }

    /**
     * 认领详情
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        ClaimRecord record = claimService.findById(id);
        model.addAttribute("record", record);
        return "staff/claim-detail";
    }
}
