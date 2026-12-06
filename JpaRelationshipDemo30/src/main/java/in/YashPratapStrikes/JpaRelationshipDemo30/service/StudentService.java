package in.YashPratapStrikes.JpaRelationshipDemo30.service;

import in.YashPratapStrikes.JpaRelationshipDemo30.model.Department;
import in.YashPratapStrikes.JpaRelationshipDemo30.model.Student;
import in.YashPratapStrikes.JpaRelationshipDemo30.repository.DepartmentRepository;
import in.YashPratapStrikes.JpaRelationshipDemo30.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private StudentRepository studentRepository;
    private DepartmentRepository departmentRepository;

    public StudentService(StudentRepository studentRepository,
                          DepartmentRepository departmentRepository) {
        this.studentRepository = studentRepository;
        this.departmentRepository = departmentRepository;
    }

    public void createStudent(Student student, Long deptId){
        Department department = departmentRepository.getDepartmentById(deptId);

        student.setDepartment(department);
        //jab OneToMany relation hoga Department ka student toh jab bhi koi naya student create hoga toh uss time hume
        //us department ke list ko bhi update krna padega, uss naye created student ko usme daalkar
        department.getStudentList().add(student);

        studentRepository.save(student);
    }

    public void createStudent(Student student, String deptName){
        Department department = new Department();
        department.setDepartmentName(deptName);

        student.setDepartment(department);
        department.getStudentList().add(student); //updation due to @OneToMany

        departmentRepository.save(department);

        studentRepository.save(student);
    }
}
