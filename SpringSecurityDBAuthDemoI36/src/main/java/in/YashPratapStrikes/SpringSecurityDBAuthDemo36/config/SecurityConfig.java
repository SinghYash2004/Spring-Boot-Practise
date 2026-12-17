package in.YashPratapStrikes.SpringSecurityDBAuthDemo36.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

//@Configuration
//public class SecurityConfig {
//
//    @Bean
//    public PasswordEncoder passwordEncoder(){
//        return new BCryptPasswordEncoder();
//    }
//    //yaha hamare application mein ek problem aayegi kyuki humne Spring Security ke imp parts ko override hi nhi kiya hai
//    //jaise UserDetailsService and SecurityFilterChain thus their by default implementation will work and then it wik=ll create
//    //a defualt password which user has to provide when he first tries ko create or register a new account for him, and
//    //this is  not an ideal approach hence abhi  k liye hum apne Bean create nhi karenge aur bean creation ko comment kar denge.
//}
