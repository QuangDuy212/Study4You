package com.englishskillstudio.controller;

import com.englishskillstudio.dto.ApiResponse;
import com.englishskillstudio.dto.test.TestAttemptDto;
import com.englishskillstudio.mapper.TestAttemptMapper;
import com.englishskillstudio.repository.TestAttemptRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin/attempts")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "Admin - Attempts", description = "Admin test attempt management APIs")
public class AdminAttemptController {

    private final TestAttemptRepository testAttemptRepository;
    private final TestAttemptMapper testAttemptMapper;

    @GetMapping
    @Operation(summary = "Get all test attempts")
    public ResponseEntity<ApiResponse<List<TestAttemptDto>>> getAllAttempts() {
        List<TestAttemptDto> attempts = testAttemptRepository.findAll()
                .stream()
                .map(testAttemptMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success(attempts));
    }
}
