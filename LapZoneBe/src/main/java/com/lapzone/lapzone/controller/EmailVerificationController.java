package com.lapzone.lapzone.controller;

import com.lapzone.lapzone.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.view.RedirectView;

@Controller
@RequiredArgsConstructor
public class EmailVerificationController {
    private final UserService userService;

    @Value("${app.frontend-url:http://localhost:5173}")
    private String frontendUrl;

    @GetMapping("/verify-email")
    public RedirectView verifyEmail(@RequestParam String token) {
        try {
            userService.verifyEmail(token);
            // Redirect về frontend với success message
            String redirectUrl = frontendUrl + "/app/verify-email?token=" + token + "&success=true";
            return new RedirectView(redirectUrl);
        } catch (Exception e) {
            // Redirect về frontend với error message
            String redirectUrl = frontendUrl + "/app/verify-email?token=" + token + "&error=" + 
                java.net.URLEncoder.encode(e.getMessage(), java.nio.charset.StandardCharsets.UTF_8);
            return new RedirectView(redirectUrl);
        }
    }

    @GetMapping("/reset-password")
    public RedirectView resetPassword(@RequestParam String token) {
        // Redirect về frontend với token
        String redirectUrl = frontendUrl + "/app/reset-password?token=" + token;
        return new RedirectView(redirectUrl);
    }
}

