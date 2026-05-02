package com.klef.fsad.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.entity.Hospital;

public interface Repository extends JpaRepository<Hospital, Long> {
}