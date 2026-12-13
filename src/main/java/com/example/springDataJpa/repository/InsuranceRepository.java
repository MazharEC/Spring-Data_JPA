package com.example.springDataJpa.repository;

import com.example.springDataJpa.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}