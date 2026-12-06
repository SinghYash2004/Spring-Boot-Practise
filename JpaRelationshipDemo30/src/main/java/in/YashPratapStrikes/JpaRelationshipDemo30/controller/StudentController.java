package in.YashPratapStrikes.JpaRelationshipDemo30.controller;

import in.YashPratapStrikes.JpaRelationshipDemo30.model.Student;
import in.YashPratapStrikes.JpaRelationshipDemo30.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping()
    public ResponseEntity<String> createStudent(@RequestBody Student student,
                                                @RequestParam Long deptId){
        studentService.createStudent(student, deptId);
        return ResponseEntity.ok("Student Created.");
    }

    @PostMapping("/withNewDept")
    public ResponseEntity<String> createStudent(@RequestBody Student student,
                                                @RequestParam String deptName){
        studentService.createStudent(student, deptName);
        return ResponseEntity.ok("Student Created.");
    }
}
