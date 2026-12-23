package in.YashPratapStrikes.SpringSecurityJWTAuthIII38.config;


import in.YashPratapStrikes.SpringSecurityJWTAuthIII38.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider(
            CustomUserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder
    ){
        DaoAuthenticationProvider provider  =
                new DaoAuthenticationProvider(userDetailsService);

        provider.setPasswordEncoder(passwordEncoder);
        return provider;
    }
    /*
    DaoAuthenticationProvider ko database authentication perform karne ke liye mainly 2 dependencies ki zarurat hoti hai:
    UserDetailsService aur PasswordEncoder. UserDetailsService internally loadUserByUsername() method call karke
    database se user ki details fetch karta hai aur UserDetails object return karta hai. Wahin PasswordEncoder ka
    matches() method user ke entered raw password ko database mein stored encoded password ke saath verify karta hai.
    Isiliye hum DaoAuthenticationProvider create karte waqt CustomUserDetailsService aur PasswordEncoder provide karte hain,
    taaki provider independently user details fetch aur password verification dono perform kar sake.
     */

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity httpSecurity,
            DaoAuthenticationProvider provider,
            JwtAuthenticationConverter jwtAuthenticationConverter){

        httpSecurity.csrf(csrf-> csrf.disable())
                .authenticationProvider(provider)

                .authorizeHttpRequests(auth->
                        auth.requestMatchers("/api/users/register",
                                        "/auth/login").permitAll()
                                .anyRequest().authenticated()
                )
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS))
                .oauth2ResourceServer(oauth->
                        oauth.jwt(jwt->
                                jwt.jwtAuthenticationConverter(jwtAuthenticationConverter)))
        ;

        return httpSecurity.build();
    }

    /*
    Hum chahte hain ki SecretKey object ko baar-baar manually create na karna pade.
    Spring ek baar SecretKey object create karega aur application mein jahan zaroorat hogi, wahan inject kar sakte hain.
    SecretKey -> Method ka return type hai. Ye cryptographic key represent karta hai.
                 SecretKey ek cryptographic key hai jo JWT ko digitally sign aur verify karne mein help karti hai.
    @Value() -> Iska kaam hai application.properties se value read karna aur method parameter mein inject karna.
    Base64 -> Base64 ek encoding technique hai jo binary data ko text format mein represent karti hai.
     */
    @Bean
    public SecretKey jwtSecretKey(@Value("${jwt.secret}") String secret){
        byte[] decodedKey = Base64.getDecoder().decode(secret);
        return new SecretKeySpec(decodedKey, "HmacSHA256");
    }
    /*
    Ye @Bean method application.properties se jwt.secret ki value @Value("${jwt.secret}") ke through read karta hai,
    jo Base64 encoded format mein stored hoti hai. Base64.getDecoder() Base64 decoding ke liye decoder object provide
    karta hai aur .decode(secret) us encoded secret ko decode karke original bytes (byte[]) mein convert kar deta hai,
    jise hum decodedKey variable mein store karte hain. Ab new SecretKeySpec(decodedKey, "HmacSHA256") decoded bytes
    se ek cryptographic secret key create karta hai aur "HmacSHA256" specify karta hai ki is key ka use
    HMAC-SHA256 algorithm ke saath hoga. SecretKeySpec internally SecretKey interface implement karta hai, i
    sliye hum iska object directly SecretKey return type mein return kar sakte hain. Finally, @Bean ki wajah se
    Spring is returned SecretKey object ko IoC Container mein register kar deta hai, taaki JWT signing aur verification
    ke time application mein kahin bhi dependency injection ke through reuse kiya ja sake
     */

    @Bean
    public AuthenticationManager authenticationManager(
            DaoAuthenticationProvider authenticationProvider){
        return new ProviderManager(authenticationProvider);
    }
    /*
    Is bean ka kaam ek AuthenticationManager create karna hai, jo authentication requests ko handle karta hai.
    DaoAuthenticationProvider authenticationProvider parameter ke through Spring is bean mein humara configured
    DaoAuthenticationProvider inject karta hai, jo database se user details fetch karke password verify karna jaanta hai.
    new ProviderManager(authenticationProvider) ek ProviderManager object create karta hai, jo AuthenticationManager
    interface implement karta hai aur internally diye gaye DaoAuthenticationProvider ko authentication delegate karta hai.
    Finally, hum is object ko AuthenticationManager return type mein return karte hain, jisse Spring IoC Container mein
    bean register ho jaata hai aur hum ise apne authentication flow mein dependency injection ke through use kar sakte hain.
     */


    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter(){

        JwtGrantedAuthoritiesConverter authoritiesConverter =
                new JwtGrantedAuthoritiesConverter();

        authoritiesConverter.setAuthoritiesClaimName("authorities");

        authoritiesConverter.setAuthorityPrefix("");

        JwtAuthenticationConverter authenticationConverter =
                new JwtAuthenticationConverter();

        authenticationConverter.setJwtGrantedAuthoritiesConverter(
                authoritiesConverter
        );

        return authenticationConverter;
    }
    /*
    Ye @Bean method JWT token ke andar stored user authorities/roles ko Spring Security ke GrantedAuthority format
    mein convert karne ke liye JwtAuthenticationConverter object configure karta hai. Sabse pehle new
    JwtGrantedAuthoritiesConverter() ek converter object create karta hai, jo JWT ke claims se authorities
    extract karta hai. setAuthoritiesClaimName("authorities") batata hai ki JWT ke andar authorities kis claim se
    read karni hain, yani authorities claim se. setAuthorityPrefix("") default SCOPE_ prefix ko remove karta hai,
    taaki agar JWT mein ROLE_ADMIN stored hai toh Spring Security usko exactly ROLE_ADMIN ke naam se recognize kare.
    Uske baad new JwtAuthenticationConverter() JWT authentication converter create karta hai, aur
    setJwtGrantedAuthoritiesConverter(authoritiesConverter) ke through hum apna customized authorities converter iske
    saath attach kar dete hain. Finally, ye configured JwtAuthenticationConverter return hota hai, jise Spring Security
    incoming JWT se user ki authorities extract karke authentication aur authorization ke liye use karta hai.
     */

    @Bean
    public JwtEncoder jwtEncoder(SecretKey secretKey){
        return NimbusJwtEncoder.withSecretKey(secretKey)
                .algorithm(MacAlgorithm.HS256).build();
    }
    /*
    Ye @Bean method JWT token ko generate/sign karne ke liye JwtEncoder object create karta hai.
    SecretKey secretKey parameter ke through Spring humari previously created SecretKey bean inject karta hai,
    jise JWT ki signing key ke roop mein use kiya jaata hai. NimbusJwtEncoder.withSecretKey(secretKey)
    Nimbus JWT encoder ko humari secret key provide karta hai, .algorithm(MacAlgorithm.HS256)
    specify karta hai ki JWT signing ke liye HMAC-SHA256 algorithm use hoga, aur .build() finally configured
    JwtEncoder object create karke return karta hai. @Bean ki wajah se Spring is object ko IoC Container mein
    register kar deta hai, taaki hum ise JWT generate karte waqt dependency injection ke through use kar sakein.
     */

    @Bean
    public JwtDecoder jwtDecoder(SecretKey secretKey,
                                 @Value("${jwt.issuer}") String issuer){
        NimbusJwtDecoder decoder = NimbusJwtDecoder
                .withSecretKey(secretKey).macAlgorithm(MacAlgorithm.HS256).build();

        decoder.setJwtValidator(JwtValidators.createDefaultWithIssuer(issuer));
        return decoder;
    }
    /*
    Ye @Bean method JWT token ko decode aur validate karne ke liye JwtDecoder object create karta hai.
    SecretKey secretKey parameter ke through Spring humari previously created secret key inject karta hai,
    jiska use JWT ki signature verify karne ke liye hota hai. NimbusJwtDecoder.withSecretKey(secretKey)
    Nimbus decoder ko secret key provide karta hai, .macAlgorithm(MacAlgorithm.HS256) specify karta hai ki
    token HS256 algorithm se sign hua hona chahiye, aur .build() configured JwtDecoder object create karta hai.
    Uske baad decoder.setJwtValidator() ke through hum JWT validation rules configure karte hain, jahan
    JwtValidators.createDefaultWithIssuer(issuer) default JWT validations (jaise expiration check) ke saath issuer
    validation bhi enable karta hai. Yahan @Value("${jwt.issuer}") application.properties se expected issuer
    ki value fetch karta hai. Finally, return decoder configured decoder ko Spring IoC Container mein bean ke roop
    mein register kar deta hai, jise Spring Security incoming JWT tokens ko decode aur validate karne ke liye use karta hai.
     */

    /*
    - JwtEncoder: Ye secret key ko encode nahi karta, balki secret key ka use karke JWT token ko sign karta hai.
                  Jab hum login ke baad JWT generate karenge, tab ye kaam aayega.
    - JwtDecoder: Ye secret key ko decode nahi karta, balki usi secret key ka use karke incoming JWT ki signature
                  verify karta hai aur token ko decode karke uske claims (username, roles, expiry etc.) access karne deta hai.
     */
}