package in.YashPratapStrikes.serivice;

import in.YashPratapStrikes.entity.Student;
import in.YashPratapStrikes.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void createStudent(Student student){
        studentRepository.createStudent(student);
    }

    public List<Student> getAllStudents(){
        return studentRepository.getAllStudent();
    }

    public Student getStudentById(Long id){
        return studentRepository.getStudentById(id);
    }

    public void updateStudent(Student student){
        studentRepository.updateStudent(student, student.getId());
    }

    public void deleteStudent(Long id){
        studentRepository.deleteStudent(id);
    }
}
