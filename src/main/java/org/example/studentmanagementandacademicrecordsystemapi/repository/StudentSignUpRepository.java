package org.example.studentmanagementandacademicrecordsystemapi.repository;

import org.example.studentmanagementandacademicrecordsystemapi.entity.StudentSignUp;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface StudentSignUpRepository extends JpaRepository<StudentSignUp, Long> {

    Boolean existsByEmail(String email);

    Optional<StudentSignUp> findByEmail(String email);
}