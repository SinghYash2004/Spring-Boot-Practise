package in.YashPratapStrikes.JpaCascadeDemo31.service;

import in.YashPratapStrikes.JpaCascadeDemo31.model.Department;
import in.YashPratapStrikes.JpaCascadeDemo31.model.Student;
import in.YashPratapStrikes.JpaCascadeDemo31.repository.DepartmentRepository;
import in.YashPratapStrikes.JpaCascadeDemo31.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Transactional
    public void createStudent(Student student, Long deptId){

    }

}
