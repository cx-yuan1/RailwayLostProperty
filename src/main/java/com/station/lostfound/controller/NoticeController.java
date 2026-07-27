package com.station.lostfound.controller;

import com.station.lostfound.common.Constants;
import com.station.lostfound.common.Result;
import com.station.lostfound.entity.Notice;
import com.station.lostfound.entity.User;
import com.station.lostfound.service.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 公告控制器
 */
@Controller
@RequestMapping("/notice")
public class NoticeController {

    @Autowired
    private NoticeService noticeService;

    /**
     * 公告管理列表
     */
    @GetMapping("/list")
    public String list(@RequestParam(required = false) String title,
                       @RequestParam(required = false) Integer status,
                       Model model) {
        Notice query = new Notice();
        query.setTitle(title);
        query.setStatus(status);
        
        List<Notice> notices = noticeService.findList(query);
        model.addAttribute("notices", notices);
        model.addAttribute("title", title);
        model.addAttribute("status", status);
        return "admin/notice-list";
    }

    /**
     * 添加公告页面
     */
    @GetMapping("/add")
    public String addPage() {
        return "admin/notice-add";
    }

    /**
     * 添加公告
     */
    @PostMapping("/add")
    @ResponseBody
    public Result<Void> add(Notice notice, HttpSession session) {
        User user = (User) session.getAttribute(Constants.SESSION_USER);
        notice.setPublisherId(user.getId());
        
        if (noticeService.add(notice)) {
            return Result.success("发布成功", null);
        }
        return Result.error("发布失败");
    }

    /**
     * 编辑公告页面
     */
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        Notice notice = noticeService.findById(id);
        model.addAttribute("notice", notice);
        return "admin/notice-edit";
    }

    /**
     * 更新公告
     */
    @PostMapping("/edit")
    @ResponseBody
    public Result<Void> edit(Notice notice) {
        if (noticeService.update(notice)) {
            return Result.success("更新成功", null);
        }
        return Result.error("更新失败");
    }

    /**
     * 删除公告
     */
    @PostMapping("/delete/{id}")
    @ResponseBody
    public Result<Void> delete(@PathVariable Long id) {
        if (noticeService.delete(id)) {
            return Result.success("删除成功", null);
        }
        return Result.error("删除失败");
    }

    /**
     * 发布/下架公告
     */
    @PostMapping("/updateStatus")
    @ResponseBody
    public Result<Void> updateStatus(@RequestParam Long id, @RequestParam Integer status) {
        if (noticeService.updateStatus(id, status)) {
            return Result.success("操作成功", null);
        }
        return Result.error("操作失败");
    }

    /**
     * 公告详情
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Notice notice = noticeService.findById(id);
        model.addAttribute("notice", notice);
        return "public/notice-detail";
    }
}
