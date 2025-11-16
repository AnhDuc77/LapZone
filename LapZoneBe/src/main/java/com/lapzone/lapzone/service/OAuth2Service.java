package com.lapzone.lapzone.service;

import com.lapzone.lapzone.dto.AuthResponse;
import com.lapzone.lapzone.dto.UserDto;
import com.lapzone.lapzone.entity.User;
import com.lapzone.lapzone.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class OAuth2Service {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final UserService userService;

    @Transactional
    public AuthResponse handleOAuth2Login(String provider, Map<String, Object> attributes) {
        String oauthId = (String) attributes.get("sub");
        String email = (String) attributes.get("email");
        String name = (String) attributes.get("name");
        String picture = (String) attributes.get("picture");

        // Tìm user theo OAuth provider và ID
        User user = userRepository.findByOauthProviderAndOauthId(provider, oauthId)
                .orElse(null);

        if (user == null) {
            // Tìm user theo email
            user = userRepository.findByEmail(email).orElse(null);

            if (user == null) {
                // Tạo user mới
                user = new User();
                user.setEmail(email);
                user.setName(name != null ? name : email.split("@")[0]);
                user.setOauthProvider(provider);
                user.setOauthId(oauthId);
                user.setAvatarUrl(picture);
                user.setRole(User.Role.CUSTOMER);
                user.setEnabled(true);
                user.setEmailVerified(true); // OAuth email đã được verify
                user.setPassword(null); // Không cần password cho OAuth user
                user = userRepository.save(user);
            } else {
                // Link OAuth account với existing user
                user.setOauthProvider(provider);
                user.setOauthId(oauthId);
                if (picture != null) {
                    user.setAvatarUrl(picture);
                }
                user = userRepository.save(user);
            }
        } else {
            // Update avatar nếu có
            if (picture != null && !picture.equals(user.getAvatarUrl())) {
                user.setAvatarUrl(picture);
                userRepository.save(user);
            }
        }

        // Generate JWT token
        String token = jwtService.generateToken(user);
        UserDto userDto = userService.getUserById(user.getId());

        return new AuthResponse(token, "Bearer", userDto);
    }
}

