package com.englishskillstudio.controller;

import com.englishskillstudio.dto.ApiResponse;
import com.englishskillstudio.dto.question.QuestionDetailDto;
import com.englishskillstudio.dto.question.QuestionRequest;
import com.englishskillstudio.service.AdminQuestionService;
import com.englishskillstudio.util.Difficulty;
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
@RequestMapping("/api/admin/questions")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "Admin - Questions", description = "Admin question management APIs")
public class AdminQuestionController {

    private final AdminQuestionService adminQuestionService;

    @GetMapping
    @Operation(summary = "Get all questions with optional filters")
    public ResponseEntity<ApiResponse<List<QuestionDetailDto>>> getAllQuestions(
            @RequestParam(required = false) Difficulty difficulty,
            @RequestParam(required = false) Long partId
    ) {
        List<QuestionDetailDto> questions = adminQuestionService.getAllQuestions(difficulty, partId);
        return ResponseEntity.ok(ApiResponse.success(questions));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get question by ID")
    public ResponseEntity<ApiResponse<QuestionDetailDto>> getQuestionById(@PathVariable Long id) {
        QuestionDetailDto question = adminQuestionService.getQuestionById(id);
        return ResponseEntity.ok(ApiResponse.success(question));
    }

    @PostMapping
    @Operation(summary = "Create a new question")
    public ResponseEntity<ApiResponse<QuestionDetailDto>> createQuestion(
            @RequestParam Long partId,
            @Valid @RequestBody QuestionRequest request
    ) {
        QuestionDetailDto question = adminQuestionService.createQuestion(partId, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Question created successfully", question));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a question")
    public ResponseEntity<ApiResponse<QuestionDetailDto>> updateQuestion(
            @PathVariable Long id,
            @Valid @RequestBody QuestionRequest request
    ) {
        QuestionDetailDto question = adminQuestionService.updateQuestion(id, request);
        return ResponseEntity.ok(ApiResponse.success("Question updated successfully", question));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a question")
    public ResponseEntity<ApiResponse<Void>> deleteQuestion(@PathVariable Long id) {
        adminQuestionService.deleteQuestion(id);
        return ResponseEntity.ok(ApiResponse.success("Question deleted successfully", null));
    }

    @PostMapping("/{id}/duplicate")
    @Operation(summary = "Duplicate a question")
    public ResponseEntity<ApiResponse<QuestionDetailDto>> duplicateQuestion(@PathVariable Long id) {
        QuestionDetailDto question = adminQuestionService.duplicateQuestion(id);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Question duplicated successfully", question));
    }
}
