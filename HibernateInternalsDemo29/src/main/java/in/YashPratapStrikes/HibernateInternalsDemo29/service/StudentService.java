package in.YashPratapStrikes.HibernateInternalsDemo29.service;

import in.YashPratapStrikes.HibernateInternalsDemo29.model.Student;
import in.YashPratapStrikes.HibernateInternalsDemo29.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Transactional
    public void createStudent(Student student){
        studentRepository.save(student);
    }

    @Transactional
    public Student getStudentById(Long id){
        return studentRepository.findById(id);
    }

    @Transactional
    public void updateStudent(Student studentReq, Long id){
        Student student1 = studentRepository.findById(id);

        if(student1 == null){
            throw new RuntimeException("Student Not Found");
        }

        studentRepository.detach(student1);

        student1 = studentRepository.attachStudent(student1);
        student1.setName(studentReq.getName());
        student1.setEmail(studentReq.getEmail());
        student1.setAge(studentReq.getAge());
    }

    @Transactional
    public void deleteStudent(Long id){
        Student student = studentRepository.findById(id);

        if(student == null){
            throw new RuntimeException("Student Not Found");
        }

        studentRepository.delete(student);
    }
}

