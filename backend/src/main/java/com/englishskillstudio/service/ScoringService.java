package com.englishskillstudio.service;

import com.englishskillstudio.domain.*;
import com.englishskillstudio.dto.test.SubmitTestRequest;
import com.englishskillstudio.dto.test.TestResultDto;
import com.englishskillstudio.exception.BadRequestException;
import com.englishskillstudio.exception.ResourceNotFoundException;
import com.englishskillstudio.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ScoringService {

    private final TestAttemptRepository testAttemptRepository;
    private final QuestionRepository questionRepository;
    private final OptionRepository optionRepository;
    private final AnswerRepository answerRepository;

    @Transactional
    public TestResultDto submitAndScore(SubmitTestRequest request) {
        TestAttempt attempt = testAttemptRepository.findById(request.getAttemptId())
                .orElseThrow(() -> new ResourceNotFoundException("Test attempt not found"));

        if (attempt.getCompleted()) {
            throw new BadRequestException("Test already completed");
        }

        List<Answer> answers = new ArrayList<>();
        List<TestResultDto.AnswerResultDto> answerResults = new ArrayList<>();
        int correctCount = 0;
        int totalScore = 0;

        for (SubmitTestRequest.AnswerSubmission submission : request.getAnswers()) {
            Question question = questionRepository.findById(submission.getQuestionId())
                    .orElseThrow(() -> new ResourceNotFoundException("Question not found"));

            Option selectedOption = optionRepository.findById(submission.getSelectedOptionId())
                    .orElseThrow(() -> new ResourceNotFoundException("Option not found"));

            boolean isCorrect = selectedOption.getIsCorrect();
            
            Answer answer = Answer.builder()
                    .attempt(attempt)
                    .question(question)
                    .selectedOption(selectedOption)
                    .isCorrect(isCorrect)
                    .build();

            answers.add(answer);

            if (isCorrect) {
                correctCount++;
                totalScore += question.getScore();
            }

            // Find correct option for result
            Option correctOption = question.getOptions().stream()
                    .filter(Option::getIsCorrect)
                    .findFirst()
                    .orElse(null);

            answerResults.add(TestResultDto.AnswerResultDto.builder()
                    .questionId(question.getId())
                    .questionContent(question.getContent())
                    .selectedOptionId(selectedOption.getId())
                    .correctOptionId(correctOption != null ? correctOption.getId() : null)
                    .isCorrect(isCorrect)
                    .build());
        }

        answerRepository.saveAll(answers);

        int wrongCount = request.getAnswers().size() - correctCount;
        attempt.setEndTime(LocalDateTime.now());
        attempt.setTotalScore(totalScore);
        attempt.setCorrectAnswers(correctCount);
        attempt.setWrongAnswers(wrongCount);
        attempt.setCompleted(true);
        testAttemptRepository.save(attempt);

        double percentage = (double) correctCount / request.getAnswers().size() * 100;

        return TestResultDto.builder()
                .attemptId(attempt.getId())
                .totalScore(totalScore)
                .correctAnswers(correctCount)
                .wrongAnswers(wrongCount)
                .totalQuestions(request.getAnswers().size())
                .percentage(percentage)
                .answerResults(answerResults)
                .build();
    }

    public TestResultDto getTestResult(Long attemptId) {
        TestAttempt attempt = testAttemptRepository.findById(attemptId)
                .orElseThrow(() -> new ResourceNotFoundException("Test attempt not found"));

        if (!attempt.getCompleted()) {
            throw new BadRequestException("Test not completed yet");
        }

        List<Answer> answers = answerRepository.findByAttemptId(attemptId);
        List<TestResultDto.AnswerResultDto> answerResults = new ArrayList<>();

        for (Answer answer : answers) {
            Option correctOption = answer.getQuestion().getOptions().stream()
                    .filter(Option::getIsCorrect)
                    .findFirst()
                    .orElse(null);

            answerResults.add(TestResultDto.AnswerResultDto.builder()
                    .questionId(answer.getQuestion().getId())
                    .questionContent(answer.getQuestion().getContent())
                    .selectedOptionId(answer.getSelectedOption().getId())
                    .correctOptionId(correctOption != null ? correctOption.getId() : null)
                    .isCorrect(answer.getIsCorrect())
                    .build());
        }

        double percentage = (double) attempt.getCorrectAnswers() / answers.size() * 100;

        return TestResultDto.builder()
                .attemptId(attempt.getId())
                .totalScore(attempt.getTotalScore())
                .correctAnswers(attempt.getCorrectAnswers())
                .wrongAnswers(attempt.getWrongAnswers())
                .totalQuestions(answers.size())
                .percentage(percentage)
                .answerResults(answerResults)
                .build();
    }
}
