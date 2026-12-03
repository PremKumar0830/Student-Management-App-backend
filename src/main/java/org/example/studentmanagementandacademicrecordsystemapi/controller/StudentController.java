package org.example.studentmanagementandacademicrecordsystemapi.controller;

import org.example.studentmanagementandacademicrecordsystemapi.dto.*;
import org.example.studentmanagementandacademicrecordsystemapi.entity.StudentSignUp;
import org.example.studentmanagementandacademicrecordsystemapi.exception.DuplicateResource;
import org.example.studentmanagementandacademicrecordsystemapi.service.StudentLoginService;
import org.example.studentmanagementandacademicrecordsystemapi.service.StudentService;
import org.example.studentmanagementandacademicrecordsystemapi.service.StudentSignUpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentSignUpService studentSignUpService;
    @Autowired
    private StudentService studentService;
    @Autowired
    private StudentLoginService studentLoginService;


    @GetMapping("{regNo}")
    public ResponseEntity<String> getMe(@PathVariable Long regNo) {


        return ResponseEntity.ok("You");
    }

    @PutMapping("/{regId}")
    public ResponseEntity<String> updateMe(@PathVariable Long regId) {

        return ResponseEntity.ok("Updated");
    }

    @GetMapping("/{regId}")
    public ResponseEntity<String> get(@PathVariable Long regId) {


        return ResponseEntity.ok("You");
    }


    @GetMapping("/{regId}/transcripts")
    public ResponseEntity<String> getTranscripts(@PathVariable Long regId) {


        return ResponseEntity.ok("Results");
    }



    @GetMapping("/att/{regId}")
    public ResponseEntity<String> getAttendance(@PathVariable Long regId){

        return ResponseEntity.ok("Attendance");
    }

    @PostMapping("/signup")
    public ResponseEntity<StudentSignUpResponseDto> signUp(@Valid @RequestBody StudentSignUp studentSignUp) throws DuplicateResource {
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(studentSignUpService.studentSignUp(studentSignUp));

    }

    @PostMapping("/login")
    public ResponseEntity<StudentLoginResponseDto> login(@RequestBody StudentLoginDto studentLogin) {
        StudentLoginResponseDto studentLoginResponseDto =  studentLoginService.login(studentLogin);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(studentLoginResponseDto);
    }

    @PostMapping("/create")
    public ResponseEntity<CreatedStudentResponseDto> create(@RequestBody StudentRequestDto studentRequestDto) throws DuplicateResource {

        CreatedStudentResponseDto createdStudentResponseDto
                = studentService.createStudent(studentRequestDto);


        return ResponseEntity.status(201).body(createdStudentResponseDto);
    }


}
