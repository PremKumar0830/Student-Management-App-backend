package org.example.studentmanagementandacademicrecordsystemapi.dto;

import org.hibernate.validator.constraints.Length;
import org.springframework.stereotype.Component;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

@Component
public class NewAdminDto {

    @NotBlank
    @Size(min = 4,max = 25,message = "Cannot be blank")
    private String name;

    @NotBlank
    @Email
    @Column(unique = true,updatable = false)
    private String email;

    @NotBlank
    @Size(min = 8 ,max = 12,message = "Password must be between 8-12 characters long")
    private String password;

    @NotBlank
    @Positive
    @Length(max = 10,min = 10,message = "Should no be blank")
    private String phoneNo;


    public NewAdminDto(String name, String email, String password, String phoneNo) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.phoneNo = phoneNo;
    }
}
