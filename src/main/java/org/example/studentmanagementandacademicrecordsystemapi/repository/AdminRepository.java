package org.example.studentmanagementandacademicrecordsystemapi.repository;

import org.example.studentmanagementandacademicrecordsystemapi.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin, Long> {

    Optional<Admin> findByEmail(String email);
    Optional<Admin> findByPhoneNo(String phoneNo); // Add this line
    boolean existsByEmail(String email);
}