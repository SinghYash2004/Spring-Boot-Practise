package in.YashPratapStrikes.SpringSecurityDBAuthDemo36.controller;

import in.YashPratapStrikes.SpringSecurityDBAuthDemo36.dto.UserRegisterRequestDto;
import in.YashPratapStrikes.SpringSecurityDBAuthDemo36.dto.UserRegisterResponseDto;
import in.YashPratapStrikes.SpringSecurityDBAuthDemo36.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/users")
public class UserController {

    private AuthService authService;

    public UserController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/hello")
    public String sayHello(){
        return "Hello World";
    }

    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDto> register(
            @RequestBody UserRegisterRequestDto registerRequestDto){
        UserRegisterResponseDto responseDto = authService.register(registerRequestDto);
        return ResponseEntity.ok(responseDto);
    }

    @PostMapping("/login")
    public ResponseEntity<Boolean> login(
            @RequestBody UserRegisterRequestDto registerRequestDto){
        Boolean loggedIn = authService.login(registerRequestDto);
        return ResponseEntity.ok(loggedIn);
    }

    @GetMapping("/csrf")
    public CsrfToken getCsrfToken(CsrfToken csrfToken){
        return csrfToken;
    }
}
