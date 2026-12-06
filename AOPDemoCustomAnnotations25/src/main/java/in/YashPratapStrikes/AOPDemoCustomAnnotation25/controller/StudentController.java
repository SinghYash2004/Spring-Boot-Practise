package in.YashPratapStrikes.AOPDemoCustomAnnotation25.controller;
import in.YashPratapStrikes.AOPDemoCustomAnnotation25.dto.Student;
import in.YashPratapStrikes.AOPDemoCustomAnnotation25.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping()
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        return ResponseEntity.ok(studentService.createStudent(student));
    }


    @GetMapping()
    public ResponseEntity<String> getStudent(){
        String s = "Showing All Student Details using getStudent()";
        return ResponseEntity.ok(studentService.getStudent(s));
    }

    @PutMapping()
    public ResponseEntity<Student> updateStudent(@RequestBody Student student){
        return ResponseEntity.ok(studentService.updateStudent(student));
    }

}
