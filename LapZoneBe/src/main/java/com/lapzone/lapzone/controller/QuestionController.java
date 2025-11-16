package com.lapzone.lapzone.controller;

import com.lapzone.lapzone.dto.AnswerQuestionRequest;
import com.lapzone.lapzone.dto.ApiResponse;
import com.lapzone.lapzone.dto.CreateQuestionRequest;
import com.lapzone.lapzone.dto.QuestionDto;
import com.lapzone.lapzone.security.UserDetailsImpl;
import com.lapzone.lapzone.service.QuestionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
@RequiredArgsConstructor
public class QuestionController {
    private final QuestionService questionService;

    @PostMapping
    public ResponseEntity<ApiResponse<QuestionDto>> createQuestion(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @Valid @RequestBody CreateQuestionRequest request
    ) {
        try {
            QuestionDto question = questionService.createQuestion(userDetails.getId(), request);
            return ResponseEntity.ok(ApiResponse.success("Question created successfully", question));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<ApiResponse<Page<QuestionDto>>> getProductQuestions(
            @PathVariable Long productId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<QuestionDto> questions = questionService.getProductQuestions(productId, pageable);
        return ResponseEntity.ok(ApiResponse.success(questions));
    }

    @GetMapping("/my-questions")
    public ResponseEntity<ApiResponse<List<QuestionDto>>> getUserQuestions(
            @AuthenticationPrincipal UserDetailsImpl userDetails
    ) {
        List<QuestionDto> questions = questionService.getUserQuestions(userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(questions));
    }

    @PostMapping("/{questionId}/answer")
    @PreAuthorize("hasAnyRole('EMPLOYEE', 'ADMIN')")
    public ResponseEntity<ApiResponse<QuestionDto>> answerQuestion(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @PathVariable Long questionId,
            @Valid @RequestBody AnswerQuestionRequest request
    ) {
        try {
            QuestionDto question = questionService.answerQuestion(questionId, userDetails.getId(), request);
            return ResponseEntity.ok(ApiResponse.success("Question answered successfully", question));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @PostMapping("/{questionId}/helpful")
    public ResponseEntity<ApiResponse<QuestionDto>> markHelpful(@PathVariable Long questionId) {
        try {
            QuestionDto question = questionService.markHelpful(questionId);
            return ResponseEntity.ok(ApiResponse.success("Question marked as helpful", question));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @GetMapping("/unanswered")
    @PreAuthorize("hasAnyRole('EMPLOYEE', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<QuestionDto>>> getUnansweredQuestions() {
        List<QuestionDto> questions = questionService.getUnansweredQuestions();
        return ResponseEntity.ok(ApiResponse.success(questions));
    }
}

