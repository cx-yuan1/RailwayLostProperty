package com.station.lostfound.controller;

import com.station.lostfound.common.Result;
import com.station.lostfound.entity.Location;
import com.station.lostfound.service.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 地点管理控制器
 */
@Controller
@RequestMapping("/location")
public class LocationController {

    @Autowired
    private LocationService locationService;

    @GetMapping("/list")
    public String list(@RequestParam(required = false) Integer status, Model model) {
        List<Location> locations = locationService.findListWithStats(status);
        model.addAttribute("locations", locations);
        model.addAttribute("status", status);
        return "admin/location-list";
    }

    @GetMapping("/add")
    public String addPage() {
        return "admin/location-add";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        model.addAttribute("location", locationService.findById(id));
        return "admin/location-edit";
    }

    @PostMapping("/add")
    @ResponseBody
    public Result<Void> add(Location location) {
        return locationService.add(location) ? Result.success("添加成功", null) : Result.error("添加失败");
    }

    @PostMapping("/update")
    @ResponseBody
    public Result<Void> update(Location location) {
        return locationService.update(location) ? Result.success("更新成功", null) : Result.error("更新失败");
    }

    @PostMapping("/delete/{id}")
    @ResponseBody
    public Result<Void> delete(@PathVariable Long id) {
        int usage = locationService.delete(id);
        if (usage == 0) {
            return Result.success("删除成功", null);
        }
        return Result.error("该地点已被 " + usage + " 条记录使用，无法删除");
    }

    @GetMapping("/enabled")
    @ResponseBody
    public Result<List<Location>> getEnabled() {
        return Result.success(locationService.findAllEnabled());
    }
}
