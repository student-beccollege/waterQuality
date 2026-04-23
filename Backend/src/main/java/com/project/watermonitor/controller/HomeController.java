package com.project.watermonitor.controller;

import com.project.watermonitor.model.HomeData;
import com.project.watermonitor.service.HomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/homes")
@CrossOrigin
public class HomeController {

    @Autowired
    private HomeService homeService;

    // ✅ Add Home
    @PostMapping("/{userId}")
    public HomeData addHome(@PathVariable Long userId,
                        @RequestBody HomeData home) {
        return homeService.addHome(userId, home);
    }

    // ✅ Get all homes for user
    @GetMapping("/{userId}")
    public List<HomeData> getHomes(@PathVariable Long userId) {
        return homeService.getHomesByUser(userId);
    }

    // ✅ Get single home
    @GetMapping("/home/{homeId}")
    public HomeData getHome(@PathVariable Long homeId) {
        return homeService.getHomeById(homeId);
    }

    // ✅ Delete home (optional)
    @DeleteMapping("/{homeId}")
    public String deleteHome(@PathVariable Long homeId) {
        homeService.deleteHome(homeId);
        return "Home deleted successfully";
    }
}