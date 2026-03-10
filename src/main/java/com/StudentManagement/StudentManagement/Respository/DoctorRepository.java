package com.StudentManagement.StudentManagement.Respository;

import com.StudentManagement.StudentManagement.Entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {
}
