package com.lapzone.lapzone.service;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

@Service
public class SpamDetectionService {
    // Store submission timestamps by IP and email
    private final Map<String, LocalDateTime> ipSubmissions = new ConcurrentHashMap<>();
    private final Map<String, LocalDateTime> emailSubmissions = new ConcurrentHashMap<>();

    // Rate limiting: max 3 submissions per hour per IP/email
    private static final int MAX_SUBMISSIONS_PER_HOUR = 3;
    private static final int RATE_LIMIT_WINDOW_HOURS = 1;

    // Spam keywords (simple detection)
    private static final Pattern SPAM_KEYWORDS = Pattern.compile(
            "(?i)(viagra|cialis|casino|poker|lottery|winner|prize|free money|click here|buy now|limited time|act now|urgent|guaranteed|risk free)"
    );

    // Suspicious patterns
    private static final Pattern SUSPICIOUS_PATTERNS = Pattern.compile(
            "(?i)(http://|https://|www\\.|bit\\.ly|tinyurl|short\\.link)"
    );

    public boolean isSpam(String message, String email, String ipAddress) {
        // Check rate limiting
        if (isRateLimited(ipAddress) || isRateLimited(email)) {
            return true;
        }

        // Check for spam keywords
        if (SPAM_KEYWORDS.matcher(message).find()) {
            return true;
        }

        // Check for suspicious URLs
        if (SUSPICIOUS_PATTERNS.matcher(message).find()) {
            return true;
        }

        // Check message length (too short might be spam) - reduced threshold
        if (message.trim().length() < 5) {
            return true;
        }

        // Check for excessive repetition
        if (hasExcessiveRepetition(message)) {
            return true;
        }

        // Record submission
        recordSubmission(ipAddress, email);
        return false;
    }

    private boolean isRateLimited(String key) {
        // Count submissions for this specific key in the last hour
        Map<String, LocalDateTime> submissionsMap = key.contains("@") ? emailSubmissions : ipSubmissions;
        
        long count = submissionsMap.entrySet().stream()
                .filter(entry -> entry.getKey().equals(key))
                .filter(entry -> entry.getValue().isAfter(LocalDateTime.now().minusHours(RATE_LIMIT_WINDOW_HOURS)))
                .count();

        return count >= MAX_SUBMISSIONS_PER_HOUR;
    }

    private boolean hasExcessiveRepetition(String message) {
        // Check if same character repeats more than 10 times
        if (message.matches(".*(.)\\1{10,}.*")) {
            return true;
        }

        // Check if same word repeats more than 5 times
        String[] words = message.toLowerCase().split("\\s+");
        Map<String, Integer> wordCount = new java.util.HashMap<>();
        for (String word : words) {
            if (word.length() > 3) { // Only check words longer than 3 chars
                wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
                if (wordCount.get(word) > 5) {
                    return true;
                }
            }
        }

        return false;
    }

    private void recordSubmission(String ipAddress, String email) {
        LocalDateTime now = LocalDateTime.now();
        ipSubmissions.put(ipAddress, now);
        emailSubmissions.put(email, now);

        // Clean up old entries (older than 24 hours)
        ipSubmissions.entrySet().removeIf(entry -> entry.getValue().isBefore(LocalDateTime.now().minusHours(24)));
        emailSubmissions.entrySet().removeIf(entry -> entry.getValue().isBefore(LocalDateTime.now().minusHours(24)));
    }

    public void clearRateLimit(String ipAddress, String email) {
        ipSubmissions.remove(ipAddress);
        emailSubmissions.remove(email);
    }
}

