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
@Table(name = "audit_logs")
public class Audit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String action;
    private String performedBy;
    private String targetEntity;
    private String details;
    private LocalDateTime timestamp = LocalDateTime.now();

    public Audit(String action, String performedBy, String targetEntity, String details) {
        this.action = action;
        this.performedBy = performedBy;
        this.targetEntity = targetEntity;
        this.details = details;
    }
}