package in.YashPratapStrikes.AOPDemoII23.controller;
import in.YashPratapStrikes.AOPDemoII23.dto.Student;
import in.YashPratapStrikes.AOPDemoII23.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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


    @GetMapping("/students")
    public ResponseEntity<String> getStudent(){
        String s = "Showing All Student Details using getStudent()";
        return ResponseEntity.ok(studentService.getStudent(s));
    }

    @PutMapping("/students")
    public ResponseEntity<Student> updateStudent(@RequestBody Student student){
        return ResponseEntity.ok(studentService.updateStudent(student));
    }

}
