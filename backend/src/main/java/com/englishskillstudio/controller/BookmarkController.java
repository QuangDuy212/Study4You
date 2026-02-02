package com.englishskillstudio.controller;

import com.englishskillstudio.domain.User;
import com.englishskillstudio.dto.ApiResponse;
import com.englishskillstudio.dto.user.BookmarkDto;
import com.englishskillstudio.dto.user.FavoriteDto;
import com.englishskillstudio.service.BookmarkService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "Bookmarks & Favorites", description = "User bookmarks and favorites management APIs")
public class BookmarkController {

    private final BookmarkService bookmarkService;

    @GetMapping("/bookmarks/questions")
    @Operation(summary = "Get bookmarked questions")
    public ResponseEntity<ApiResponse<List<BookmarkDto>>> getBookmarkedQuestions() {
        Long userId = getCurrentUserId();
        List<BookmarkDto> bookmarks = bookmarkService.getBookmarkedQuestions(userId);
        return ResponseEntity.ok(ApiResponse.success(bookmarks));
    }

    @PostMapping("/bookmarks/questions/{questionId}")
    @Operation(summary = "Bookmark a question")
    public ResponseEntity<ApiResponse<BookmarkDto>> bookmarkQuestion(@PathVariable Long questionId) {
        Long userId = getCurrentUserId();
        BookmarkDto bookmark = bookmarkService.bookmarkQuestion(userId, questionId);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Question bookmarked successfully", bookmark));
    }

    @DeleteMapping("/bookmarks/questions/{questionId}")
    @Operation(summary = "Remove bookmark")
    public ResponseEntity<ApiResponse<Void>> removeBookmark(@PathVariable Long questionId) {
        Long userId = getCurrentUserId();
        bookmarkService.removeBookmark(userId, questionId);
        return ResponseEntity.ok(ApiResponse.success("Bookmark removed successfully", null));
    }

    @GetMapping("/favorites/tests")
    @Operation(summary = "Get favorite tests")
    public ResponseEntity<ApiResponse<List<FavoriteDto>>> getFavoriteTests() {
        Long userId = getCurrentUserId();
        List<FavoriteDto> favorites = bookmarkService.getFavoriteTests(userId);
        return ResponseEntity.ok(ApiResponse.success(favorites));
    }

    @PostMapping("/favorites/tests/{testId}")
    @Operation(summary = "Add test to favorites")
    public ResponseEntity<ApiResponse<FavoriteDto>> favoriteTest(@PathVariable Long testId) {
        Long userId = getCurrentUserId();
        FavoriteDto favorite = bookmarkService.favoriteTest(userId, testId);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Test added to favorites successfully", favorite));
    }

    @DeleteMapping("/favorites/tests/{testId}")
    @Operation(summary = "Remove test from favorites")
    public ResponseEntity<ApiResponse<Void>> removeFavorite(@PathVariable Long testId) {
        Long userId = getCurrentUserId();
        bookmarkService.removeFavorite(userId, testId);
        return ResponseEntity.ok(ApiResponse.success("Test removed from favorites successfully", null));
    }

    private Long getCurrentUserId() {
        return ((User) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getId();
    }
}
