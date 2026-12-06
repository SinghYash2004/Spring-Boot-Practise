package in.YashPratapStrikes.HibernateDemo28.repository;

import in.YashPratapStrikes.HibernateDemo28.model.Student;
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
}
