package com.dms.controller;




import com.dms.DTO.*;
import com.dms.Entity.Device;
import com.dms.service.DeviceService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/devices")
@CrossOrigin(origins = "http://localhost:4200")
public class DeviceController {
    @Autowired
    private DeviceService deviceService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<DeviceResponse>>> getAllDevices() {
        List<DeviceResponse> devices = deviceService.getAllDevices()
                .stream()
                .map(DeviceResponse::fromEntity)
                .toList();
        return ResponseEntity.ok(ApiResponse.success(devices));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getDeviceById(@PathVariable Long id) {
        try {
            Device device = deviceService.getDeviceById(id);
            DeviceResponse response = DeviceResponse.fromEntity(device);
            return ResponseEntity.ok(ApiResponse.success(response));
        } catch (RuntimeException e) {
            ErrorResponse error = ErrorResponse.of(HttpStatus.NOT_FOUND.value(), e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createDevice(@Valid @RequestBody DeviceRequest request) {
        try {
            // Convert record to entity
            Device device = new Device();
            device.setName(request.name());
            device.setIpAddress(request.ipAddress());
            device.setType(request.type());
            device.setLocation(request.location());

            Device created = deviceService.createDevice(device);
            DeviceResponse response = DeviceResponse.fromEntity(created);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(ApiResponse.success("Device created successfully", response));
        } catch (RuntimeException e) {
            ErrorResponse error = ErrorResponse.of(HttpStatus.BAD_REQUEST.value(), e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> updateDevice(
            @PathVariable Long id,
            @Valid @RequestBody DeviceRequest request) {
        try {
            Device device = new Device();
            device.setName(request.name());
            device.setIpAddress(request.ipAddress());
            device.setType(request.type());
            device.setLocation(request.location());

            Device updated = deviceService.updateDevice(id, device);
            DeviceResponse response = DeviceResponse.fromEntity(updated);

            return ResponseEntity.ok(
                    ApiResponse.success("Device updated successfully", response)
            );
        } catch (RuntimeException e) {
            ErrorResponse error = ErrorResponse.of(HttpStatus.BAD_REQUEST.value(), e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteDevice(@PathVariable Long id) {
        try {
            deviceService.deleteDevice(id);
            return ResponseEntity.ok(
                    ApiResponse.success("Device deleted successfully", null)
            );
        } catch (RuntimeException e) {
            ErrorResponse error = ErrorResponse.of(HttpStatus.NOT_FOUND.value(), e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> updateDeviceStatus(
            @PathVariable Long id,
            @RequestParam Device.Status status) {
        try {
            Device updated = deviceService.updateDeviceStatus(id, status);
            DeviceResponse response = DeviceResponse.fromEntity(updated);
            return ResponseEntity.ok(
                    ApiResponse.success("Device status updated successfully", response)
            );
        } catch (RuntimeException e) {
            ErrorResponse error = ErrorResponse.of(HttpStatus.NOT_FOUND.value(), e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }
}