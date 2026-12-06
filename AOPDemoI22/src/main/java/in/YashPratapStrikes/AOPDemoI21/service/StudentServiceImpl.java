package in.YashPratapStrikes.AOPDemoI21.service;

import in.YashPratapStrikes.AOPDemoI21.dto.Student;
import in.YashPratapStrikes.AOPDemoI21.repository.StudentRepository;
import org.springframework.stereotype.Service;


@Service
public class StudentServiceImpl implements StudentService{

    StudentRepository studentRepository = new StudentRepository();

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public void createStudent(Student student){
        studentRepository.save(student);
    }
}
