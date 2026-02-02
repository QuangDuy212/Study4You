package com.englishskillstudio.repository;

import com.englishskillstudio.domain.Test;
import com.englishskillstudio.util.TestStatus;
import com.englishskillstudio.util.TestType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestRepository extends JpaRepository<Test, Long> {
    List<Test> findByStatus(TestStatus status);
    List<Test> findByType(TestType type);
    List<Test> findByStatusAndType(TestStatus status, TestType type);
}
