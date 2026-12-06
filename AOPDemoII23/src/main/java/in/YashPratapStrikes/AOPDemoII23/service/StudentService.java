package in.YashPratapStrikes.AOPDemoII23.service;

import in.YashPratapStrikes.AOPDemoII23.dto.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

//    does not throw any exception (for @AfterReturning Advice)
//    public Student createStudent(Student student){
//        System.out.println("Student Saved(CONSOLE)");
//        return student;
//    }

    public Student createStudent(Student student){
        System.out.println("Student Saved(Console)");
        //throw new RuntimeException("Error Occurred for @AfterThrowing Advice");
        return student;
    }

    public Student createStudentForAround(Student student){
        System.out.println("Student Created(Console)");
        //throw new RuntimeException("An Error Occured in createStudentForAround.");
        return student;
    }
}
