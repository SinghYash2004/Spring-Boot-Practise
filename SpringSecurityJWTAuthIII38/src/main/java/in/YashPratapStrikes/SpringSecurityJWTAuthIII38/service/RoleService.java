package in.YashPratapStrikes.SpringSecurityJWTAuthIII38.service;


import in.YashPratapStrikes.SpringSecurityJWTAuthIII38.entity.Role;
import in.YashPratapStrikes.SpringSecurityJWTAuthIII38.repository.RoleRepository;
import org.springframework.stereotype.Service;

@Service
public class RoleService {

    private RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public void addRole(Role role){
        roleRepository.save(role);
    }
}

