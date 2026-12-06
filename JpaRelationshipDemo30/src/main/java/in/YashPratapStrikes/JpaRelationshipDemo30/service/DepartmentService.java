package in.YashPratapStrikes.JpaRelationshipDemo30.service;

import in.YashPratapStrikes.JpaRelationshipDemo30.model.Department;
import in.YashPratapStrikes.JpaRelationshipDemo30.model.Student;
import in.YashPratapStrikes.JpaRelationshipDemo30.repository.DepartmentRepository;
import in.YashPratapStrikes.JpaRelationshipDemo30.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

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
        departmentRepository.save(department);
    }

    @Transactional
    public void createDepartment(Department department, String studentName){
        Student student = new Student();
        student.setName(studentName);
        student.setDepartment(department);

        department.getStudentList().add(student);

        studentRepository.save(student);
        departmentRepository.save(department);
    }
}
