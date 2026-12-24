package in.YashPratapStrikes.OAuthGoogleAuthentication39.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;

    private String email;

    //Ye batata hai ki user ne kis provider ke through authentication kiya hai jaise GOOGLE, GITHUB, etc.
    private String provider;

    //Ye external provider ke paas user ki jo unique ID hai usko store karta hai.
    //OIDC ke ID Token mein sub isko represent karti hai.
    private String providerSubject;

    public User(String name, String email, String provider, String providerSubject) {
        this.name = name;
        this.email = email;
        this.provider = provider;
        this.providerSubject = providerSubject;
    }
}
