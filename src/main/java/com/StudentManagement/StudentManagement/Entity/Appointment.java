package com.StudentManagement.StudentManagement.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long appointmentId;
    private String time;
    private String date;
    private String roomNumber;

    @JoinColumn(name = "doctor_id") // Specifies the Foreign Key colum
    @ManyToOne

    private Doctor doctor;


}
