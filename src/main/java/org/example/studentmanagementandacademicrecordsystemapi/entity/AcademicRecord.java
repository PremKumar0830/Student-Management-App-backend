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
@Table(name = "academic_records", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"student_id", "course_id", "semester"})
})
public class AcademicRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id")
    private Course course;

    @Column(nullable = false)
    private Integer semester;

    @Column(nullable = false, length = 2)
    private String grade; // O, E, A, B, C, D, F

    @Column(nullable = false)
    private Double gradePoints; // 10.0, 9.0, 8.0, etc.

    @Column(nullable = false)
    private Boolean isLocked = false;

    private Boolean reEvaluationRequested = false;

    private LocalDateTime recordedAt = LocalDateTime.now();
}