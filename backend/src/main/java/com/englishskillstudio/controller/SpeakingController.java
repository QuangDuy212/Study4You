package com.englishskillstudio.controller;

import com.englishskillstudio.dto.ApiResponse;
import com.englishskillstudio.dto.speaking.SpeakingSubmissionDto;
import com.englishskillstudio.service.SpeakingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/speaking")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "Speaking", description = "Speaking test APIs")
public class SpeakingController {

    private final SpeakingService speakingService;

    @PostMapping("/submit")
    @Operation(summary = "Submit speaking answer with audio file")
    public ResponseEntity<ApiResponse<SpeakingSubmissionDto>> submitSpeaking(
            @RequestParam Long questionId,
            @RequestParam("audio") MultipartFile audioFile
    ) throws IOException {
        SpeakingSubmissionDto submission = speakingService.submitSpeaking(questionId, audioFile);
        return ResponseEntity.ok(ApiResponse.success("Speaking submission successful", submission));
    }

    @GetMapping("/history")
    @Operation(summary = "Get user's speaking submission history")
    public ResponseEntity<ApiResponse<List<SpeakingSubmissionDto>>> getHistory() {
        List<SpeakingSubmissionDto> submissions = speakingService.getUserSubmissions();
        return ResponseEntity.ok(ApiResponse.success(submissions));
    }
}
