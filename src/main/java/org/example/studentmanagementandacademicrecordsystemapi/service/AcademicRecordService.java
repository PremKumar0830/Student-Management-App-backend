package org.example.studentmanagementandacademicrecordsystemapi.service;

import org.example.studentmanagementandacademicrecordsystemapi.dto.TranscriptProjection;
import org.example.studentmanagementandacademicrecordsystemapi.entity.AcademicRecord;
import org.example.studentmanagementandacademicrecordsystemapi.entity.Course;
import org.example.studentmanagementandacademicrecordsystemapi.entity.Student;
import org.example.studentmanagementandacademicrecordsystemapi.exception.AcademicRecordLockedException;
import org.example.studentmanagementandacademicrecordsystemapi.pointcuts.Auditable;
import org.example.studentmanagementandacademicrecordsystemapi.repository.AcademicRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AcademicRecordService {

    private final AcademicRecordRepository academicRecordRepository;
    private final StudentService studentService;
    private final CourseService courseService;

    public AcademicRecordService(AcademicRecordRepository academicRecordRepository, StudentService studentService, CourseService courseService) {
        this.academicRecordRepository = academicRecordRepository;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @Transactional
    @Auditable(action = "SUBMIT_GRADE", entity = "AcademicRecord")
    public AcademicRecord submitGrade(Long studentId, Long courseId, Integer semester, String grade, Double gradePoints) throws Throwable {
        AcademicRecord record = academicRecordRepository
                .findByStudentIdAndCourseIdAndSemester(studentId, courseId, semester)
                .orElse(new AcademicRecord());

        if (Boolean.TRUE.equals(record.getIsLocked())) {
            throw new Throwable("Cannot update grades. The academic record for this semester is locked.");
        }

        Student student = studentService.getStudentById(studentId);
        Course course = courseService.getCourseById(courseId);

        record.setStudent(student);
        record.setCourse(course);
        record.setSemester(semester);
        record.setGrade(grade);
        record.setGradePoints(gradePoints);

        return academicRecordRepository.save(record);
    }

    @Transactional(readOnly = true)
    public List<TranscriptProjection> getStudentTranscript(Long studentId) {
        return academicRecordRepository.findTranscriptByStudentId(studentId);
    }

    @Transactional
    @Auditable(action = "LOCK_GRADES", entity = "AcademicRecord")
    public void lockSemesterGrades(Integer semester) {
        academicRecordRepository.lockRecordsBySemester(semester);
    }
}