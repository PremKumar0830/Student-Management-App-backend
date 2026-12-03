package org.example.studentmanagementandacademicrecordsystemapi.dto;

public interface TranscriptProjection {
    Integer getSemester();
    String getGrade();
    Double getGradePoints();
    String getCourseCode();
    String getCourseTitle();
    Integer getCourseCredits();
}