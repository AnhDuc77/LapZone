package com.lapzone.lapzone.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lapzone.lapzone.dto.AuthResponse;
import com.lapzone.lapzone.service.OAuth2Service;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.view.RedirectView;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;

@Controller
@RequestMapping("/api/oauth2")
@RequiredArgsConstructor
public class OAuth2Controller {
    private final OAuth2Service oauth2Service;
    private final ObjectMapper objectMapper;

    @GetMapping("/success")
    public RedirectView oauth2Success(
            @AuthenticationPrincipal OAuth2User oauth2User
    ) {
        try {
            Map<String, Object> attributes = oauth2User.getAttributes();
            String provider = "GOOGLE"; // Có thể detect từ request
            
            AuthResponse authResponse = oauth2Service.handleOAuth2Login(provider, attributes);
            
            // Redirect về frontend với token và user data trong URL params
            String frontendUrl = "http://localhost:5173/app/oauth2/callback";
            String token = URLEncoder.encode(authResponse.getToken(), StandardCharsets.UTF_8);
            String userData = URLEncoder.encode(
                objectMapper.writeValueAsString(authResponse.getUser()), 
                StandardCharsets.UTF_8
            );
            
            String redirectUrl = String.format(
                "%s?token=%s&user=%s",
                frontendUrl,
                token,
                userData
            );
            
            return new RedirectView(redirectUrl);
        } catch (Exception e) {
            // Redirect về frontend với error
            String frontendUrl = "http://localhost:5173/app/login?error=" + 
                URLEncoder.encode(e.getMessage(), StandardCharsets.UTF_8);
            return new RedirectView(frontendUrl);
        }
    }
}

