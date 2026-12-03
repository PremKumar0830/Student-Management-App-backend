package org.example.studentmanagementandacademicrecordsystemapi.entity;

import org.springframework.format.annotation.NumberFormat;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter

@Entity
public class StudentSignUp {

    private String email;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String phoneNo;
    private String password;
    private LocalDateTime signedUpAt;

    public StudentSignUp(String email, String name, String phoneNo, String password) {
        this.email = email;
        this.name = name;
        this.phoneNo = phoneNo;
        this.password = password;
    }
}
