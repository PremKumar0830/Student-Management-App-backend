package org.example.studentmanagementandacademicrecordsystemapi.controller;

import org.example.studentmanagementandacademicrecordsystemapi.service.AcademicRecordService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/grades")
public class AcademicRecord {

    private final AcademicRecordService academicRecordService;

    public AcademicRecord(AcademicRecordService academicRecordService) {
        this.academicRecordService = academicRecordService;
    }

    @PostMapping("/student/{studentId}/course/{courseId}/semester/{semester}")
    public ResponseEntity<org.example.studentmanagementandacademicrecordsystemapi.entity.AcademicRecord> submitGrade(
            @PathVariable Long studentId,
            @PathVariable Long courseId,
            @PathVariable Integer semester,
            @RequestParam String grade,
            @RequestParam Double gradePoints) throws Throwable {

        return ResponseEntity.ok(academicRecordService.submitGrade(studentId, courseId, semester, grade, gradePoints));
    }

    @PostMapping("/lock/semester/{semester}")
    public ResponseEntity<String> lockSemesterGrades(@PathVariable Integer semester) {
        academicRecordService.lockSemesterGrades(semester);
        return ResponseEntity.ok("Grades for semester " + semester + " have been locked.");
    }

    @GetMapping("/student/{studentId}/transcripts")
    public ResponseEntity<?> getTranscripts(@PathVariable Long studentId) {
        return ResponseEntity.ok(academicRecordService.getStudentTranscript(studentId));
    }
}