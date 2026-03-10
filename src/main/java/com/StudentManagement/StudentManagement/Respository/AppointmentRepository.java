package com.StudentManagement.StudentManagement.Respository;

import com.StudentManagement.StudentManagement.Entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment,Long> {
    List<Appointment> findAppointmentsByDoctorId(Long doctorId);

}
