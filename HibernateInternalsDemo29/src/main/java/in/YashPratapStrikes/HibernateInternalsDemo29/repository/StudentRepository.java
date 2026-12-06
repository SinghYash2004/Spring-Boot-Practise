package in.YashPratapStrikes.HibernateInternalsDemo29.repository;

import in.YashPratapStrikes.HibernateInternalsDemo29.model.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {

    @PersistenceContext
    private EntityManager entityManager;

    //create
    public void save(Student student){
        entityManager.persist(student);
    }

    //read
    public Student findById(Long id){
        return entityManager.find(Student.class, id);
    }

    //delete
    public void delete(Student student){
        entityManager.remove(student);
    }

    public void detach(Student student){
        entityManager.detach(student);
    }

    public Student attachStudent(Student student){
        return entityManager.merge(student);
    }
}
