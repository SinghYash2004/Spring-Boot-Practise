package in.YashPratapStrikes.JpaRelationshipDemo30.repository;

import in.YashPratapStrikes.JpaRelationshipDemo30.model.Department;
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
}
