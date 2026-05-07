package com.re.manager_device.controller;

import com.re.manager_device.dto.BorrowRequestDTO;
import com.re.manager_device.model.BorrowRequest;
import com.re.manager_device.model.Device;
import com.re.manager_device.service.BorrowRequestService;
import com.re.manager_device.service.DeviceService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class StudentController {

    private final DeviceService deviceService;
    private final BorrowRequestService borrowRequestService;

    public StudentController(DeviceService deviceService,
                             BorrowRequestService borrowRequestService) {
        this.deviceService = deviceService;
        this.borrowRequestService = borrowRequestService;
    }

    @GetMapping
    public String home(Model model) {
        model.addAttribute("devices", deviceService.findAll());
        return "student/device-list";
    }

    @GetMapping("/borrow/{deviceId}")
    public String showBorrowForm(@PathVariable Long deviceId, Model model) {
        Device device = deviceService.findById(deviceId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thiết bị"));

        BorrowRequestDTO dto = new BorrowRequestDTO();
        dto.setDeviceId(deviceId);

        if ("LAB".equals(device.getType())) {
            dto.setQuantity(1);
        }

        model.addAttribute("device", device);
        model.addAttribute("borrowRequestDTO", dto);

        return "student/borrow-form";
    }

    @PostMapping("/borrow/{deviceId}")
    public String submitBorrowForm(@PathVariable Long deviceId,
                                   @Valid @ModelAttribute("borrowRequestDTO") BorrowRequestDTO dto,
                                   BindingResult bindingResult,
                                   Model model) {

        Device device = deviceService.findById(deviceId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thiết bị"));

        dto.setDeviceId(deviceId);

        if (dto.getBorrowDate() != null && dto.getReturnDate() != null) {
            if (!dto.getReturnDate().isAfter(dto.getBorrowDate())) {
                bindingResult.rejectValue(
                        "returnDate",
                        "returnDate.invalid",
                        "Ngày trả phải sau ngày nhận"
                );
            }
        }

        if (dto.getQuantity() != null && dto.getQuantity() > device.getQuantity()) {
            bindingResult.rejectValue(
                    "quantity",
                    "quantity.invalid",
                    "Số lượng mượn không được vượt quá số lượng còn lại"
            );
        }

        if ("LAB".equals(device.getType())) {
            dto.setQuantity(1);
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("device", device);
            return "student/borrow-form";
        }

        BorrowRequest request = new BorrowRequest(
                null,
                device.getId(),
                device.getName(),
                dto.getStudentName(),
                dto.getStudentCode(),
                dto.getEmail(),
                dto.getQuantity(),
                dto.getBorrowDate(),
                dto.getReturnDate(),
                dto.getReason()
        );

        borrowRequestService.save(request);

        return "redirect:/";
    }
}