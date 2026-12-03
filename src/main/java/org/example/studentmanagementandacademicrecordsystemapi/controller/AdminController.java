package org.example.studentmanagementandacademicrecordsystemapi.controller;

import org.example.studentmanagementandacademicrecordsystemapi.dto.NewAdminDto;
import org.example.studentmanagementandacademicrecordsystemapi.exception.DuplicateResource;
import org.example.studentmanagementandacademicrecordsystemapi.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminController {

    private AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/create")
    public ResponseEntity<String> createNewAdmin(@RequestBody NewAdminDto newAdminDto) throws DuplicateResource {

            adminService.createAdmin(newAdminDto);

        return ResponseEntity.status(201).body("Created");
    }

    @PostMapping("/students")
    public ResponseEntity<String> createStudent(){

        return ResponseEntity.ok("Created student");
    }

    @PostMapping("/students/bulk-import")
    public ResponseEntity<String> bulkImport(){

        return ResponseEntity.ok("All students");
    }

    @PostMapping("/students/{studentId}/status")
    public ResponseEntity<String> bulkImport(@PathVariable Long studentId){

        return ResponseEntity.ok("All students");
    }

    @PostMapping("/instructors")
    public ResponseEntity<String> addInstructors(){

        return ResponseEntity.ok("Instructor added");
    }

    @PostMapping("/courses")
    public ResponseEntity<String> addCourses() {


        return ResponseEntity.ok("Course added");
    }

    @PutMapping("/courses/{courseId}")
    public ResponseEntity<String> updateCourseDetails(@PathVariable Long courseId){

        return ResponseEntity.ok("Updated course");
    }
    @PostMapping("/semesters")
    public ResponseEntity<String> addSemester(){

        return ResponseEntity.ok("Added semester");
    }
    @PostMapping("/terms/{termId}/lock-grades")
    public ResponseEntity<String> lockGrades(@PathVariable Long termId){

        return ResponseEntity.ok("locked grades");
    }


    @GetMapping("/audit-logs")
    public ResponseEntity<String> auditLogs(){

        return ResponseEntity.ok("Logs");
    }
    @GetMapping("/analytics/overview")
    public ResponseEntity<String> analytics(){

        return ResponseEntity.ok("Overview");
    }
}
