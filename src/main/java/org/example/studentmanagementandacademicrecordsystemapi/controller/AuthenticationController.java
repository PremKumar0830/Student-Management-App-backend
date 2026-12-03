package org.example.studentmanagementandacademicrecordsystemapi.controller;

import org.example.studentmanagementandacademicrecordsystemapi.dto.StudentLoginDto;
import org.example.studentmanagementandacademicrecordsystemapi.dto.StudentLoginResponseDto;
import org.example.studentmanagementandacademicrecordsystemapi.service.StudentLoginService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AuthenticationController {

    private final StudentLoginService studentLoginService;

    public AuthenticationController(StudentLoginService studentLoginService) {
        this.studentLoginService = studentLoginService;
    }

    @PostMapping("/login")
    public ResponseEntity<StudentLoginResponseDto> login(@RequestBody StudentLoginDto loginDto) {
        StudentLoginResponseDto response = studentLoginService.login(loginDto);
        return ResponseEntity.ok(response);
    }
}