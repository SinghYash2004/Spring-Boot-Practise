package in.YashPratapStrikes.AOPDemoII23.controller;
import in.YashPratapStrikes.AOPDemoII23.dto.Student;
import in.YashPratapStrikes.AOPDemoII23.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/students")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        return ResponseEntity.ok(studentService.createStudent(student));
    }

    @PostMapping("/studentsAround")
    public ResponseEntity<Student> createStudentForAround(@RequestBody Student student){
        return ResponseEntity.ok(studentService.createStudentForAround(student));
    }

}
