package com.StudentManagement.StudentManagement.Controller;

import com.StudentManagement.StudentManagement.Dto.AppointmentRequestDto;
import com.StudentManagement.StudentManagement.Dto.AppointmentResponseDto;
import com.StudentManagement.StudentManagement.Entity.Users;
import com.StudentManagement.StudentManagement.Service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctor")
@RequiredArgsConstructor
public class DoctorController {
    private final AppointmentService appointmentService;
    @GetMapping("/appointments")
    public ResponseEntity<List<AppointmentResponseDto>> getAllAppointments(){

        Users user= (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(appointmentService.getAllAppointmentsOfTheDoctor(user.getId()));
    }
    @PostMapping("/addappointment")
    public ResponseEntity< AppointmentResponseDto> addAppointment(@RequestBody AppointmentRequestDto appointmentRequestDto){

        Users user= (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(appointmentService.addAppointmentForTheDoctor(user.getId(),appointmentRequestDto));
    }
}
