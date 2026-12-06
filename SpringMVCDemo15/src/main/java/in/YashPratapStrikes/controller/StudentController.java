package in.YashPratapStrikes.controller;

import in.YashPratapStrikes.entity.Student;
import in.YashPratapStrikes.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student studentReq){
        Student savedStudent = studentService.createStudent(studentReq);
        return ResponseEntity.ok(savedStudent);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getStudent(@PathVariable("id") Long id){
        Student studentResponse = studentService.getStudent(id);

        if(studentResponse == null){
            return ResponseEntity
                    .status(404)
                    .body("Student not Found");
        }

        return ResponseEntity.ok(studentResponse);
    }

    @GetMapping
    public ResponseEntity<?> getALlStudent(){
        List<Student> allStudentList = studentService.getAllStudent();

        if(allStudentList.isEmpty()){
            return ResponseEntity.
                    status(404)
                    .body("No Students Found");
        }

        return ResponseEntity.ok(allStudentList);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable("id") Long id,
                                           @RequestBody Student studentReq){
        Student updatedStudent = studentService.updateStudent(id, studentReq);

        if(updatedStudent == null){
            return ResponseEntity.
                    status(404)
                    .body("Student Not Found");
        }

        return ResponseEntity.ok(updatedStudent);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable("id") Long id){
        Student deletedStudent = studentService.deleteStudent(id);

        if(deletedStudent == null){
            return ResponseEntity
                    .status(404)
                    .body("Student Not Found");
        }

        return ResponseEntity.ok(deletedStudent);
    }
}
