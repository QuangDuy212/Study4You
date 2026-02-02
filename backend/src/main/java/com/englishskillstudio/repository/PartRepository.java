package com.englishskillstudio.repository;

import com.englishskillstudio.domain.Part;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PartRepository extends JpaRepository<Part, Long> {
    List<Part> findByTestIdOrderByPartNumber(Long testId);
}
