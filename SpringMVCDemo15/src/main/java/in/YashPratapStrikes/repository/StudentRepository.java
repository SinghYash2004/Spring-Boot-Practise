package in.YashPratapStrikes.repository;

import in.YashPratapStrikes.entity.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Repository
public class StudentRepository {

    private Map<Long, Student> studentDB;

    public StudentRepository() {
        studentDB = new HashMap<>();
    }

    public Student save(Student studentReq){
        studentDB.put(studentReq.getId(), studentReq);
        return studentReq;
    }

    public Student findById(Long id){
        return studentDB.get(id);
    }

    public List<Student> findAll(){
        return new ArrayList<>(studentDB.values());
    }

    public Student update(Long id, Student studentReq){
        Student existingStudent = studentDB.get(id);

        if (existingStudent == null) {
            return null;
        }

        existingStudent.setName(studentReq.getName());
        existingStudent.setEmail(studentReq.getEmail());
        existingStudent.setMobile(studentReq.getMobile());

        return existingStudent;
    }

    public Student delete(Long id){
        return studentDB.remove(id);
    }
}
