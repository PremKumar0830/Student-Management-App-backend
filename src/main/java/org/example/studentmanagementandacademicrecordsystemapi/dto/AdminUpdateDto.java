package org.example.studentmanagementandacademicrecordsystemapi.dto;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor

public class AdminUpdateDto {

    private String password;
    private String phoneNo;

    public AdminUpdateDto(String password, String phoneNo) {
        this.password = password;
        this.phoneNo = phoneNo;
    }
}
