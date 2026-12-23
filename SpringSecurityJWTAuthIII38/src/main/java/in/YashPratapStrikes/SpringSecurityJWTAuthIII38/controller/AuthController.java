package in.YashPratapStrikes.SpringSecurityJWTAuthIII38.controller;

import in.YashPratapStrikes.SpringSecurityJWTAuthIII38.dto.LoginRequestDto;
import in.YashPratapStrikes.SpringSecurityJWTAuthIII38.dto.LoginResponseDto;
import in.YashPratapStrikes.SpringSecurityJWTAuthIII38.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ResourceLoader;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private AuthenticationManager authenticationManager;
    private JwtService jwtService;
    private final ResourceLoader resourceLoader;

    public AuthController(ResourceLoader resourceLoader,
                          JwtService jwtService,
                          AuthenticationManager authenticationManager) {
        this.resourceLoader = resourceLoader;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/login")
    public LoginResponseDto login(
            @RequestBody LoginRequestDto loginRequestDto){

        Authentication authenticationRequest =
                UsernamePasswordAuthenticationToken.unauthenticated(
                        loginRequestDto.getUsername(),
                        loginRequestDto.getPassword()
                );

        Authentication authentication =
                authenticationManager.authenticate(authenticationRequest);

        String token = jwtService.generateToken(authentication);
        return new LoginResponseDto(token);
    }
}
