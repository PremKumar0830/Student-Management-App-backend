package org.example.studentmanagementandacademicrecordsystemapi.dto;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

public class StudentLoginDto {

    private String emailOrPhoneNo;
    private String passWord;

    public StudentLoginDto(String emailOrPhoneNo, String passWord) {
        this.emailOrPhoneNo = emailOrPhoneNo;
        this.passWord = passWord;
    }
}
