package com.lapzone.lapzone.service;

import com.lapzone.lapzone.dto.AnswerQuestionRequest;
import com.lapzone.lapzone.dto.CreateQuestionRequest;
import com.lapzone.lapzone.dto.QuestionDto;
import com.lapzone.lapzone.entity.Product;
import com.lapzone.lapzone.entity.Question;
import com.lapzone.lapzone.entity.User;
import com.lapzone.lapzone.repository.ProductRepository;
import com.lapzone.lapzone.repository.QuestionRepository;
import com.lapzone.lapzone.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuestionService {
    private final QuestionRepository questionRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final NotificationService notificationService;

    @Transactional
    public QuestionDto createQuestion(Long userId, CreateQuestionRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Question question = new Question();
        question.setUser(user);
        question.setProduct(product);
        question.setQuestion(request.getQuestion());
        question.setIsPublic(true);

        Question saved = questionRepository.save(question);
        
        // Send notification to admins and employees
        try {
            List<User> adminsAndEmployees = userRepository.findByRoleIn(
                List.of(User.Role.ADMIN, User.Role.EMPLOYEE)
            );
            for (User adminOrEmployee : adminsAndEmployees) {
                com.lapzone.lapzone.dto.CreateNotificationRequest notifRequest = 
                    new com.lapzone.lapzone.dto.CreateNotificationRequest();
                notifRequest.setUserId(adminOrEmployee.getId());
                notifRequest.setType("QUESTION");
                notifRequest.setTitle("Câu hỏi mới");
                notifRequest.setMessage(user.getName() + " đã đặt câu hỏi về sản phẩm: " + product.getName());
                notifRequest.setActionUrl("/app/products/" + product.getId() + "#questions");
                notifRequest.setIsGlobal(false);
                notificationService.createNotification(notifRequest);
            }
        } catch (Exception e) {
            // Log error but don't fail the question creation
            System.err.println("Error creating question notification: " + e.getMessage());
        }
        
        return mapToDto(saved);
    }

    public Page<QuestionDto> getProductQuestions(Long productId, Pageable pageable) {
        return questionRepository.findByProductIdAndIsPublicTrueOrderByCreatedAtDesc(productId, pageable)
                .map(this::mapToDto);
    }

    public List<QuestionDto> getUserQuestions(Long userId) {
        return questionRepository.findByUserId(userId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public QuestionDto answerQuestion(Long questionId, Long answeredById, AnswerQuestionRequest request) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found"));
        User answeredBy = userRepository.findById(answeredById)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Chỉ Employee hoặc Admin mới được trả lời
        if (answeredBy.getRole() != User.Role.EMPLOYEE && answeredBy.getRole() != User.Role.ADMIN) {
            throw new RuntimeException("Only employees or admins can answer questions");
        }

        question.setAnswer(request.getAnswer());
        question.setAnsweredBy(answeredBy);
        question.setAnsweredAt(java.time.LocalDateTime.now());

        Question updated = questionRepository.save(question);
        return mapToDto(updated);
    }

    @Transactional
    public QuestionDto markHelpful(Long questionId) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found"));
        question.setHelpful(question.getHelpful() + 1);
        Question updated = questionRepository.save(question);
        return mapToDto(updated);
    }

    public List<QuestionDto> getUnansweredQuestions() {
        return questionRepository.findByAnsweredByIsNull().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private QuestionDto mapToDto(Question question) {
        QuestionDto dto = new QuestionDto();
        dto.setId(question.getId());
        dto.setUserId(question.getUser().getId());
        dto.setUserName(question.getUser().getName());
        dto.setUserAvatarUrl(question.getUser().getAvatarUrl());
        dto.setProductId(question.getProduct().getId());
        dto.setQuestion(question.getQuestion());
        dto.setAnswer(question.getAnswer());
        if (question.getAnsweredBy() != null) {
            dto.setAnsweredById(question.getAnsweredBy().getId());
            dto.setAnsweredByName(question.getAnsweredBy().getName());
        }
        dto.setAnsweredAt(question.getAnsweredAt());
        dto.setHelpful(question.getHelpful());
        dto.setIsPublic(question.getIsPublic());
        dto.setCreatedAt(question.getCreatedAt());
        dto.setUpdatedAt(question.getUpdatedAt());
        return dto;
    }
}

