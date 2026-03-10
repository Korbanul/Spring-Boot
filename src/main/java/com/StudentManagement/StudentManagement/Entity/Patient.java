package com.StudentManagement.StudentManagement.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private  String username;
    private String email;
    private String password;
    private String Bloodgroup;

    @MapsId
    @OneToOne
    private Users users;
}
