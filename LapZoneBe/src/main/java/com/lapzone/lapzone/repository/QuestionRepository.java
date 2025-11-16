package com.lapzone.lapzone.repository;

import com.lapzone.lapzone.entity.Question;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
    Page<Question> findByProductIdAndIsPublicTrueOrderByCreatedAtDesc(Long productId, Pageable pageable);
    List<Question> findByProductId(Long productId);
    List<Question> findByUserId(Long userId);
    List<Question> findByAnsweredByIsNull(); // Câu hỏi chưa được trả lời
    long countByUserId(Long userId);
    long countByAnsweredById(Long answeredById);
}

