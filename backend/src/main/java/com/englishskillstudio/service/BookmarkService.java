package com.englishskillstudio.service;

import com.englishskillstudio.domain.FavoriteTest;
import com.englishskillstudio.domain.QuestionBookmark;
import com.englishskillstudio.domain.Test;
import com.englishskillstudio.domain.User;
import com.englishskillstudio.dto.user.BookmarkDto;
import com.englishskillstudio.dto.user.FavoriteDto;
import com.englishskillstudio.exception.BadRequestException;
import com.englishskillstudio.exception.ResourceNotFoundException;
import com.englishskillstudio.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookmarkService {

    private final QuestionBookmarkRepository bookmarkRepository;
    private final FavoriteTestRepository favoriteTestRepository;
    private final QuestionRepository questionRepository;
    private final TestRepository testRepository;
    private final UserRepository userRepository;

    @Transactional
    public BookmarkDto bookmarkQuestion(Long userId, Long questionId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        var question = questionRepository.findById(questionId)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found with id: " + questionId));

        if (bookmarkRepository.existsByUserIdAndQuestionId(userId, questionId)) {
            throw new BadRequestException("Question already bookmarked");
        }

        QuestionBookmark bookmark = QuestionBookmark.builder()
                .user(user)
                .question(question)
                .build();

        bookmark = bookmarkRepository.save(bookmark);

        return toBookmarkDto(bookmark);
    }

    @Transactional
    public void removeBookmark(Long userId, Long questionId) {
        if (!bookmarkRepository.existsByUserIdAndQuestionId(userId, questionId)) {
            throw new ResourceNotFoundException("Bookmark not found");
        }
        bookmarkRepository.deleteByUserIdAndQuestionId(userId, questionId);
    }

    public List<BookmarkDto> getBookmarkedQuestions(Long userId) {
        List<QuestionBookmark> bookmarks = bookmarkRepository.findByUserIdOrderByCreatedAtDesc(userId);
        return bookmarks.stream()
                .map(this::toBookmarkDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public FavoriteDto favoriteTest(Long userId, Long testId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Test test = testRepository.findById(testId)
                .orElseThrow(() -> new ResourceNotFoundException("Test not found with id: " + testId));

        if (favoriteTestRepository.existsByUserIdAndTestId(userId, testId)) {
            throw new BadRequestException("Test already in favorites");
        }

        FavoriteTest favorite = FavoriteTest.builder()
                .user(user)
                .test(test)
                .build();

        favorite = favoriteTestRepository.save(favorite);

        return toFavoriteDto(favorite);
    }

    @Transactional
    public void removeFavorite(Long userId, Long testId) {
        if (!favoriteTestRepository.existsByUserIdAndTestId(userId, testId)) {
            throw new ResourceNotFoundException("Favorite not found");
        }
        favoriteTestRepository.deleteByUserIdAndTestId(userId, testId);
    }

    public List<FavoriteDto> getFavoriteTests(Long userId) {
        List<FavoriteTest> favorites = favoriteTestRepository.findByUserIdOrderByCreatedAtDesc(userId);
        return favorites.stream()
                .map(this::toFavoriteDto)
                .collect(Collectors.toList());
    }

    private BookmarkDto toBookmarkDto(QuestionBookmark bookmark) {
        return BookmarkDto.builder()
                .id(bookmark.getId())
                .questionId(bookmark.getQuestion().getId())
                .questionContent(bookmark.getQuestion().getContent())
                .partDescription(bookmark.getQuestion().getPart().getDescription())
                .createdAt(bookmark.getCreatedAt())
                .build();
    }

    private FavoriteDto toFavoriteDto(FavoriteTest favorite) {
        return FavoriteDto.builder()
                .id(favorite.getId())
                .testId(favorite.getTest().getId())
                .testTitle(favorite.getTest().getTitle())
                .testType(favorite.getTest().getType().name())
                .durationMinutes(favorite.getTest().getDurationMinutes())
                .createdAt(favorite.getCreatedAt())
                .build();
    }
}
