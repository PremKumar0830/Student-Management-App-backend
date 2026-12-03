package org.example.studentmanagementandacademicrecordsystemapi.exception;

import ch.qos.logback.core.encoder.EchoEncoder;

public class DuplicateResource extends Exception {
    public DuplicateResource(String message) {
        super(message);
    }
}
