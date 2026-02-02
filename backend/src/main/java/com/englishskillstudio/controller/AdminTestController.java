package com.englishskillstudio.controller;

import com.englishskillstudio.dto.ApiResponse;
import com.englishskillstudio.dto.test.TestDto;
import com.englishskillstudio.dto.test.TestRequest;
import com.englishskillstudio.service.AdminTestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/tests")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "Admin - Tests", description = "Admin test management APIs")
public class AdminTestController {

    private final AdminTestService adminTestService;

    @GetMapping
    @Operation(summary = "Get all tests (admin)")
    public ResponseEntity<ApiResponse<List<TestDto>>> getAllTests() {
        List<TestDto> tests = adminTestService.getAllTests();
        return ResponseEntity.ok(ApiResponse.success(tests));
    }

    @PostMapping
    @Operation(summary = "Create a new test")
    public ResponseEntity<ApiResponse<TestDto>> createTest(
            @Valid @RequestBody TestRequest request
    ) {
        TestDto test = adminTestService.createTest(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Test created successfully", test));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a test")
    public ResponseEntity<ApiResponse<TestDto>> updateTest(
            @PathVariable Long id,
            @Valid @RequestBody TestRequest request
    ) {
        TestDto test = adminTestService.updateTest(id, request);
        return ResponseEntity.ok(ApiResponse.success("Test updated successfully", test));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a test")
    public ResponseEntity<ApiResponse<Void>> deleteTest(@PathVariable Long id) {
        adminTestService.deleteTest(id);
        return ResponseEntity.ok(ApiResponse.success("Test deleted successfully", null));
    }
}
