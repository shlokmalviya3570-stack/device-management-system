package com.dms.service;



import com.dms.DTO.DeviceStatusUpdate;
import com.dms.Entity.Device;
import com.dms.repository.DeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class DeviceService {
    @Autowired
    private DeviceRepository deviceRepository;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    private final Random random = new Random();

    public List<Device> getAllDevices() {
        return deviceRepository.findAll();
    }

    public Device getDeviceById(Long id) {
        return deviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Device not found with id: " + id));
    }

    public Device createDevice(Device device) {
        if (deviceRepository.existsByIpAddress(device.getIpAddress())) {
            throw new RuntimeException("Device with IP address already exists");
        }
        device.setCreatedAt(LocalDateTime.now());
        device.setLastChecked(LocalDateTime.now());
        return deviceRepository.save(device);
    }

    public Device updateDevice(Long id, Device deviceDetails) {
        Device device = getDeviceById(id);

        if (!device.getIpAddress().equals(deviceDetails.getIpAddress())
                && deviceRepository.existsByIpAddress(deviceDetails.getIpAddress())) {
            throw new RuntimeException("Device with IP address already exists");
        }

        device.setName(deviceDetails.getName());
        device.setIpAddress(deviceDetails.getIpAddress());
        device.setType(deviceDetails.getType());
        device.setLocation(deviceDetails.getLocation());
        device.setUpdatedAt(LocalDateTime.now());

        return deviceRepository.save(device);
    }

    public void deleteDevice(Long id) {
        Device device = getDeviceById(id);
        deviceRepository.delete(device);
    }

    public Device updateDeviceStatus(Long id, Device.Status status) {
        Device device = getDeviceById(id);
        device.setStatus(status);
        device.setLastChecked(LocalDateTime.now());
        Device updated = deviceRepository.save(device);

        // Send WebSocket update using record
        DeviceStatusUpdate statusUpdate = new DeviceStatusUpdate(
                updated.getId(),
                updated.getStatus(),
                updated.getLastChecked()
        );
        messagingTemplate.convertAndSend("/topic/device-status", statusUpdate);

        return updated;
    }

    // Simulate device health checks every 30 seconds
//    @Scheduled(fixedRate = 30000)
//    public void simulateDeviceHealthCheck() {
//        List<Device> devices = deviceRepository.findAll();
//
//        for (Device device : devices) {
//            // Random status change (70% chance stays same, 30% chance changes)
//            if (random.nextInt(100) < 30) {
//                Device.Status newStatus = device.getStatus() == Device.Status.UP
//                        ? Device.Status.DOWN
//                        : Device.Status.UP;
//                updateDeviceStatus(device.getId(), newStatus);
//            } else {
//                // Update last checked time even if status doesn't change
//                device.setLastChecked(LocalDateTime.now());
//                Device saved = deviceRepository.save(device);
//
//                // Still send WebSocket update with record
//                DeviceStatusUpdate statusUpdate = new DeviceStatusUpdate(
//                        saved.getId(),
//                        saved.getStatus(),
//                        saved.getLastChecked()
//                );
//                messagingTemplate.convertAndSend("/topic/device-status", statusUpdate);
//            }
//        }
//    }
}