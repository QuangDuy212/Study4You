package com.englishskillstudio.service;

import com.englishskillstudio.domain.User;
import com.englishskillstudio.dto.auth.UserDto;
import com.englishskillstudio.dto.user.ChangePasswordRequest;
import com.englishskillstudio.dto.user.UpdateProfileRequest;
import com.englishskillstudio.dto.user.UserStatisticsDto;
import com.englishskillstudio.exception.BadRequestException;
import com.englishskillstudio.exception.ResourceNotFoundException;
import com.englishskillstudio.mapper.UserMapper;
import com.englishskillstudio.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserProfileService {

    private final UserRepository userRepository;
    private final TestAttemptRepository attemptRepository;
    private final QuestionBookmarkRepository bookmarkRepository;
    private final FavoriteTestRepository favoriteTestRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserDto getUserProfile(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return userMapper.toDto(user);
    }

    @Transactional
    public UserDto updateProfile(Long userId, UpdateProfileRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        user.setFullName(request.getFullName());
        user = userRepository.save(user);

        return userMapper.toDto(user);
    }

    @Transactional
    public void changePassword(Long userId, ChangePasswordRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
            throw new BadRequestException("Current password is incorrect");
        }

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }

    public UserStatisticsDto getStatistics(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found");
        }

        var attempts = attemptRepository.findByUserIdOrderByStartTimeDesc(userId);
        var completedAttempts = attempts.stream().filter(a -> a.getCompleted()).count();
        
        var totalCorrect = attempts.stream()
                .mapToInt(a -> a.getCorrectAnswers() != null ? a.getCorrectAnswers() : 0)
                .sum();
        
        var totalWrong = attempts.stream()
                .mapToInt(a -> a.getWrongAnswers() != null ? a.getWrongAnswers() : 0)
                .sum();

        var avgScore = attempts.stream()
                .filter(a -> a.getTotalScore() != null)
                .mapToDouble(a -> a.getTotalScore())
                .average()
                .orElse(0.0);

        var uniqueTests = attempts.stream()
                .map(a -> a.getTest().getId())
                .distinct()
                .count();

        var bookmarkedCount = bookmarkRepository.findByUserIdOrderByCreatedAtDesc(userId).size();
        var favoritesCount = favoriteTestRepository.findByUserIdOrderByCreatedAtDesc(userId).size();

        return UserStatisticsDto.builder()
                .totalAttempts(attempts.size())
                .completedAttempts((int) completedAttempts)
                .averageScore(avgScore)
                .totalCorrectAnswers(totalCorrect)
                .totalWrongAnswers(totalWrong)
                .totalTestsTaken((int) uniqueTests)
                .bookmarkedQuestions(bookmarkedCount)
                .favoriteTests(favoritesCount)
                .build();
    }
}
