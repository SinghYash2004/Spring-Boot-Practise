package in.YashPratapstrikes.filtersDemo20.service;

import in.YashPratapstrikes.filtersDemo20.dto.Student;
import in.YashPratapstrikes.filtersDemo20.dto.StudentResponseDto;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public StudentResponseDto createStudent(Student student){
        StudentResponseDto studentResponseDto = new StudentResponseDto();

        studentResponseDto.setName(student.getName());
        studentResponseDto.setMessage("Student is Saved Successfully");

        return studentResponseDto;
    }
}
