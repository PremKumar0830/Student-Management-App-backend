package org.example.studentmanagementandacademicrecordsystemapi.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.studentmanagementandacademicrecordsystemapi.pointcuts.ValidEnrollmentId;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StudentRequestDto {

    @NotBlank(message = "First name cannot be blank")
    @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
    private String firstName;

    @NotBlank(message = "Last name cannot be blank")
    @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
    private String lastName;

    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Password cannot be blank")
    @Size(min = 8, max = 12, message = "Password must be between 8 and 12 characters long")
    private String password;

    @NotBlank(message = "Phone number cannot be blank")
    @Length(min = 10, max = 10, message = "Phone number must be exactly 10 digits")
    private String phoneNo;

    @NotBlank(message = "Enrollment ID cannot be blank")
    @ValidEnrollmentId // Uses your custom regex validator annotation
    private String enrollmentId;

    @NotBlank(message = "Department cannot be blank")
    private String department;

    @Min(value = 1, message = "Current year must be at least 1")
    @Max(value = 5, message = "Current year cannot exceed 5")
    private int currentYear;

    @NotNull(message = "Date of birth cannot be null")
    @Past(message = "Date of birth must be in the past")
    private LocalDate dob;

    private String bloodGroup;

    @NotBlank(message = "Emergency contact cannot be blank")
    @Length(min = 10, max = 10, message = "Emergency contact must be exactly 10 digits")
    private String emergencyContact;
}