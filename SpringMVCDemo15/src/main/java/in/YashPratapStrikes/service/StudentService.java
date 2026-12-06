package in.YashPratapStrikes.service;


import in.YashPratapStrikes.entity.Student;
import in.YashPratapStrikes.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentReq){
        studentRepository.save(studentReq);

        return studentReq;
    }

    public Student getStudent(Long id){
        return studentRepository.findById(id);
    }

    public List<Student> getAllStudent(){
        return studentRepository.findAll();
    }

    public Student updateStudent(Long id, Student studentReq){
        return studentRepository.update(id, studentReq);
    }

    public Student deleteStudent(Long id) {
        return studentRepository.delete(id);
    }

}
