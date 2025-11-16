package com.lapzone.lapzone.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateQuestionRequest {
    @NotNull(message = "Product ID is required")
    private Long productId;

    @NotBlank(message = "Question is required")
    private String question;
}

