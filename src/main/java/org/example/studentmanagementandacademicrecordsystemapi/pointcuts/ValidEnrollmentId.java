package org.example.studentmanagementandacademicrecordsystemapi.pointcuts;

import jakarta.validation.Constraint;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = ValidEnrollmentId.EnrollmentIdValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidEnrollmentId {

    String message() default "Invalid Enrollment ID format (Expected e.g., 2026CSE001)";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

    class EnrollmentIdValidator implements ConstraintValidator<ValidEnrollmentId, String> {
        @Override
        public boolean isValid(String value, ConstraintValidatorContext context) {
            return value != null && value.matches("^20\\d{2}[A-Z]{2,4}\\d{3,4}$");
        }
    }
}