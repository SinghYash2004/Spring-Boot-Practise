package in.YashPratapStrikes.CrudSpringBootDemo11.repository;

import in.YashPratapStrikes.CrudSpringBootDemo11.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}



//    public Student saveStudent(Student studentReq) {
//        //save to DB
//        return null;
//    }