package org.example.studentmanagementandacademicrecordsystemapi.dto;

import org.springframework.stereotype.Component;

import jakarta.websocket.server.ServerEndpoint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

@Component
public class CreatedStudentResponseDto {

    private Long id;
    private String enrollmentId;
    private String message;
    private String email;

    public CreatedStudentResponseDto(Long id, String enrollmentId, String message, String email) {
        this.id = id;
        this.enrollmentId = enrollmentId;
        this.message = message;
        this.email = email;
    }
}
