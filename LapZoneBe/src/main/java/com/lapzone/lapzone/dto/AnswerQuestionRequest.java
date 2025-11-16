package com.lapzone.lapzone.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AnswerQuestionRequest {
    @NotBlank(message = "Answer is required")
    private String answer;
}

