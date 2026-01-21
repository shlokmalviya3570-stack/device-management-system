package com.dms.DTO;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/**
 * Record for device creation/update requests
 * Uses validation annotations for input validation
 */
public record DeviceRequest(
        @NotBlank(message = "Device name is required")
        String name,

        @NotBlank(message = "IP address is required")
        @Pattern(regexp = "^((25[0-5]|(2[0-4]|1\\d|[1-9]|)\\d)\\.?\\b){4}$",
                message = "Invalid IP address format")
        String ipAddress,

        String type,
        String location
) {}