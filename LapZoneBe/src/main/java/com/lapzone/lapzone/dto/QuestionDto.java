package com.lapzone.lapzone.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionDto {
    private Long id;
    private Long userId;
    private String userName;
    private String userAvatarUrl;
    private Long productId;
    private String question;
    private String answer;
    private Long answeredById;
    private String answeredByName;
    private LocalDateTime answeredAt;
    private Integer helpful;
    private Boolean isPublic;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

