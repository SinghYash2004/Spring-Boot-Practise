package in.YashPratapStrikes.SpringSecurityDemo35.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @GetMapping
    public ResponseEntity<String> getStudent(){
        return ResponseEntity.ok("Students Data Retrieved Successfully.");
    }

    @PostMapping
    public ResponseEntity<String> createStudent(){
        return ResponseEntity.ok("Students Created Successfully.");
    }

    @PutMapping
    public ResponseEntity<String> updateStudent(){
        return ResponseEntity.ok("Students Updated Successfully.");
    }

    @DeleteMapping
    public ResponseEntity<String> deleteStudent(){
        return ResponseEntity.ok("Students Deleted Successfully.");
    }

    @GetMapping("/csrf")
    public CsrfToken getToken(CsrfToken csrfToken){
        return csrfToken;
    }


}
