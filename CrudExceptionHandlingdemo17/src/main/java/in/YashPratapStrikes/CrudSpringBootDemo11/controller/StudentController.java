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

    @PostMapping
    public ResponseEntity<CreateStudentResponseDto> createStudent(
            @Valid @RequestBody CreateStudentRequestDto createStudentRequestDto){

        CreateStudentResponseDto createdStudent = studentService.createStudent(createStudentRequestDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdStudent);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreateStudentResponseDto> getStudent(@PathVariable Long id){
        CreateStudentResponseDto studentResponse  = studentService.getStudent(id);

        return ResponseEntity.ok(studentResponse);
    }

    @GetMapping
    public ResponseEntity<List<CreateStudentResponseDto>> getAllStudent(){
        List<CreateStudentResponseDto> studentList  = studentService.getAllStudent();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentList);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Long id,
                                                 @RequestBody UpdateStudentRequestDto updateStudentRequestDto){
        UpdateStudentResponseDto studentUpdated =
                studentService.updateStudent(id, updateStudentRequestDto);

        return ResponseEntity.ok(studentUpdated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);

        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }

    @PatchMapping("/soft-delete/{id}")
    public ResponseEntity<String> softDeleteStudent(@PathVariable Long id){
        studentService.softDeleteStudent(id);

        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }
}
