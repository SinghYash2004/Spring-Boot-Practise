package in.YashPratapStrikes.CrudSpringBootDemo11.controller;

import in.YashPratapStrikes.CrudSpringBootDemo11.dto.CreateStudentRequestDto;
import in.YashPratapStrikes.CrudSpringBootDemo11.dto.CreateStudentResponseDto;
import in.YashPratapStrikes.CrudSpringBootDemo11.dto.UpdateStudentRequestDto;
import in.YashPratapStrikes.CrudSpringBootDemo11.dto.UpdateStudentResponseDto;
import in.YashPratapStrikes.CrudSpringBootDemo11.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // 1. Create Student
    @PostMapping("/create")
    public ResponseEntity<CreateStudentResponseDto> createStudent(
            @Valid @RequestBody CreateStudentRequestDto createStudentRequestDto){

        CreateStudentResponseDto createdStudent = studentService.createStudent(createStudentRequestDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdStudent);
    }

    //2. Read one Student
    @GetMapping("/get/{id}")
    public ResponseEntity<CreateStudentResponseDto> getStudent(@PathVariable Long id){
        CreateStudentResponseDto studentResponse  = studentService.getStudent(id);

        if(studentResponse == null){
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(null);
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentResponse);
    }

    //3.Read All Students
    @GetMapping("/getAll")
    public ResponseEntity<List<CreateStudentResponseDto>> getAllStudent(){
        List<CreateStudentResponseDto> studentList  = studentService.getAllSudent();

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
                                                 @RequestBody UpdateStudentRequestDto updateStudentRequestDto){
        UpdateStudentResponseDto studentUpdated =
                studentService.updateStudent(id, updateStudentRequestDto);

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
