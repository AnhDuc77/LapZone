package com.lapzone.lapzone.controller;

import com.lapzone.lapzone.dto.ApiResponse;
import com.lapzone.lapzone.dto.OrderTrackingDto;
import com.lapzone.lapzone.dto.UpdateTrackingRequest;
import com.lapzone.lapzone.security.UserDetailsImpl;
import com.lapzone.lapzone.service.OrderTrackingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderTrackingController {
    private final OrderTrackingService trackingService;

    @GetMapping("/{orderId}/tracking")
    public ResponseEntity<ApiResponse<List<OrderTrackingDto>>> getOrderTracking(@PathVariable Long orderId) {
        List<OrderTrackingDto> tracking = trackingService.getOrderTracking(orderId);
        return ResponseEntity.ok(ApiResponse.success(tracking));
    }

    @GetMapping("/{orderId}/tracking/latest")
    public ResponseEntity<ApiResponse<OrderTrackingDto>> getLatestTracking(@PathVariable Long orderId) {
        OrderTrackingDto tracking = trackingService.getLatestTracking(orderId);
        if (tracking == null) {
            return ResponseEntity.ok(ApiResponse.error("No tracking information found"));
        }
        return ResponseEntity.ok(ApiResponse.success(tracking));
    }

    @PostMapping("/{orderId}/tracking")
    @PreAuthorize("hasAnyRole('EMPLOYEE', 'ADMIN')")
    public ResponseEntity<ApiResponse<OrderTrackingDto>> addTracking(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @PathVariable Long orderId,
            @Valid @RequestBody UpdateTrackingRequest request
    ) {
        try {
            OrderTrackingDto tracking = trackingService.addTracking(orderId, userDetails.getId(), request);
            return ResponseEntity.ok(ApiResponse.success("Tracking updated successfully", tracking));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
}

