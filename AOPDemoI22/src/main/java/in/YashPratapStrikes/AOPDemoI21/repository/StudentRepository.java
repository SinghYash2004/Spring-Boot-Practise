package in.YashPratapStrikes.AOPDemoI21.repository;

import in.YashPratapStrikes.AOPDemoI21.dto.Student;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {

    public void save(Student student){
        System.out.println("Student Saved in  DataBase Successfully!");
    }
}
