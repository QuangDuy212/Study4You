package com.englishskillstudio.repository;

import com.englishskillstudio.domain.FavoriteTest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FavoriteTestRepository extends JpaRepository<FavoriteTest, Long> {
    
    List<FavoriteTest> findByUserIdOrderByCreatedAtDesc(Long userId);
    
    Optional<FavoriteTest> findByUserIdAndTestId(Long userId, Long testId);
    
    boolean existsByUserIdAndTestId(Long userId, Long testId);
    
    void deleteByUserIdAndTestId(Long userId, Long testId);
}
