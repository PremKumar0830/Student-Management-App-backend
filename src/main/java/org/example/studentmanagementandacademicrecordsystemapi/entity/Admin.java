package org.example.studentmanagementandacademicrecordsystemapi.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

@Entity
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Long internalId;
    private String email;
    private String password;
    private String phoneNo;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Admin( String name, String email, String phoneNo,String password) {
        this.name = name;
        this.email = email;
        this.phoneNo = phoneNo;
        this.password =password;
    }
}
