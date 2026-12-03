package org.example.studentmanagementandacademicrecordsystemapi.dto;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class StudentSignUpResponseDto {

    private String name;
    private String email;
    private String message;

    public StudentSignUpResponseDto(String name, String email) {
        this.name = name;
        this.email = email;
    }

}
