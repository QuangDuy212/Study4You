package com.englishskillstudio.service;

import com.englishskillstudio.domain.Question;
import com.englishskillstudio.domain.SpeakingSubmission;
import com.englishskillstudio.domain.User;
import com.englishskillstudio.dto.speaking.SpeakingSubmissionDto;
import com.englishskillstudio.exception.ResourceNotFoundException;
import com.englishskillstudio.repository.QuestionRepository;
import com.englishskillstudio.repository.SpeakingSubmissionRepository;
import com.englishskillstudio.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SpeakingService {

    private final SpeakingSubmissionRepository speakingSubmissionRepository;
    private final QuestionRepository questionRepository;
    private final UserRepository userRepository;

    private static final String UPLOAD_DIR = "uploads/speaking/";

    @Transactional
    public SpeakingSubmissionDto submitSpeaking(Long questionId, MultipartFile audioFile) throws IOException {
        User currentUser = getCurrentUser();
        
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found"));

        // Save audio file
        String audioUrl = saveAudioFile(audioFile);

        // Placeholder AI score (in real implementation, call AI service)
        Double aiScore = generatePlaceholderScore();

        SpeakingSubmission submission = SpeakingSubmission.builder()
                .user(currentUser)
                .question(question)
                .audioUrl(audioUrl)
                .aiScore(aiScore)
                .feedback("AI feedback will be generated here")
                .build();

        submission = speakingSubmissionRepository.save(submission);

        return toDto(submission);
    }

    public List<SpeakingSubmissionDto> getUserSubmissions() {
        User currentUser = getCurrentUser();
        return speakingSubmissionRepository.findByUserId(currentUser.getId())
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private String saveAudioFile(MultipartFile file) throws IOException {
        String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
        Path uploadPath = Paths.get(UPLOAD_DIR);
        
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        
        Path filePath = uploadPath.resolve(fileName);
        Files.copy(file.getInputStream(), filePath);
        
        return "/uploads/speaking/" + fileName;
    }

    private Double generatePlaceholderScore() {
        // Placeholder: In production, integrate with AI scoring service
        return Math.random() * 10;
    }

    private SpeakingSubmissionDto toDto(SpeakingSubmission submission) {
        return SpeakingSubmissionDto.builder()
                .id(submission.getId())
                .questionId(submission.getQuestion().getId())
                .questionContent(submission.getQuestion().getContent())
                .audioUrl(submission.getAudioUrl())
                .aiScore(submission.getAiScore())
                .feedback(submission.getFeedback())
                .createdAt(submission.getCreatedAt())
                .build();
    }

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}
