package in.YashPratapStrikes.SpringSecurityDBAuthDemo36.service;

import in.YashPratapStrikes.SpringSecurityDBAuthDemo36.dto.UserRegisterRequestDto;
import in.YashPratapStrikes.SpringSecurityDBAuthDemo36.dto.UserRegisterResponseDto;
import in.YashPratapStrikes.SpringSecurityDBAuthDemo36.model.User;
import in.YashPratapStrikes.SpringSecurityDBAuthDemo36.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    private UserRepository userRepository;

    //ye chahiye kyuki jab bhi hum user ka password db ke ander store karwayenge toh usko pehle hash karenge phir store karenge
    private PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    //abhi simply hardcode karenge kyuki humne Spring Security ka bean nhi banaya

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserRegisterResponseDto register(
            UserRegisterRequestDto userRegisterRequestDto){
        User user = new User();
        user.setUsername(userRegisterRequestDto.getUsername());

        String encodedPassword = passwordEncoder.encode(userRegisterRequestDto.getPassword());

        user.setPassword(encodedPassword);
        user.setEnabled(true);

        userRepository.save(user);

        UserRegisterResponseDto userRegisterResponseDto = new UserRegisterResponseDto();

        userRegisterResponseDto.setUsername(user.getUsername());
        userRegisterResponseDto.setMessage("Welcome " + user.getUsername() + " .");

        return userRegisterResponseDto;
    }

    public Boolean login(UserRegisterRequestDto userRegisterRequestDto){
        Optional<User> userOptional = userRepository.findByUsername(userRegisterRequestDto.getUsername());

        User user = userOptional.get();

        String encodedPassword = user.getPassword();

        return passwordEncoder.matches(
                userRegisterRequestDto.getPassword(), encodedPassword
        );
    }
}
