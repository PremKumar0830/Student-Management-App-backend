package org.example.studentmanagementandacademicrecordsystemapi.dto;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

public class StudentLoginResponseDto {

    private String name;
    private String message;

    public StudentLoginResponseDto(String name, String message) {
        this.name = name;
        this.message = message;
    }
}
