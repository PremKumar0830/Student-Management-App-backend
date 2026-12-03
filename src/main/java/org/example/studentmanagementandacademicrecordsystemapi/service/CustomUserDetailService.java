package org.example.studentmanagementandacademicrecordsystemapi.service;

import org.example.studentmanagementandacademicrecordsystemapi.entity.CustomUserDetails;
import org.example.studentmanagementandacademicrecordsystemapi.repository.AdminRepository;
import org.example.studentmanagementandacademicrecordsystemapi.repository.StudentRepository;
import org.example.studentmanagementandacademicrecordsystemapi.repository.StudentSignUpRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailService implements UserDetailsService {

    private final StudentSignUpRepository studentSignUpRepository;
    private final AdminRepository adminRepository;


    public CustomUserDetailService(StudentSignUpRepository studentSignUpRepository, AdminRepository adminRepository) {
        this.studentSignUpRepository = studentSignUpRepository;
        this.adminRepository = adminRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return studentSignUpRepository.findByEmail(username)
                .map(CustomUserDetails::new)
                .or(() -> adminRepository.findByEmail(username).map(CustomUserDetails::new))
                .or(() -> adminRepository.findByPhoneNo(username).map(CustomUserDetails::new))
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
    }
}