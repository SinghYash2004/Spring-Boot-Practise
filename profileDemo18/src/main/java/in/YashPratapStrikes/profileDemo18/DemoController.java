package in.YashPratapStrikes.profileDemo18;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/demo")
public class DemoController {

    @Value("${app.welcome.message}")
    String message;

    @Value("${app.welcome.code}")
    private Integer code;

    @Value("${app.welcome.users}")
    private List<String> users;


    @Value("${app.welcome.users[0]}")
    private String firstUser;

    @GetMapping
    public ResponseEntity<String> greet(){
        System.out.println(users);
        System.out.println(firstUser);
        return ResponseEntity.ok(message + " : " + code);
    }
}
