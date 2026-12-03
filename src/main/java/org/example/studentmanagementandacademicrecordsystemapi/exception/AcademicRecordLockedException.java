package org.example.studentmanagementandacademicrecordsystemapi.exception;

public class AcademicRecordLockedException extends RuntimeException {

    public AcademicRecordLockedException(String message) {
        super(message);
    }
}