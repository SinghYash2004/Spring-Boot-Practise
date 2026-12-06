package in.YashPratapStrikes.AOPDemoCustomAnnotation25.service;

import in.YashPratapStrikes.AOPDemoCustomAnnotation25.annotation.TrackExecutionTime;
import in.YashPratapStrikes.AOPDemoCustomAnnotation25.dto.Student;
import jdk.jfr.Timestamp;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @TrackExecutionTime
    public Student createStudent(Student student){
        System.out.println("Student Saved(Console)");
        return student;
    }

    @TrackExecutionTime(
            operation = "Getting All Student Info",
            warnAfterMillis = 1000
    )
    public String getStudent(String s){
        try {
            Thread.sleep(2000);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        System.out.println(s);
        return s;
    }

    public Student updateStudent(Student student){
        System.out.println("Student Data Updated.");
        return student;
    }

}
