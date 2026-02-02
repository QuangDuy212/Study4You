package com.englishskillstudio.repository;

import com.englishskillstudio.domain.QuestionBookmark;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuestionBookmarkRepository extends JpaRepository<QuestionBookmark, Long> {
    
    List<QuestionBookmark> findByUserIdOrderByCreatedAtDesc(Long userId);
    
    Optional<QuestionBookmark> findByUserIdAndQuestionId(Long userId, Long questionId);
    
    boolean existsByUserIdAndQuestionId(Long userId, Long questionId);
    
    void deleteByUserIdAndQuestionId(Long userId, Long questionId);
}
