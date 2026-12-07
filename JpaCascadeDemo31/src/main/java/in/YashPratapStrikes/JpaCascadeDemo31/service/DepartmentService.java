package in.YashPratapStrikes.JpaCascadeDemo31.service;

import in.YashPratapStrikes.JpaCascadeDemo31.model.Department;
import in.YashPratapStrikes.JpaCascadeDemo31.model.Student;
import in.YashPratapStrikes.JpaCascadeDemo31.repository.DepartmentRepository;
import in.YashPratapStrikes.JpaCascadeDemo31.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private DepartmentRepository departmentRepository;
    private StudentRepository studentRepository;

    public DepartmentService(DepartmentRepository departmentRepository, StudentRepository studentRepository) {
        this.departmentRepository = departmentRepository;
        this.studentRepository = studentRepository;
    }

    @Transactional
    public void createDepartment(Department department){
        Student s1 = new Student();
        s1.setName("Yash");
        s1.setDepartment(department);

        Student s2 = new Student();
        s2.setName("Pratap");
        s2.setDepartment(department);

        Student s3 = new Student();
        s3.setName("Singh");
        s3.setDepartment(department);

        Student s4 = new Student();
        s4.setName("Rathore");
        s4.setDepartment(department);

        department.getStudents().addAll(List.of(s1, s2, s3, s4));
        //this whatever saving we are doing manually could be done using one single cascade method
//        studentRepository.save(s1);
//        studentRepository.save(s2);
//        studentRepository.save(s3);
//        studentRepository.save(s4);

        departmentRepository.save(department);
    }

    @Transactional
    public void deleteDepartment(Long id){
        Department department = departmentRepository.getDepartmentById(id);
        departmentRepository.deleteDepartment(department);
    }



}
