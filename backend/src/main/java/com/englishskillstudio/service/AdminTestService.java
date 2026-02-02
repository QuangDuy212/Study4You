package com.englishskillstudio.service;

import com.englishskillstudio.domain.Test;
import com.englishskillstudio.domain.User;
import com.englishskillstudio.dto.test.TestDto;
import com.englishskillstudio.dto.test.TestRequest;
import com.englishskillstudio.exception.ResourceNotFoundException;
import com.englishskillstudio.mapper.TestMapper;
import com.englishskillstudio.repository.TestRepository;
import com.englishskillstudio.repository.UserRepository;
import com.englishskillstudio.util.TestStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminTestService {

    private final TestRepository testRepository;
    private final UserRepository userRepository;
    private final TestMapper testMapper;

    public List<TestDto> getAllTests() {
        return testRepository.findAll()
                .stream()
                .map(testMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public TestDto createTest(TestRequest request) {
        User currentUser = getCurrentUser();

        Test test = Test.builder()
                .title(request.getTitle())
                .type(request.getType())
                .durationMinutes(request.getDurationMinutes())
                .status(request.getStatus() != null ? request.getStatus() : TestStatus.DRAFT)
                .createdBy(currentUser)
                .build();

        test = testRepository.save(test);
        return testMapper.toDto(test);
    }

    @Transactional
    public TestDto updateTest(Long id, TestRequest request) {
        Test test = testRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Test not found with id: " + id));

        test.setTitle(request.getTitle());
        test.setType(request.getType());
        test.setDurationMinutes(request.getDurationMinutes());
        if (request.getStatus() != null) {
            test.setStatus(request.getStatus());
        }

        test = testRepository.save(test);
        return testMapper.toDto(test);
    }

    @Transactional
    public void deleteTest(Long id) {
        if (!testRepository.existsById(id)) {
            throw new ResourceNotFoundException("Test not found with id: " + id);
        }
        testRepository.deleteById(id);
    }

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}
