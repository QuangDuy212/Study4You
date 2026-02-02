package com.englishskillstudio.service;

import com.englishskillstudio.domain.Part;
import com.englishskillstudio.domain.Question;
import com.englishskillstudio.domain.Test;
import com.englishskillstudio.dto.part.PartRequest;
import com.englishskillstudio.dto.test.PartDto;
import com.englishskillstudio.exception.BadRequestException;
import com.englishskillstudio.exception.ResourceNotFoundException;
import com.englishskillstudio.mapper.PartMapper;
import com.englishskillstudio.repository.PartRepository;
import com.englishskillstudio.repository.QuestionRepository;
import com.englishskillstudio.repository.TestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AdminPartService {

    private final PartRepository partRepository;
    private final TestRepository testRepository;
    private final QuestionRepository questionRepository;
    private final PartMapper partMapper;

    @Transactional
    public PartDto createPart(Long testId, PartRequest request) {
        Test test = testRepository.findById(testId)
                .orElseThrow(() -> new ResourceNotFoundException("Test not found with id: " + testId));

        Part part = Part.builder()
                .test(test)
                .partNumber(request.getPartNumber())
                .description(request.getDescription())
                .build();

        part = partRepository.save(part);
        return partMapper.toDto(part);
    }

    @Transactional
    public PartDto updatePart(Long testId, Long partId, PartRequest request) {
        Part part = partRepository.findById(partId)
                .orElseThrow(() -> new ResourceNotFoundException("Part not found with id: " + partId));

        if (!part.getTest().getId().equals(testId)) {
            throw new BadRequestException("Part does not belong to this test");
        }

        part.setPartNumber(request.getPartNumber());
        part.setDescription(request.getDescription());

        part = partRepository.save(part);
        return partMapper.toDto(part);
    }

    @Transactional
    public void deletePart(Long testId, Long partId) {
        Part part = partRepository.findById(partId)
                .orElseThrow(() -> new ResourceNotFoundException("Part not found with id: " + partId));

        if (!part.getTest().getId().equals(testId)) {
            throw new BadRequestException("Part does not belong to this test");
        }

        partRepository.deleteById(partId);
    }

    @Transactional
    public void assignQuestionToPart(Long testId, Long partId, Long questionId) {
        Part part = partRepository.findById(partId)
                .orElseThrow(() -> new ResourceNotFoundException("Part not found with id: " + partId));

        if (!part.getTest().getId().equals(testId)) {
            throw new BadRequestException("Part does not belong to this test");
        }

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found with id: " + questionId));

        question.setPart(part);
        questionRepository.save(question);
    }

    @Transactional
    public void removeQuestionFromPart(Long testId, Long partId, Long questionId) {
        Part part = partRepository.findById(partId)
                .orElseThrow(() -> new ResourceNotFoundException("Part not found with id: " + partId));

        if (!part.getTest().getId().equals(testId)) {
            throw new BadRequestException("Part does not belong to this test");
        }

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found with id: " + questionId));

        if (!question.getPart().getId().equals(partId)) {
            throw new BadRequestException("Question does not belong to this part");
        }

        // Note: In a real scenario, you might want to move to a default part or handle differently
        questionRepository.deleteById(questionId);
    }
}
