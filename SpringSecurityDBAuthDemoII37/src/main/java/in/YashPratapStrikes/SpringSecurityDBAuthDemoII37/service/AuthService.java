package in.YashPratapStrikes.SpringSecurityDBAuthDemoII37.service;

import in.YashPratapStrikes.SpringSecurityDBAuthDemoII37.dto.UserRegisterRequestDto;
import in.YashPratapStrikes.SpringSecurityDBAuthDemoII37.dto.UserRegisterResponseDto;
import in.YashPratapStrikes.SpringSecurityDBAuthDemoII37.model.Role;
import in.YashPratapStrikes.SpringSecurityDBAuthDemoII37.model.User;
import in.YashPratapStrikes.SpringSecurityDBAuthDemoII37.repository.RoleRepository;
import in.YashPratapStrikes.SpringSecurityDBAuthDemoII37.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    private UserRepository userRepository;
    private RoleRepository roleRepository;
    private PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserRegisterResponseDto register(
            UserRegisterRequestDto userRegisterRequestDto){
        User user = new User();
        user.setUsername(userRegisterRequestDto.getUsername());

        String encodedPassword = passwordEncoder.encode(userRegisterRequestDto.getPassword());

        user.setPassword(encodedPassword);
        user.setEnabled(true);

        Role role  = roleRepository.findByName("ROLE_USER").get();
        user.getRoles().add(role);

        userRepository.save(user);

        UserRegisterResponseDto userRegisterResponseDto = new UserRegisterResponseDto();

        userRegisterResponseDto.setUsername(user.getUsername());
        userRegisterResponseDto.setMessage("Welcome " + user.getUsername() + " .");

        return userRegisterResponseDto;
    }


}