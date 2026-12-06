package in.YashPratapStrikes.CrudSpringBootDemo11.service;

import in.YashPratapStrikes.CrudSpringBootDemo11.entity.Student;
import in.YashPratapStrikes.CrudSpringBootDemo11.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    //Dependency Injection
    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /*
    Aab dekho StudentController se StudentService ne Student ke data ko le toh liya lekin Database mein store krne ke kaam
    Studentervice ka nhi hai, wo kaam Studentrepository ka hota hai, yaha par Studentservice bass ek bridge ki tarah kaam
    kar rha ha Studentcontroller aur Studentrepository ke beech mein, toh phir hum direct Studentcontroller se Studentrepository
    tak kyu nhi bhej de rhe hai Student ke object ko, kyuki humara ye project abhi bass ek basic project hai jisme basic
    CRUD operations perform horhe hai isiliye StudentService jada kuch kar nhi rha hai,
    lekin maan lo hume Student ke aaye data par koi business logic perform karna hota jaise ki "age valid hai ya nhi,
    email valid hai ya nhi, etc." toh wo sab business logic yahi perform hota StudentService ke ander, isiliye hum beech mein
    StudentService ko rakhte hai taki business logic perform kiya jaa sake.
     */

    public Student createStudent(Student studentReq) {

        //Now we will send the Student object received from StudentController to StudentRepository for storing in Database.
        studentReq.setDeleted(false);
        Student studentResponse  = studentRepository.save(studentReq);
        return studentResponse;
    }

    public Student getStudent(Long id){
        Optional<Student> studentResponse = studentRepository.findByIdAndIsDeletedIsFalse(id);

        if(studentResponse.isPresent()){
            return studentResponse.get();
        }

        return null;
    }

    public List<Student> getAllSudent() {
        //hum kabhi bhi findAll ke sath And nhi laga sakte isliye name of method will be findByAndisDeletedIsFalse,
        //instead of findAllAndisDeletedIsFalse
        List<Student> listStudent = studentRepository.findByIsDeletedIsFalse();
        return listStudent;
    }

    public Student updateStudent(Long id, Student studentRequest) {
        Optional<Student> existingStudent = studentRepository.findByIdAndIsDeletedIsFalse(id);

        if(existingStudent.isEmpty()){
            return null;
        }

        Student studentToSave = existingStudent.get();
        //get() Optional<Student> class ka method hai.

        studentToSave.setName(studentRequest.getName());
        studentToSave.setRollNo(studentRequest.getRollNo());
        studentToSave.setSubject(studentRequest.getSubject());
        studentToSave.setEmail(studentRequest.getEmail());
        studentToSave.setAge(studentRequest.getAge());
        studentToSave.setDeleted(false);

        return studentRepository.save(studentToSave);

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

        //3. agar student exist karta hai toh usko ek studentToSave naam ke Student object mein store karo
        Student studentToSave = existingStudent.get();

        //4. finally isDeleted ko update kardo aur changes ko save kardo
        studentToSave.setDeleted(true);
        studentRepository.save(studentToSave);

        return true;
    }
}
