package com.StudentManagement.StudentManagement.Service.impl;

import com.StudentManagement.StudentManagement.Dto.AppointmentRequestDto;
import com.StudentManagement.StudentManagement.Dto.AppointmentResponseDto;
import com.StudentManagement.StudentManagement.Entity.Appointment;
import com.StudentManagement.StudentManagement.Entity.Doctor;
import com.StudentManagement.StudentManagement.Respository.AppointmentRepository;
import com.StudentManagement.StudentManagement.Respository.DoctorRepository;
import com.StudentManagement.StudentManagement.Service.AppointmentService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class AppointmentServiceimpl implements AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final ModelMapper modelMapper;
    private final DoctorRepository doctorRepository;

    @Override
    public List<AppointmentResponseDto> getAllAppointmentsOfTheDoctor(Long id) {
        List<Appointment> appointments=appointmentRepository.findAppointmentsByDoctorId(id);

        return appointments.stream()
                .map(appointment -> modelMapper.map(appointment, AppointmentResponseDto.class))
                .toList();
    }

    @Override
    public AppointmentResponseDto addAppointmentForTheDoctor(Long id, AppointmentRequestDto appointmentRequestDto) {
        Doctor doctor = doctorRepository.findById(id).orElseThrow();
            Appointment appointment= Appointment.builder()
                    .time(appointmentRequestDto.getTime())
                    .date(appointmentRequestDto.getDate())
                     .roomNumber(appointmentRequestDto.getRoomNumber())
                    .doctor(doctor)
                    .build();
            appointmentRepository.save(appointment);
        return modelMapper.map(appointment, AppointmentResponseDto.class);
    }
}
