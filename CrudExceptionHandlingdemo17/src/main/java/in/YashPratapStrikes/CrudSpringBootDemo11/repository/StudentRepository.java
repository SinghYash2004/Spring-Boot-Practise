package in.YashPratapStrikes.CrudSpringBootDemo11.repository;

import in.YashPratapStrikes.CrudSpringBootDemo11.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByIdAndIsDeletedIsFalse(Long id);
    List<Student> findByIsDeletedIsFalse();
    Boolean existsByEmail(String emailId);
}



//    public Student saveStudent(Student studentReq) {
//        //save to DB
//        return null;
//    }