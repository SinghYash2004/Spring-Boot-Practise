package in.YashPratapStrikes.SpringSecurityDBAuthDemoII37.controller;

import in.YashPratapStrikes.SpringSecurityDBAuthDemoII37.dto.UserRegisterRequestDto;
import in.YashPratapStrikes.SpringSecurityDBAuthDemoII37.dto.UserRegisterResponseDto;
import in.YashPratapStrikes.SpringSecurityDBAuthDemoII37.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private AuthService authService;

    public UserController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello World";
    }

    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDto> register(
            @RequestBody UserRegisterRequestDto registerRequestDto) {
        UserRegisterResponseDto responseDto = authService.register(registerRequestDto);
        return ResponseEntity.ok(responseDto);
    }

}