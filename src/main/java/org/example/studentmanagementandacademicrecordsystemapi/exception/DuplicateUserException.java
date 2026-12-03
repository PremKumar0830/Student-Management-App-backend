package org.example.studentmanagementandacademicrecordsystemapi.exception;

public class DuplicateUserException extends Exception{
    public DuplicateUserException(String message) {
        super(message);
    }
}
