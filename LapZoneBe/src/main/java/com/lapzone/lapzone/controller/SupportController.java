package com.lapzone.lapzone.controller;

import com.lapzone.lapzone.dto.ApiResponse;
import com.lapzone.lapzone.dto.SupportRequest;
import com.lapzone.lapzone.service.EmailService;
import com.lapzone.lapzone.service.RecaptchaService;
import com.lapzone.lapzone.service.SpamDetectionService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/support")
@RequiredArgsConstructor
public class SupportController {
    private final EmailService emailService;
    private final RecaptchaService recaptchaService;
    private final SpamDetectionService spamDetectionService;

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> submitSupport(
            @Valid @RequestBody SupportRequest request,
            HttpServletRequest httpRequest) {
        try {
            // Get client IP
            String clientIp = getClientIp(httpRequest);

            // Verify reCAPTCHA
            if (!recaptchaService.verifyRecaptcha(request.getRecaptchaToken(), clientIp)) {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.error("Xác thực CAPTCHA thất bại. Vui lòng thử lại."));
            }

            // Check for spam
            if (spamDetectionService.isSpam(request.getMessage(), request.getEmail(), clientIp)) {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.error("Yêu cầu hỗ trợ của bạn có dấu hiệu spam hoặc đã gửi quá nhiều lần. Vui lòng thử lại sau."));
            }

            // Send email
            emailService.sendSupportEmail(
                    request.getName(),
                    request.getEmail(),
                    request.getType(),
                    request.getSubject(),
                    request.getMessage()
            );

            return ResponseEntity.ok(ApiResponse.success("Yêu cầu hỗ trợ đã được gửi thành công! Chúng tôi sẽ liên hệ lại với bạn trong thời gian sớm nhất.", null));
        } catch (Exception e) {
            System.err.println("Error processing support request: " + e.getMessage());
            return ResponseEntity.internalServerError()
                    .body(ApiResponse.error("Có lỗi xảy ra khi gửi yêu cầu hỗ trợ. Vui lòng thử lại sau."));
        }
    }

    private String getClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("X-Real-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        // Handle multiple IPs (X-Forwarded-For can contain multiple IPs)
        if (ip != null && ip.contains(",")) {
            ip = ip.split(",")[0].trim();
        }
        return ip;
    }
}

