package in.YashPratapStrikes.OAuthGoogleAuthentication39.service;

import in.YashPratapStrikes.OAuthGoogleAuthentication39.entity.User;
import in.YashPratapStrikes.OAuthGoogleAuthentication39.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public User registerOrUpdate(String provider,
                                 OidcUser oidcUser){
        String providerSubject = oidcUser.getSubject();
        String name = oidcUser.getClaimAsString("name");
        String email = oidcUser.getClaimAsString("email");

        Optional<User> existingUser = userRepository.findByProviderAndProviderSubject(
                provider, providerSubject
        );

        if(existingUser.isPresent()){
            User user = existingUser.get();
            user.setName(name);
            user.setEmail(email);

            return user;
        }

        User newUser = new User(name, email, provider, providerSubject);
        return userRepository.save(newUser);
    }

    public Optional<User> findByProviderAndSubject(String provider,
                                                   String subject){
        return userRepository.findByProviderAndProviderSubject(
                provider, subject);
    }
}
