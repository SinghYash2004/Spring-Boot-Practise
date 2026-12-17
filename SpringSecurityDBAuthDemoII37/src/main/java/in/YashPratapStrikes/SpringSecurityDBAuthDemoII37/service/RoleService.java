package in.YashPratapStrikes.SpringSecurityDBAuthDemoII37.service;

import in.YashPratapStrikes.SpringSecurityDBAuthDemoII37.model.Role;
import in.YashPratapStrikes.SpringSecurityDBAuthDemoII37.repository.RoleRepository;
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
