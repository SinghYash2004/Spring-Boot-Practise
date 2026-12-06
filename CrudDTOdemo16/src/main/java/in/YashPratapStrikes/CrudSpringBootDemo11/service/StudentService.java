package in.YashPratapStrikes.CrudSpringBootDemo11.service;

import in.YashPratapStrikes.CrudSpringBootDemo11.dto.CreateStudentRequestDto;
import in.YashPratapStrikes.CrudSpringBootDemo11.dto.CreateStudentResponseDto;
import in.YashPratapStrikes.CrudSpringBootDemo11.dto.UpdateStudentRequestDto;
import in.YashPratapStrikes.CrudSpringBootDemo11.dto.UpdateStudentResponseDto;
import in.YashPratapStrikes.CrudSpringBootDemo11.entity.Student;
import in.YashPratapStrikes.CrudSpringBootDemo11.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/*
1. save(student)
   Student object ko database mein insert ya existing record ko update karta hai.

2. findByIdAndIsDeletedIsFalse(id)
   Diye gaye ID ka student find karta hai, sirf tab jab isDeleted = false ho.

3. findByIsDeletedIsFalse()
   Database se saare students fetch karta hai jinka isDeleted = false hai.

4. existsById(id)
   Check karta hai ki diye gaye ID ka record database mein exist karta hai ya nahi. Result Boolean (true/false) hota hai.

5. deleteById(id)
   Diye gaye ID ke record ko database se permanently delete karta hai.
 */

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    //Dependency Injection
    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public CreateStudentResponseDto createStudent(CreateStudentRequestDto createStudentRequestDto) {
        Student student = mapDtoToEntity(createStudentRequestDto);

        Student studentResponse = studentRepository.save(student);

        return mapEntityToDto(studentResponse);

    }

    public CreateStudentResponseDto getStudent(Long id){
        Optional<Student> studentResponse = studentRepository.findByIdAndIsDeletedIsFalse(id);

        if(studentResponse.isPresent()){
            return mapEntityToDto(studentResponse.get());
        }

        return null;
    }

    public List<CreateStudentResponseDto> getAllSudent() {
        List<Student> listStudent = studentRepository.findByIsDeletedIsFalse();

        return listStudent.stream()
                .map(this::mapEntityToDto)
                .toList();
    }

    public UpdateStudentResponseDto updateStudent(Long id, UpdateStudentRequestDto studentRequest) {
        Optional<Student> existingStudent = studentRepository.findByIdAndIsDeletedIsFalse(id);

        if(existingStudent.isEmpty()){
            return null;
        }

        Student studentToSave = existingStudent.get();
        //get(), Optional<Student> class ka method hai.

        studentToSave.setName(studentRequest.getName());
        studentToSave.setRollNo(studentRequest.getRollNo());
        studentToSave.setSubject(studentRequest.getSubject());
        studentToSave.setAge(studentRequest.getAge());
        studentToSave.setDeleted(false);
        studentToSave.setUpdatedAt(LocalDateTime.now());

        Student savedStudent = studentRepository.save(studentToSave);

        return mapEntityToUpdateDto(savedStudent);
    }

    public Boolean deleteStudent(Long id) {
        Boolean isStudent = studentRepository.existsById(id);

        if(!isStudent) return false;

        studentRepository.deleteById(id);

        return true;
    }

    public Boolean softDeleteStudent(Long id) {

        //1. pehle ye pata karna hai ki student exist karta hai ya nhi aur uske basic pe obtained result ko existingStudent mein daal dena ha
        Optional<Student> existingStudent =
                studentRepository.findByIdAndIsDeletedIsFalse(id);

        //2. Agar existingStudent null hai matlab exist nhi karta hai toh seedha false return kardo
        if(existingStudent.isEmpty()){
            return false;
        }

        //3. agar student exist karta hai toh usko ek studentToSave naam ke Student object mein store karo kyuki existingStudent jo hai wo ek Optional class ka object hai
        Student studentToSave = existingStudent.get();

        //4. finally isDeleted ko update kardo aur changes ko save kardo
        studentToSave.setDeleted(true);
        studentRepository.save(studentToSave);

        return true;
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
}
