package com.re.manager_device.service;

import com.re.manager_device.model.Device;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class DeviceService {

    private final List<Device> devices = new ArrayList<>();

    public DeviceService() {
        devices.add(new Device(1L, "Màn hình rời", "/images/monitor.jpg", 5, "DEVICE"));
        devices.add(new Device(2L, "Cáp HDMI", "/images/hdmi.jpg", 10, "DEVICE"));
        devices.add(new Device(3L, "Phòng Lab A", "/images/lab.jpg", 1, "LAB"));
    }

    public List<Device> findAll() {
        return devices;
    }

    public Optional<Device> findById(Long id) {
        return devices.stream()
                .filter(device -> device.getId().equals(id))
                .findFirst();
    }
}