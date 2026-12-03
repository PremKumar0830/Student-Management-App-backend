package org.example.studentmanagementandacademicrecordsystemapi.service;

import org.example.studentmanagementandacademicrecordsystemapi.dto.StudentLoginDto;
import org.example.studentmanagementandacademicrecordsystemapi.dto.StudentLoginResponseDto;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class StudentLoginService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public StudentLoginService(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public StudentLoginResponseDto login(StudentLoginDto dto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getEmailOrPhoneNo(), dto.getPassWord())
        );

        String token = jwtService.generateToken(authentication);
        return new StudentLoginResponseDto(authentication.getName(), token);
    }
}