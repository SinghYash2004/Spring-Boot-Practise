package in.YashPratapStrikes.OAuthGoogleAuthentication39.repository;


import in.YashPratapStrikes.OAuthGoogleAuthentication39.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByProviderAndProviderSubject(String provider,
                                                    String providerSubject);
    //provider + providerSubject milkar external identity identify karte hain.
}
