package com.interviewhub.sheet.repository;

import com.interviewhub.sheet.entity.Sheet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SheetRepository extends JpaRepository<Sheet, UUID> {
    boolean existsByNameIgnoreCase(String name);
}
