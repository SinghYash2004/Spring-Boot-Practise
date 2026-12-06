package in.YashPratapStrikes.CrudSpringBootDemo11.controller;

import ch.qos.logback.classic.spi.STEUtil;
import in.YashPratapStrikes.CrudSpringBootDemo11.entity.Student;
import in.YashPratapStrikes.CrudSpringBootDemo11.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // 1. Create Student
    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){

        Student createdStudent = studentService.createStudent(student);

        //aab yaha pe database mein store karne ke baad StudentService wapas se Student ke object ko return karke de dega
        //matlab hum bol rhe hai ki jo bhi Student tune create kiya hoga, database mein store kiya hoga usse wapas se mujhe return krde

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdStudent);
    }

    //2. Read one Student
    @GetMapping("/get/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id){
        Student studentResponse  = studentService.getStudent(id);

        /*
        See sometimes there might be a case where the value might not be present in the database and hence for that we need to
        return 404_NOTFOUND error and for that we will follow below code.
         */
        if(studentResponse == null){
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(null);
        }

        //return data and OK when value is found
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentResponse);
    }

    //3.Read All Students
    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudent(){
        List<Student> studentList  = studentService.getAllSudent();

        if(studentList.isEmpty()){
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(null);
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentList);
    }

    //4. Update Student
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Long id,
                                                 @RequestBody Student studentRequest){
        Student studentUpdated = studentService.updateStudent(id, studentRequest);

        if (studentUpdated == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Student with id " + id + " not found.");
        }

        return ResponseEntity.ok(studentUpdated);
    }

    //5. Delete Student
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        Boolean isDeleted = studentService.deleteStudent(id);

        if (!isDeleted) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Student not found");
        }

        return ResponseEntity.ok("Record deleted!");
    }

    @PatchMapping("/soft-delete/{id}")
    public ResponseEntity<String> softDeleteStudent(@PathVariable Long id){
        Boolean isDeleted = studentService.softDeleteStudent(id);

        if(!isDeleted){
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Student Not Found!");
        }

        return ResponseEntity.ok("Record Deleted Softly");
    }
}
