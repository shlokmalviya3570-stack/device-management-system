package com.dms.DTO;




import com.dms.Entity.Device;

import java.time.LocalDateTime;

/**
 * Record for device response
 * Separates API response from database entity
 */
public record DeviceResponse(
        Long id,
        String name,
        String ipAddress,
        String type,
        String location,
        String status,
        LocalDateTime lastChecked,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    // Custom factory method to convert from Entity
    public static DeviceResponse fromEntity(Device device) {
        return new DeviceResponse(
                device.getId(),
                device.getName(),
                device.getIpAddress(),
                device.getType(),
                device.getLocation(),
                device.getStatus().name(),
                device.getLastChecked(),
                device.getCreatedAt(),
                device.getUpdatedAt()
        );
    }
}