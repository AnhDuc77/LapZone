package com.lapzone.lapzone.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class RecaptchaService {
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${app.recaptcha.secret-key:}")
    private String secretKey;

    @Value("${app.recaptcha.enabled:false}")
    private boolean enabled;

    public boolean verifyRecaptcha(String token, String remoteIp) {
        if (!enabled || secretKey == null || secretKey.isEmpty()) {
            // In development, skip verification if not configured
            return true;
        }

        if (token == null || token.isEmpty()) {
            return false;
        }

        try {
            String url = "https://www.google.com/recaptcha/api/siteverify";
            Map<String, String> params = new HashMap<>();
            params.put("secret", secretKey);
            params.put("response", token);
            if (remoteIp != null && !remoteIp.isEmpty()) {
                params.put("remoteip", remoteIp);
            }

            String queryString = "secret=" + secretKey + "&response=" + token;
            if (remoteIp != null && !remoteIp.isEmpty()) {
                queryString += "&remoteip=" + remoteIp;
            }

            String fullUrl = url + "?" + queryString;
            Map<String, Object> response = restTemplate.postForObject(fullUrl, null, Map.class);

            if (response != null && Boolean.TRUE.equals(response.get("success"))) {
                Double score = (Double) response.get("score");
                // reCAPTCHA v3 returns a score from 0.0 to 1.0
                // 0.0 = bot, 1.0 = human
                // We'll accept scores >= 0.5
                return score != null && score >= 0.5;
            }
            return false;
        } catch (Exception e) {
            System.err.println("Error verifying reCAPTCHA: " + e.getMessage());
            // In case of error, we'll be lenient in development
            return !enabled;
        }
    }
}

