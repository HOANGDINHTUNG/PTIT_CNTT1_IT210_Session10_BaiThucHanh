package com.re.manager_device.controller;

import com.re.manager_device.service.BorrowRequestService;
import com.re.manager_device.service.DeviceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final DeviceService deviceService;
    private final BorrowRequestService borrowRequestService;

    public AdminController(DeviceService deviceService,
                           BorrowRequestService borrowRequestService) {
        this.deviceService = deviceService;
        this.borrowRequestService = borrowRequestService;
    }

    @GetMapping("/devices")
    public String listDevices(Model model) {
        model.addAttribute("devices", deviceService.findAll());
        return "admin/device-list";
    }

    @GetMapping("/requests")
    public String listRequests(Model model) {
        model.addAttribute("requests", borrowRequestService.findAll());
        return "admin/request-list";
    }
}