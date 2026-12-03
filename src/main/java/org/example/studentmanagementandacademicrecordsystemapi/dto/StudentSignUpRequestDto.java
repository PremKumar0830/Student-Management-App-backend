package org.example.studentmanagementandacademicrecordsystemapi.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor


public class StudentSignUpRequestDto {
    @Column(unique = true)
    @Email
    @NotBlank(message = "Email cannot be blank")
    private String email;

    @NotBlank(message = "Name cannot be blank")
    @Size(min = 4, max = 25)
    private String name;

    @Column(unique = true)
    @Max(value = 10,message = "Should be 10 characters")
    @Min(value = 10,message = "Should be 10 characters")
    @NotBlank(message = "Phone-no cannot be blank")
    private String phoneNo;

    @NotBlank(message = "Password cannot be blank")
    @Size(min = 8, max = 12,message = "Min length should be 8 and max 12")
    private String password;

    public StudentSignUpRequestDto(String email, String name, String phoneNo, String password) {
        this.email = email;
        this.name = name;
        this.phoneNo = phoneNo;
        this.password = password;
    }
}
