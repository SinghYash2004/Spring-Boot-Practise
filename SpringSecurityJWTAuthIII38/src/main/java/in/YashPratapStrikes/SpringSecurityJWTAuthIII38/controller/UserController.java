package in.YashPratapStrikes.SpringSecurityJWTAuthIII38.controller;

import in.YashPratapStrikes.SpringSecurityJWTAuthIII38.dto.UserRegisterRequestDto;
import in.YashPratapStrikes.SpringSecurityJWTAuthIII38.dto.UserRegisterResponseDto;
import in.YashPratapStrikes.SpringSecurityJWTAuthIII38.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.net.Authenticator;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private AuthService authService;

    public UserController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/hello")
    public String sayHello(Authentication authentication) {
        return "Login Successful!" + "\n" + "Welcome Back " + authentication.getName() + ".";
    }

    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDto> register(
            @RequestBody UserRegisterRequestDto registerRequestDto) {
        UserRegisterResponseDto responseDto = authService.register(registerRequestDto);
        return ResponseEntity.ok(responseDto);
    }

}