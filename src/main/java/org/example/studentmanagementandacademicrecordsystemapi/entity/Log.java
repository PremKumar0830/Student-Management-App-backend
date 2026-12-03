package org.example.studentmanagementandacademicrecordsystemapi.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "execution_logs")
public class Log {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String methodName;
    private Long executionTimeMs;
    private String status;
    private LocalDateTime timestamp = LocalDateTime.now();

    public Log(String methodName, Long executionTimeMs, String status) {
        this.methodName = methodName;
        this.executionTimeMs = executionTimeMs;
        this.status = status;
    }
}