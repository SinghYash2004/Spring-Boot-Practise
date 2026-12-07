package in.YashPratapStrikes.JpaCascadeDemo31.repository;

import in.YashPratapStrikes.JpaCascadeDemo31.model.Department;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

@Repository
public class DepartmentRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void save(Department department){
        entityManager.persist(department);
    }

    @Transactional
    public Department getDepartmentById(Long id){
        return entityManager.find(Department.class, id);
    }

    @Transactional
    public void deleteDepartment(Department department){
        entityManager.remove(department);
    }


}
