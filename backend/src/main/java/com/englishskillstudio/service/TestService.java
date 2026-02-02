package com.englishskillstudio.service;

import com.englishskillstudio.domain.Part;
import com.englishskillstudio.domain.Test;
import com.englishskillstudio.domain.TestAttempt;
import com.englishskillstudio.domain.User;
import com.englishskillstudio.dto.test.*;
import com.englishskillstudio.exception.BadRequestException;
import com.englishskillstudio.exception.ResourceNotFoundException;
import com.englishskillstudio.mapper.PartMapper;
import com.englishskillstudio.mapper.TestAttemptMapper;
import com.englishskillstudio.mapper.TestMapper;
import com.englishskillstudio.repository.PartRepository;
import com.englishskillstudio.repository.TestAttemptRepository;
import com.englishskillstudio.repository.TestRepository;
import com.englishskillstudio.repository.UserRepository;
import com.englishskillstudio.util.TestStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TestService {

    private final TestRepository testRepository;
    private final PartRepository partRepository;
    private final TestAttemptRepository testAttemptRepository;
    private final UserRepository userRepository;
    private final TestMapper testMapper;
    private final PartMapper partMapper;
    private final TestAttemptMapper testAttemptMapper;

    public List<TestDto> getAllActiveTests() {
        return testRepository.findByStatus(TestStatus.ACTIVE)
                .stream()
                .map(testMapper::toDto)
                .collect(Collectors.toList());
    }

    public TestDto getTestById(Long id) {
        Test test = testRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Test not found with id: " + id));
        return testMapper.toDto(test);
    }

    public List<PartDto> getTestParts(Long testId) {
        if (!testRepository.existsById(testId)) {
            throw new ResourceNotFoundException("Test not found with id: " + testId);
        }
        
        List<Part> parts = partRepository.findByTestIdOrderByPartNumber(testId);
        return parts.stream()
                .map(partMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public TestAttemptDto startTest(Long testId) {
        Test test = testRepository.findById(testId)
                .orElseThrow(() -> new ResourceNotFoundException("Test not found with id: " + testId));

        if (test.getStatus() != TestStatus.ACTIVE) {
            throw new BadRequestException("Test is not active");
        }

        User currentUser = getCurrentUser();

        TestAttempt attempt = TestAttempt.builder()
                .user(currentUser)
                .test(test)
                .startTime(LocalDateTime.now())
                .completed(false)
                .build();

        attempt = testAttemptRepository.save(attempt);
        return testAttemptMapper.toDto(attempt);
    }

    public List<TestAttemptDto> getUserAttempts() {
        User currentUser = getCurrentUser();
        return testAttemptRepository.findByUserId(currentUser.getId())
                .stream()
                .map(testAttemptMapper::toDto)
                .collect(Collectors.toList());
    }

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}
