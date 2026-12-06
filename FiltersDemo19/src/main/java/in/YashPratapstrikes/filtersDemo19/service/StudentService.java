package in.YashPratapstrikes.filtersDemo19.service;

import in.YashPratapstrikes.filtersDemo19.dto.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public void createStudent(Student student){
        System.out.println("Student Created");
        System.out.println("Name: " + student.getName());
        System.out.println("Email: " + student.getEmail());

//        try{
//            Thread.sleep(1000);
//        }
//        catch(Exception e){
//
//        }
    }
}
