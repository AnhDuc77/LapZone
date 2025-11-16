package com.lapzone.lapzone.service;

import com.lapzone.lapzone.dto.CreateUserRequest;
import com.lapzone.lapzone.dto.RegisterRequest;
import com.lapzone.lapzone.dto.ResetPasswordRequest;
import com.lapzone.lapzone.dto.UserDto;
import com.lapzone.lapzone.entity.User;
import com.lapzone.lapzone.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;
    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;
    private final ReviewRepository reviewRepository;
    private final QuestionRepository questionRepository;
    private final NotificationRepository notificationRepository;

    @Transactional
    public User register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setName(request.getName());
        user.setPhone(request.getPhone());
        user.setRole(User.Role.CUSTOMER);
        user.setEnabled(true);
        user.setEmailVerified(false);

        // Generate verification token
        String token = emailService.generateToken();
        user.setEmailVerificationToken(token);

        User saved = userRepository.save(user);

        // Send verification email
        emailService.sendVerificationEmail(saved, token);

        return saved;
    }

    @Transactional
    public void verifyEmail(String token) {
        User user = userRepository.findByEmailVerificationToken(token)
                .orElseThrow(() -> new RuntimeException("Invalid verification token"));

        user.setEmailVerified(true);
        user.setEmailVerificationToken(null);
        userRepository.save(user);
    }

    @Transactional
    public void requestPasswordReset(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = emailService.generateToken();
        user.setPasswordResetToken(token);
        user.setPasswordResetExpires(LocalDateTime.now().plusHours(1));

        userRepository.save(user);
        emailService.sendPasswordResetEmail(user, token);
    }

    @Transactional
    public void resetPassword(ResetPasswordRequest request) {
        User user = userRepository.findByPasswordResetToken(request.getToken())
                .orElseThrow(() -> new RuntimeException("Invalid reset token"));

        if (user.getPasswordResetExpires() == null || user.getPasswordResetExpires().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Reset token has expired");
        }

        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setPasswordResetToken(null);
        user.setPasswordResetExpires(null);
        userRepository.save(user);
    }

    public UserDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToDto(user);
    }

    public UserDto getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToDto(user);
    }

    @Transactional
    public UserDto updateUser(Long id, UserDto userDto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (userDto.getName() != null) user.setName(userDto.getName());
        if (userDto.getPhone() != null) user.setPhone(userDto.getPhone());
        if (userDto.getAvatarUrl() != null) user.setAvatarUrl(userDto.getAvatarUrl());

        User updated = userRepository.save(user);
        return mapToDto(updated);
    }

    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public UserDto createUser(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        // Validate role - only ADMIN or EMPLOYEE allowed
        User.Role role;
        try {
            role = User.Role.valueOf(request.getRole().toUpperCase());
            if (role != User.Role.ADMIN && role != User.Role.EMPLOYEE) {
                throw new RuntimeException("Only ADMIN or EMPLOYEE roles are allowed");
            }
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid role. Only ADMIN or EMPLOYEE are allowed");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setName(request.getName());
        user.setPhone(request.getPhone());
        user.setRole(role);
        user.setEnabled(true);
        user.setEmailVerified(true); // Admin/Employee don't need email verification
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        User saved = userRepository.save(user);
        return mapToDto(saved);
    }

    @Transactional
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Check if user is referenced in other tables
        StringBuilder errorMessage = new StringBuilder("Không thể xóa người dùng vì đang được sử dụng trong: ");
        boolean hasReferences = false;

        // Check Cart
        long cartCount = cartRepository.countByUserId(id);
        if (cartCount > 0) {
            errorMessage.append("Giỏ hàng (").append(cartCount).append("), ");
            hasReferences = true;
        }

        // Check Order
        long orderCount = orderRepository.countByUserId(id);
        if (orderCount > 0) {
            errorMessage.append("Đơn hàng (").append(orderCount).append("), ");
            hasReferences = true;
        }

        // Check Review
        Long reviewCount = reviewRepository.getReviewCountByUserId(id);
        if (reviewCount != null && reviewCount > 0) {
            errorMessage.append("Đánh giá (").append(reviewCount).append("), ");
            hasReferences = true;
        }

        // Check Question (as user and as answeredBy)
        long questionCount = questionRepository.countByUserId(id);
        long answeredCount = questionRepository.countByAnsweredById(id);
        long totalQuestionCount = questionCount + answeredCount;
        if (totalQuestionCount > 0) {
            errorMessage.append("Câu hỏi (").append(totalQuestionCount).append("), ");
            hasReferences = true;
        }

        // Check Notification
        long notificationCount = notificationRepository.countByUserId(id);
        if (notificationCount > 0) {
            errorMessage.append("Thông báo (").append(notificationCount).append("), ");
            hasReferences = true;
        }

        if (hasReferences) {
            // Remove trailing comma and space
            String message = errorMessage.toString().replaceAll(", $", "");
            throw new RuntimeException(message);
        }

        // Delete user
        userRepository.delete(user);
    }

    private UserDto mapToDto(User user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setName(user.getName());
        dto.setPhone(user.getPhone());
        if (user.getAddress() != null) {
            dto.setAddress(user.getAddress().getFullAddress());
        }
        dto.setRole(user.getRole().name());
        dto.setEmailVerified(user.getEmailVerified());
        dto.setAvatarUrl(user.getAvatarUrl());
        dto.setCreatedAt(user.getCreatedAt());
        return dto;
    }
}


