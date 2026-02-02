package com.englishskillstudio.service;

import com.englishskillstudio.domain.User;
import com.englishskillstudio.dto.admin.UpdateUserRoleRequest;
import com.englishskillstudio.dto.admin.UpdateUserStatusRequest;
import com.englishskillstudio.dto.admin.UserDetailDto;
import com.englishskillstudio.exception.ResourceNotFoundException;
import com.englishskillstudio.repository.TestAttemptRepository;
import com.englishskillstudio.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminUserService {

    private final UserRepository userRepository;
    private final TestAttemptRepository attemptRepository;
    private final PasswordEncoder passwordEncoder;

    public List<UserDetailDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::toDetailDto)
                .collect(Collectors.toList());
    }

    public UserDetailDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        return toDetailDto(user);
    }

    @Transactional
    public UserDetailDto updateUserRole(Long id, UpdateUserRoleRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        user.setRole(request.getRole());
        user = userRepository.save(user);

        return toDetailDto(user);
    }

    @Transactional
    public UserDetailDto updateUserStatus(Long id, UpdateUserStatusRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        user.setStatus(request.getStatus());
        user = userRepository.save(user);

        return toDetailDto(user);
    }

    @Transactional
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }

    @Transactional
    public void resetUserPassword(Long id, String newPassword) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }

    private UserDetailDto toDetailDto(User user) {
        var attempts = attemptRepository.findByUserIdOrderByStartTimeDesc(user.getId());
        var avgScore = attempts.stream()
                .filter(a -> a.getTotalScore() != null)
                .mapToDouble(a -> a.getTotalScore())
                .average()
                .orElse(0.0);

        return UserDetailDto.builder()
                .id(user.getId())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .role(user.getRole())
                .status(user.getStatus())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .totalAttempts(attempts.size())
                .averageScore(avgScore)
                .build();
    }
}
