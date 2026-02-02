package com.englishskillstudio.controller;

import com.englishskillstudio.dto.ApiResponse;
import com.englishskillstudio.dto.test.*;
import com.englishskillstudio.service.ScoringService;
import com.englishskillstudio.service.TestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tests")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "Tests", description = "Test taking APIs for users")
public class TestController {

    private final TestService testService;
    private final ScoringService scoringService;

    @GetMapping
    @Operation(summary = "Get all active tests")
    public ResponseEntity<ApiResponse<List<TestDto>>> getAllTests() {
        List<TestDto> tests = testService.getAllActiveTests();
        return ResponseEntity.ok(ApiResponse.success(tests));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get test by ID")
    public ResponseEntity<ApiResponse<TestDto>> getTestById(@PathVariable Long id) {
        TestDto test = testService.getTestById(id);
        return ResponseEntity.ok(ApiResponse.success(test));
    }

    @GetMapping("/{id}/parts")
    @Operation(summary = "Get test parts with questions")
    public ResponseEntity<ApiResponse<List<PartDto>>> getTestParts(@PathVariable Long id) {
        List<PartDto> parts = testService.getTestParts(id);
        return ResponseEntity.ok(ApiResponse.success(parts));
    }

    @PostMapping("/{id}/start")
    @Operation(summary = "Start a test attempt")
    public ResponseEntity<ApiResponse<TestAttemptDto>> startTest(@PathVariable Long id) {
        TestAttemptDto attempt = testService.startTest(id);
        return ResponseEntity.ok(ApiResponse.success("Test started successfully", attempt));
    }

    @PostMapping("/submit")
    @Operation(summary = "Submit test answers and get results")
    public ResponseEntity<ApiResponse<TestResultDto>> submitTest(
            @Valid @RequestBody SubmitTestRequest request
    ) {
        TestResultDto result = scoringService.submitAndScore(request);
        return ResponseEntity.ok(ApiResponse.success("Test submitted successfully", result));
    }

    @GetMapping("/attempts/{attemptId}/result")
    @Operation(summary = "Get test result by attempt ID")
    public ResponseEntity<ApiResponse<TestResultDto>> getTestResult(@PathVariable Long attemptId) {
        TestResultDto result = scoringService.getTestResult(attemptId);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @GetMapping("/my-attempts")
    @Operation(summary = "Get current user's test attempts")
    public ResponseEntity<ApiResponse<List<TestAttemptDto>>> getMyAttempts() {
        List<TestAttemptDto> attempts = testService.getUserAttempts();
        return ResponseEntity.ok(ApiResponse.success(attempts));
    }
}
