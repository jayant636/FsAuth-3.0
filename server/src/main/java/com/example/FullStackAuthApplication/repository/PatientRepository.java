package com.example.FullStackAuthApplication.repository;

import com.example.FullStackAuthApplication.entity.PatientEntity;
import com.example.FullStackAuthApplication.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface PatientRepository extends JpaRepository<PatientEntity, Long> {
    UserEntity findByEmail(String email);
}
