package com.englishskillstudio.config;

import com.englishskillstudio.domain.*;
import com.englishskillstudio.repository.*;
import com.englishskillstudio.util.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.ArrayList;
import java.util.List;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class DataLoader {

    private final UserRepository userRepository;
    private final TestRepository testRepository;
    private final PartRepository partRepository;
    private final QuestionRepository questionRepository;
    private final OptionRepository optionRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner loadData() {
        return args -> {
            if (userRepository.count() > 0) {
                log.info("Data already loaded, skipping sample data creation");
                return;
            }

            log.info("Loading sample data...");

            // Create Admin User
            User admin = User.builder()
                    .email("admin@study4you.com")
                    .password(passwordEncoder.encode("admin123"))
                    .fullName("Admin User")
                    .role(UserRole.ADMIN)
                    .status(UserStatus.ACTIVE)
                    .build();
            admin = userRepository.save(admin);

            // Create Regular User
            User user = User.builder()
                    .email("user@study4you.com")
                    .password(passwordEncoder.encode("user123"))
                    .fullName("Test User")
                    .role(UserRole.USER)
                    .status(UserStatus.ACTIVE)
                    .build();
            user = userRepository.save(user);

            // Create Sample TOEIC Test
            Test toeicTest = Test.builder()
                    .title("TOEIC Practice Test 1")
                    .type(TestType.TOEIC)
                    .durationMinutes(120)
                    .status(TestStatus.ACTIVE)
                    .createdBy(admin)
                    .build();
            toeicTest = testRepository.save(toeicTest);

            // Create Part 1 - Listening
            Part part1 = Part.builder()
                    .test(toeicTest)
                    .partNumber(1)
                    .description("Photographs - Listen and choose the best description")
                    .build();
            part1 = partRepository.save(part1);

            // Create Questions for Part 1
            createSampleQuestion(part1, 
                "Look at the picture and choose the best description.",
                "https://example.com/images/toeic-part1-q1.jpg",
                "https://example.com/audio/toeic-part1-q1.mp3",
                List.of(
                    new String[]{"A", "The woman is sitting at a desk.", "false"},
                    new String[]{"B", "The woman is standing near a window.", "true"},
                    new String[]{"C", "The woman is walking down the stairs.", "false"},
                    new String[]{"D", "The woman is opening a door.", "false"}
                ));

            createSampleQuestion(part1,
                "Look at the picture and choose the best description.",
                "https://example.com/images/toeic-part1-q2.jpg",
                "https://example.com/audio/toeic-part1-q2.mp3",
                List.of(
                    new String[]{"A", "The man is reading a newspaper.", "false"},
                    new String[]{"B", "The man is typing on a computer.", "true"},
                    new String[]{"C", "The man is talking on the phone.", "false"},
                    new String[]{"D", "The man is writing a letter.", "false"}
                ));

            // Create Part 5 - Reading
            Part part5 = Part.builder()
                    .test(toeicTest)
                    .partNumber(5)
                    .description("Incomplete Sentences - Choose the best answer")
                    .build();
            part5 = partRepository.save(part5);

            createSampleQuestion(part5,
                "The new product will be _____ next month.",
                null, null,
                List.of(
                    new String[]{"A", "launch", "false"},
                    new String[]{"B", "launching", "false"},
                    new String[]{"C", "launched", "true"},
                    new String[]{"D", "launches", "false"}
                ));

            createSampleQuestion(part5,
                "Please _____ the report by Friday.",
                null, null,
                List.of(
                    new String[]{"A", "submit", "true"},
                    new String[]{"B", "submits", "false"},
                    new String[]{"C", "submitted", "false"},
                    new String[]{"D", "submitting", "false"}
                ));

            // Create Sample IELTS Test
            Test ieltsTest = Test.builder()
                    .title("IELTS Academic Practice Test 1")
                    .type(TestType.IELTS)
                    .durationMinutes(180)
                    .status(TestStatus.ACTIVE)
                    .createdBy(admin)
                    .build();
            ieltsTest = testRepository.save(ieltsTest);

            // Create Reading Part
            Part ieltsReading = Part.builder()
                    .test(ieltsTest)
                    .partNumber(1)
                    .description("Academic Reading - Multiple Choice")
                    .build();
            ieltsReading = partRepository.save(ieltsReading);

            createSampleQuestion(ieltsReading,
                "According to the passage, what is the main cause of climate change?",
                null, null,
                List.of(
                    new String[]{"A", "Natural weather patterns", "false"},
                    new String[]{"B", "Human activities and greenhouse gas emissions", "true"},
                    new String[]{"C", "Solar radiation changes", "false"},
                    new String[]{"D", "Volcanic eruptions", "false"}
                ));

            log.info("Sample data loaded successfully!");
            log.info("Admin credentials: admin@study4you.com / admin123");
            log.info("User credentials: user@study4you.com / user123");
        };
    }

    private void createSampleQuestion(Part part, String content, String imageUrl, String audioUrl, 
                                     List<String[]> optionsData) {
        Question question = Question.builder()
                .part(part)
                .content(content)
                .imageUrl(imageUrl)
                .audioUrl(audioUrl)
                .difficulty(Difficulty.MEDIUM)
                .score(1)
                .build();
        question = questionRepository.save(question);

        for (String[] optionData : optionsData) {
            Option option = Option.builder()
                    .question(question)
                    .label(optionData[0])
                    .content(optionData[1])
                    .isCorrect(Boolean.parseBoolean(optionData[2]))
                    .build();
            optionRepository.save(option);
        }
    }
}
