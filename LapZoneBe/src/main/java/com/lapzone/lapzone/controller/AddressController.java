package com.lapzone.lapzone.controller;

import com.lapzone.lapzone.dto.AddressDto;
import com.lapzone.lapzone.dto.ApiResponse;
import com.lapzone.lapzone.dto.CreateAddressRequest;
import com.lapzone.lapzone.security.UserDetailsImpl;
import com.lapzone.lapzone.service.AddressService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/addresses")
@RequiredArgsConstructor
public class AddressController {
    private final AddressService addressService;

    @GetMapping("/provinces")
    public ResponseEntity<ApiResponse<List<AddressDto>>> getProvinces() {
        List<AddressDto> provinces = addressService.getProvinces();
        return ResponseEntity.ok(ApiResponse.success(provinces));
    }

    @GetMapping("/districts/{provinceCode}")
    public ResponseEntity<ApiResponse<List<AddressDto>>> getDistricts(@PathVariable String provinceCode) {
        List<AddressDto> districts = addressService.getDistricts(provinceCode);
        return ResponseEntity.ok(ApiResponse.success(districts));
    }

    @GetMapping("/wards/{districtCode}")
    public ResponseEntity<ApiResponse<List<AddressDto>>> getWards(@PathVariable String districtCode) {
        List<AddressDto> wards = addressService.getWards(districtCode);
        return ResponseEntity.ok(ApiResponse.success(wards));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<AddressDto>> createAddress(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @Valid @RequestBody CreateAddressRequest request
    ) {
        try {
            AddressDto address = addressService.createAddress(userDetails.getId(), request);
            return ResponseEntity.ok(ApiResponse.success("Address created successfully", address));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @GetMapping("/my-addresses")
    public ResponseEntity<ApiResponse<List<AddressDto>>> getUserAddresses(
            @AuthenticationPrincipal UserDetailsImpl userDetails
    ) {
        List<AddressDto> addresses = addressService.getUserAddresses(userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(addresses));
    }

    @PutMapping("/{addressId}")
    public ResponseEntity<ApiResponse<AddressDto>> updateAddress(
            @PathVariable Long addressId,
            @Valid @RequestBody CreateAddressRequest request
    ) {
        try {
            AddressDto address = addressService.updateAddress(addressId, request);
            return ResponseEntity.ok(ApiResponse.success("Address updated successfully", address));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{addressId}")
    public ResponseEntity<ApiResponse<Void>> deleteAddress(@PathVariable Long addressId) {
        try {
            addressService.deleteAddress(addressId);
            return ResponseEntity.ok(ApiResponse.success("Address deleted successfully", null));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
}

