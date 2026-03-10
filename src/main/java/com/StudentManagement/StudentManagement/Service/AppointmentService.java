package com.StudentManagement.StudentManagement.Service;

import com.StudentManagement.StudentManagement.Dto.AppointmentRequestDto;
import com.StudentManagement.StudentManagement.Dto.AppointmentResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public interface AppointmentService {

    List<AppointmentResponseDto> getAllAppointmentsOfTheDoctor(Long id);

    AppointmentResponseDto addAppointmentForTheDoctor(Long id, AppointmentRequestDto appointmentRequestDto);
}
