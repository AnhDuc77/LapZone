package com.lapzone.lapzone.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateAddressRequest {
    @NotBlank(message = "Province code is required")
    private String provinceCode;

    @NotBlank(message = "Province name is required")
    private String provinceName;

    @NotBlank(message = "District code is required")
    private String districtCode;

    @NotBlank(message = "District name is required")
    private String districtName;

    @NotBlank(message = "Ward code is required")
    private String wardCode;

    @NotBlank(message = "Ward name is required")
    private String wardName;

    private String streetAddress;
    private Boolean isDefault = false;
}

