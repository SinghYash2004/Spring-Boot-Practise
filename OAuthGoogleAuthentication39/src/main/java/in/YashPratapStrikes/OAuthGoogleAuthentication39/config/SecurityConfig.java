package in.YashPratapStrikes.OAuthGoogleAuthentication39.config;

import in.YashPratapStrikes.OAuthGoogleAuthentication39.service.CustomOidcUserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity,
                                                   CustomOidcUserService customOidcUserService){
        httpSecurity.authorizeHttpRequests(
                auth->
                        auth.requestMatchers("/", "/index.html", "/style.css", "/script.js")
                                .permitAll()
                                .anyRequest()
                                .authenticated()
                )
                .oauth2Login(oauth ->
                        oauth.userInfoEndpoint(userInfo ->
                                userInfo.oidcUserService(customOidcUserService)
                        )
                                .defaultSuccessUrl("/", true)
                ).logout(logout -> logout.logoutSuccessUrl("/"));;

        return httpSecurity.build();
    }
}
