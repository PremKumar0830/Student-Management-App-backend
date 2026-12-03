package org.example.studentmanagementandacademicrecordsystemapi.dto;


import java.time.LocalDateTime;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

public class ExceptionResponseDto {
    private LocalDateTime timeStamp;
    private int statusCode;
    private  String error;
    private String message;
    private  String path;

    public ExceptionResponseDto(LocalDateTime timeStamp, String message, int statusCode, String error, String path) {
        this.timeStamp = timeStamp;
        this.message = message;
        this.statusCode = statusCode;
        this.error = error;
        this.path = path;
    }
}
