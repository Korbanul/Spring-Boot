package com.StudentManagement.StudentManagement.Respository;

import com.StudentManagement.StudentManagement.Entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient,Long> {
}
