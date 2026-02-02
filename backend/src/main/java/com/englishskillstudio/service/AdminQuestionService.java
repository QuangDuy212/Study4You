package com.englishskillstudio.service;

import com.englishskillstudio.domain.Option;
import com.englishskillstudio.domain.Part;
import com.englishskillstudio.domain.Question;
import com.englishskillstudio.dto.question.QuestionDetailDto;
import com.englishskillstudio.dto.question.QuestionRequest;
import com.englishskillstudio.exception.ResourceNotFoundException;
import com.englishskillstudio.repository.OptionRepository;
import com.englishskillstudio.repository.PartRepository;
import com.englishskillstudio.repository.QuestionRepository;
import com.englishskillstudio.util.Difficulty;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminQuestionService {

    private final QuestionRepository questionRepository;
    private final OptionRepository optionRepository;
    private final PartRepository partRepository;

    public List<QuestionDetailDto> getAllQuestions(Difficulty difficulty, Long partId) {
        List<Question> questions;
        
        if (difficulty != null && partId != null) {
            questions = questionRepository.findAll().stream()
                    .filter(q -> q.getDifficulty() == difficulty && q.getPart().getId().equals(partId))
                    .collect(Collectors.toList());
        } else if (difficulty != null) {
            questions = questionRepository.findAll().stream()
                    .filter(q -> q.getDifficulty() == difficulty)
                    .collect(Collectors.toList());
        } else if (partId != null) {
            questions = questionRepository.findByPartId(partId);
        } else {
            questions = questionRepository.findAll();
        }

        return questions.stream()
                .map(this::toDetailDto)
                .collect(Collectors.toList());
    }

    public QuestionDetailDto getQuestionById(Long id) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found with id: " + id));
        return toDetailDto(question);
    }

    @Transactional
    public QuestionDetailDto createQuestion(Long partId, QuestionRequest request) {
        Part part = partRepository.findById(partId)
                .orElseThrow(() -> new ResourceNotFoundException("Part not found with id: " + partId));

        Question question = Question.builder()
                .part(part)
                .content(request.getContent())
                .imageUrl(request.getImageUrl())
                .audioUrl(request.getAudioUrl())
                .difficulty(request.getDifficulty())
                .score(request.getScore())
                .build();

        question = questionRepository.save(question);

        if (request.getOptions() != null) {
            for (QuestionRequest.OptionRequest optionReq : request.getOptions()) {
                Option option = Option.builder()
                        .question(question)
                        .label(optionReq.getLabel())
                        .content(optionReq.getContent())
                        .isCorrect(optionReq.getIsCorrect())
                        .build();
                optionRepository.save(option);
            }
        }

        return toDetailDto(questionRepository.findById(question.getId()).get());
    }

    @Transactional
    public QuestionDetailDto updateQuestion(Long id, QuestionRequest request) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found with id: " + id));

        question.setContent(request.getContent());
        question.setImageUrl(request.getImageUrl());
        question.setAudioUrl(request.getAudioUrl());
        question.setDifficulty(request.getDifficulty());
        question.setScore(request.getScore());

        question = questionRepository.save(question);

        // Update options if provided
        if (request.getOptions() != null) {
            // Delete existing options
            optionRepository.deleteAll(question.getOptions());
            
            // Create new options
            for (QuestionRequest.OptionRequest optionReq : request.getOptions()) {
                Option option = Option.builder()
                        .question(question)
                        .label(optionReq.getLabel())
                        .content(optionReq.getContent())
                        .isCorrect(optionReq.getIsCorrect())
                        .build();
                optionRepository.save(option);
            }
        }

        return toDetailDto(questionRepository.findById(question.getId()).get());
    }

    @Transactional
    public void deleteQuestion(Long id) {
        if (!questionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Question not found with id: " + id);
        }
        questionRepository.deleteById(id);
    }

    @Transactional
    public QuestionDetailDto duplicateQuestion(Long id) {
        Question original = questionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found with id: " + id));

        Question duplicate = Question.builder()
                .part(original.getPart())
                .content(original.getContent() + " (Copy)")
                .imageUrl(original.getImageUrl())
                .audioUrl(original.getAudioUrl())
                .difficulty(original.getDifficulty())
                .score(original.getScore())
                .build();

        duplicate = questionRepository.save(duplicate);

        // Duplicate options
        for (Option originalOption : original.getOptions()) {
            Option duplicateOption = Option.builder()
                    .question(duplicate)
                    .label(originalOption.getLabel())
                    .content(originalOption.getContent())
                    .isCorrect(originalOption.getIsCorrect())
                    .build();
            optionRepository.save(duplicateOption);
        }

        return toDetailDto(questionRepository.findById(duplicate.getId()).get());
    }

    private QuestionDetailDto toDetailDto(Question question) {
        List<QuestionDetailDto.OptionDetailDto> optionDtos = question.getOptions().stream()
                .map(option -> QuestionDetailDto.OptionDetailDto.builder()
                        .id(option.getId())
                        .label(option.getLabel())
                        .content(option.getContent())
                        .isCorrect(option.getIsCorrect())
                        .build())
                .collect(Collectors.toList());

        return QuestionDetailDto.builder()
                .id(question.getId())
                .content(question.getContent())
                .imageUrl(question.getImageUrl())
                .audioUrl(question.getAudioUrl())
                .difficulty(question.getDifficulty())
                .score(question.getScore())
                .partId(question.getPart().getId())
                .partDescription(question.getPart().getDescription())
                .options(optionDtos)
                .build();
    }
}
