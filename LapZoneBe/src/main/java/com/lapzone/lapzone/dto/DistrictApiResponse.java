package com.lapzone.lapzone.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DistrictApiResponse {
    private String code;
    private String name;
    
    @JsonProperty("wards")
    private List<WardApiResponse> wards;
    
    // Một số API có thể trả về "ward" thay vì "wards"
    @JsonProperty("ward")
    private void setWard(List<WardApiResponse> ward) {
        if (this.wards == null) {
            this.wards = ward;
        }
    }
}

