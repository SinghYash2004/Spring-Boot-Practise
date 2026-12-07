package in.YashPratapStrikes.JpaCascadeDemo31.controller;

import in.YashPratapStrikes.JpaCascadeDemo31.model.Student;
import in.YashPratapStrikes.JpaCascadeDemo31.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }


    @PostMapping
    public ResponseEntity<String> createStudent(@RequestBody Student student,
                                                @RequestParam Long deptId){

        studentService.createStudent(student, deptId);
        return ResponseEntity.ok("Student Created");
    }

}

