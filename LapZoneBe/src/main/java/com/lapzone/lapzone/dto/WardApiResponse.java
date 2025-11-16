package com.lapzone.lapzone.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class WardApiResponse {
    private String code;
    private String name;
}

