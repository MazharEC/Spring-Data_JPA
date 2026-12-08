package com.example.springDataJpa.repository;

import com.example.springDataJpa.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Long> {


    List<Patient> id(Long id);
}
