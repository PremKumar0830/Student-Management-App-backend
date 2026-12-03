package org.example.studentmanagementandacademicrecordsystemapi.service;

import org.example.studentmanagementandacademicrecordsystemapi.dto.AdminUpdateDto;
import org.example.studentmanagementandacademicrecordsystemapi.dto.NewAdminDto;
import org.example.studentmanagementandacademicrecordsystemapi.entity.Admin;
import org.example.studentmanagementandacademicrecordsystemapi.exception.AdminNotFoundException;
import org.example.studentmanagementandacademicrecordsystemapi.exception.DuplicateResource;
import org.example.studentmanagementandacademicrecordsystemapi.mapper.MapToAdmin;
import org.example.studentmanagementandacademicrecordsystemapi.pointcuts.Auditable;
import org.example.studentmanagementandacademicrecordsystemapi.repository.AdminRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class AdminService {

    private final AdminRepository adminRepository;
    private final MapToAdmin mapToAdmin;
    private final PasswordEncoder passwordEncoder;

    public AdminService(AdminRepository adminRepository, MapToAdmin mapToAdmin, PasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.mapToAdmin = mapToAdmin;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    @Auditable(action = "CREATE_ADMIN", entity = "Admin")
    public void createAdmin(NewAdminDto newAdminDto) throws DuplicateResource {
        if (adminRepository.existsByEmail(newAdminDto.getEmail())) {
            throw new DuplicateResource("Admin already registered with email: " + newAdminDto.getEmail());
        }
        Admin admin = mapToAdmin.mapToAdmin(newAdminDto);
        admin.setPassword(passwordEncoder.encode(newAdminDto.getPassword()));
        adminRepository.save(admin);
    }

    @Transactional
    @Auditable(action = "UPDATE_ADMIN", entity = "Admin")
    public void updateAdmin(AdminUpdateDto dto, Long id) throws AdminNotFoundException {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new AdminNotFoundException("Admin not found with id: " + id));

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            admin.setPassword(passwordEncoder.encode(dto.getPassword()));
        }
        if (dto.getPhoneNo() != null && !dto.getPhoneNo().isBlank()) {
            admin.setPhoneNo(dto.getPhoneNo());
        }
        admin.setUpdatedAt(LocalDateTime.now());
        adminRepository.save(admin);
    }
}