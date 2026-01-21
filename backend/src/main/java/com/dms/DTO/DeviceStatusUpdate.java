package com.dms.DTO;

import com.dms.Entity.Device;

import java.time.LocalDateTime;

public record DeviceStatusUpdate(
        Long deviceId,
        Device.Status status,
        LocalDateTime lastChecked
) {}
