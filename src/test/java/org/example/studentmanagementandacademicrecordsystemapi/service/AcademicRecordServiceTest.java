package org.example.studentmanagementandacademicrecordsystemapi.service;

import org.example.studentmanagementandacademicrecordsystemapi.entity.AcademicRecord;
import org.example.studentmanagementandacademicrecordsystemapi.exception.AcademicRecordLockedException;
import org.example.studentmanagementandacademicrecordsystemapi.repository.AcademicRecordRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AcademicRecordServiceTest {

    @Mock
    private AcademicRecordRepository academicRecordRepository;

    @Mock
    private StudentService studentService;

    @Mock
    private CourseService courseService;

    @InjectMocks
    private AcademicRecordService academicRecordService;

    @Test
    void submitGrade_WhenRecordIsLocked_ThrowsAcademicRecordLockedException() {
        AcademicRecord lockedRecord = new AcademicRecord();
        lockedRecord.setIsLocked(true);

        when(academicRecordRepository.findByStudentIdAndCourseIdAndSemester(anyLong(), anyLong(), anyInt()))
                .thenReturn(Optional.of(lockedRecord));

        assertThrows(AcademicRecordLockedException.class, () ->
                academicRecordService.submitGrade(1L, 101L, 3, "O", 10.0)
        );

        verify(academicRecordRepository, never()).save(any());
    }
}
