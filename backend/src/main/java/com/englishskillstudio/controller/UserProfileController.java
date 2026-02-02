package com.englishskillstudio.controller;

import com.englishskillstudio.domain.User;
import com.englishskillstudio.dto.ApiResponse;
import com.englishskillstudio.dto.auth.UserDto;
import com.englishskillstudio.dto.user.ChangePasswordRequest;
import com.englishskillstudio.dto.user.UpdateProfileRequest;
import com.englishskillstudio.dto.user.UserStatisticsDto;
import com.englishskillstudio.repository.UserRepository;
import com.englishskillstudio.service.UserProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users/me")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "User Profile", description = "User profile management APIs")
public class UserProfileController {

    private final UserProfileService userProfileService;
    private final UserRepository userRepository;

    @GetMapping
    @Operation(summary = "Get current user profile")
    public ResponseEntity<ApiResponse<UserDto>> getUserProfile() {
        Long userId = getCurrentUserId();
        UserDto user = userProfileService.getUserProfile(userId);
        return ResponseEntity.ok(ApiResponse.success(user));
    }

    @PutMapping
    @Operation(summary = "Update user profile")
    public ResponseEntity<ApiResponse<UserDto>> updateProfile(
            @Valid @RequestBody UpdateProfileRequest request
    ) {
        Long userId = getCurrentUserId();
        UserDto user = userProfileService.updateProfile(userId, request);
        return ResponseEntity.ok(ApiResponse.success("Profile updated successfully", user));
    }

    @GetMapping("/statistics")
    @Operation(summary = "Get user statistics")
    public ResponseEntity<ApiResponse<UserStatisticsDto>> getStatistics() {
        Long userId = getCurrentUserId();
        UserStatisticsDto statistics = userProfileService.getStatistics(userId);
        return ResponseEntity.ok(ApiResponse.success(statistics));
    }

    @PutMapping("/change-password")
    @Operation(summary = "Change password")
    public ResponseEntity<ApiResponse<Void>> changePassword(
            @Valid @RequestBody ChangePasswordRequest request
    ) {
        Long userId = getCurrentUserId();
        userProfileService.changePassword(userId, request);
        return ResponseEntity.ok(ApiResponse.success("Password changed successfully", null));
    }

    private Long getCurrentUserId() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return user.getId();
    }
}
