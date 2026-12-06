package in.YashPratapStrikes.CrudSpringBootDemo11.service;

import in.YashPratapStrikes.CrudSpringBootDemo11.dto.CreateStudentRequestDto;
import in.YashPratapStrikes.CrudSpringBootDemo11.dto.CreateStudentResponseDto;
import in.YashPratapStrikes.CrudSpringBootDemo11.dto.UpdateStudentRequestDto;
import in.YashPratapStrikes.CrudSpringBootDemo11.dto.UpdateStudentResponseDto;
import in.YashPratapStrikes.CrudSpringBootDemo11.entity.Student;
import in.YashPratapStrikes.CrudSpringBootDemo11.exception.DuplicateResourceException;
import in.YashPratapStrikes.CrudSpringBootDemo11.exception.ResourceNotFoundException;
import in.YashPratapStrikes.CrudSpringBootDemo11.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public CreateStudentResponseDto createStudent(CreateStudentRequestDto createStudentRequestDto) {
        Student student = mapDtoToEntity(createStudentRequestDto);

        if(emailExists(student)){
            throw new DuplicateResourceException("Student with email " + student.getEmail() + " already exists.");
        }

        Student studentResponse = studentRepository.save(student);

        return mapEntityToDto(studentResponse);

    }

    public CreateStudentResponseDto getStudent(Long id){
        Student studentResponse = studentRepository
                .findById(id)
                .orElseThrow( () -> new ResourceNotFoundException(
                        "Student with id " + id + " not found."
                ));

        return mapEntityToDto(studentResponse);
    }

    public List<CreateStudentResponseDto> getAllStudent() {
        List<Student> listStudent = studentRepository.findByIsDeletedIsFalse();

        return listStudent.stream()
                .map(this::mapEntityToDto)
                .toList();
    }

    public UpdateStudentResponseDto updateStudent(Long id, UpdateStudentRequestDto studentRequest) {
        Student existingStudent = studentRepository
                .findByIdAndIsDeletedIsFalse(id)
                .orElseThrow( () -> new ResourceNotFoundException(
                        "Student with id " + id + " not found."
                ));

        existingStudent.setName(studentRequest.getName());
        existingStudent.setRollNo(studentRequest.getRollNo());
        existingStudent.setSubject(studentRequest.getSubject());
        existingStudent.setAge(studentRequest.getAge());
        existingStudent.setDeleted(false);
        existingStudent.setUpdatedAt(LocalDateTime.now());

        Student savedStudent = studentRepository.save(existingStudent);

        return mapEntityToUpdateDto(savedStudent);
    }

    public void deleteStudent(Long id) {
        Student studentToBeDeleted = studentRepository
                .findById(id)
                .orElseThrow( () -> new ResourceNotFoundException(
                        "Student with id " + id + " not found."
                ));

        studentRepository.delete(studentToBeDeleted);
    }

    public void softDeleteStudent(Long id) {

        Student studentToBeSoftDeleted = studentRepository
                .findByIdAndIsDeletedIsFalse(id)
                .orElseThrow( () -> new ResourceNotFoundException(
                        "Student with id " + id + " not found."
                ));

        studentToBeSoftDeleted.setDeleted(true);
        studentRepository.save(studentToBeSoftDeleted);
    }

    private Student mapDtoToEntity(CreateStudentRequestDto createStudentRequestDto){
        Student student = new Student();

        student.setName(createStudentRequestDto.getName());
        student.setAge(createStudentRequestDto.getAge());
        student.setEmail(createStudentRequestDto.getEmail());
        student.setRollNo(createStudentRequestDto.getRollNo());
        student.setSubject(createStudentRequestDto.getSubject());
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        student.setDeleted(false);

        return student;
    }

    private CreateStudentResponseDto mapEntityToDto(Student student){
        CreateStudentResponseDto responseDto = new CreateStudentResponseDto();

        responseDto.setId(student.getId());
        responseDto.setName(student.getName());
        responseDto.setAge(student.getAge());
        responseDto.setEmail(student.getEmail());
        responseDto.setRollNo(student.getRollNo());
        responseDto.setSubject(student.getSubject());
        responseDto.setMessage("Student Saved Successfully!");
        responseDto.setCreatedAt(student.getCreatedAt());
        responseDto.setUpdatedAt(student.getUpdatedAt());

        return responseDto;
    }

    private UpdateStudentResponseDto mapEntityToUpdateDto(Student student){
        UpdateStudentResponseDto updateResponseDto = new UpdateStudentResponseDto();

        updateResponseDto.setId(student.getId());
        updateResponseDto.setName(student.getName());
        updateResponseDto.setAge(student.getAge());
        updateResponseDto.setEmail(student.getEmail());
        updateResponseDto.setRollNo(student.getRollNo());
        updateResponseDto.setSubject(student.getSubject());
        updateResponseDto.setMessage("Student Updated Successfully!");
        updateResponseDto.setUpdatedAt(student.getUpdatedAt());

        return updateResponseDto;
    }

    private boolean emailExists(Student student){
        return studentRepository.existsByEmail(student.getEmail());
    }
}


/*
public CreateStudentResponseDto getStudent(Long id){
        Student studentResponse = studentRepository
                .findById(id)
                .orElseThrow( () -> new ResourceNotFoundException(
                        "Student with id " + id + " not found."
                ));

        return mapEntityToDto(studentResponse);
    }

Upar wale same getStudent Method ko aise bhi likh skte hair lekin humne lambd aur optional ke methods ko use karke usko short mein kuch waisa likha ha

    public CreateStudentResponseDto getStudent(Long id) {
        Optional<Student> optionalStudent = studentRepository.findById(id);

        Student studentResponse;

        if (optionalStudent.isPresent()) {
            studentResponse = optionalStudent.get();
        } else {
            throw new ResourceNotFoundException(
                    "Student with id " + id + " not found."
            );
        }

        return mapEntityToDto(studentResponse);
    }

 */