package com.englishskillstudio.controller;

import com.englishskillstudio.dto.ApiResponse;
import com.englishskillstudio.dto.part.PartRequest;
import com.englishskillstudio.dto.test.PartDto;
import com.englishskillstudio.service.AdminPartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/tests/{testId}/parts")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "Admin - Parts", description = "Admin part management APIs")
public class AdminPartController {

    private final AdminPartService adminPartService;

    @PostMapping
    @Operation(summary = "Create a new part in test")
    public ResponseEntity<ApiResponse<PartDto>> createPart(
            @PathVariable Long testId,
            @Valid @RequestBody PartRequest request
    ) {
        PartDto part = adminPartService.createPart(testId, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Part created successfully", part));
    }

    @PutMapping("/{partId}")
    @Operation(summary = "Update a part")
    public ResponseEntity<ApiResponse<PartDto>> updatePart(
            @PathVariable Long testId,
            @PathVariable Long partId,
            @Valid @RequestBody PartRequest request
    ) {
        PartDto part = adminPartService.updatePart(testId, partId, request);
        return ResponseEntity.ok(ApiResponse.success("Part updated successfully", part));
    }

    @DeleteMapping("/{partId}")
    @Operation(summary = "Delete a part")
    public ResponseEntity<ApiResponse<Void>> deletePart(
            @PathVariable Long testId,
            @PathVariable Long partId
    ) {
        adminPartService.deletePart(testId, partId);
        return ResponseEntity.ok(ApiResponse.success("Part deleted successfully", null));
    }

    @PostMapping("/{partId}/questions/{questionId}")
    @Operation(summary = "Assign question to part")
    public ResponseEntity<ApiResponse<Void>> assignQuestion(
            @PathVariable Long testId,
            @PathVariable Long partId,
            @PathVariable Long questionId
    ) {
        adminPartService.assignQuestionToPart(testId, partId, questionId);
        return ResponseEntity.ok(ApiResponse.success("Question assigned to part successfully", null));
    }

    @DeleteMapping("/{partId}/questions/{questionId}")
    @Operation(summary = "Remove question from part")
    public ResponseEntity<ApiResponse<Void>> removeQuestion(
            @PathVariable Long testId,
            @PathVariable Long partId,
            @PathVariable Long questionId
    ) {
        adminPartService.removeQuestionFromPart(testId, partId, questionId);
        return ResponseEntity.ok(ApiResponse.success("Question removed from part successfully", null));
    }
}
