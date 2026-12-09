package in.YashPratapStrikes.SpringDataJpa32.service;

import in.YashPratapStrikes.SpringDataJpa32.model.Student;
import in.YashPratapStrikes.SpringDataJpa32.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void createStudent(Student student){
        studentRepository.save(student);
    }

    public Student fetchStudentById(Long id){
        Optional<Student> student = studentRepository.findById(id);
        return student.get();
    }
}
