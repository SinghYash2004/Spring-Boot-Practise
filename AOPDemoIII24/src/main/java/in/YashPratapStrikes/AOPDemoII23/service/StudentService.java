package in.YashPratapStrikes.AOPDemoII23.service;

import in.YashPratapStrikes.AOPDemoII23.dto.Student;
import jdk.jfr.Timestamp;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Timestamp
    public Student createStudent(Student student){
        System.out.println("Student Saved(Console)");
        return student;
    }

    public String getStudent(String s){
        System.out.println(s);
        return s;
    }

    public Student updateStudent(Student student){
        System.out.println("Student Data Updated.");
        return student;
    }

}
