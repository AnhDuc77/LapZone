package com.lapzone.lapzone.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProvinceApiResponse {
    private String code;
    private String name;
    private List<DistrictApiResponse> districts;
}

