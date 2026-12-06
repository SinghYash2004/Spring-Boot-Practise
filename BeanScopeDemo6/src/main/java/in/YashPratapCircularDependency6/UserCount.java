package in.YashPratapCircularDependency6;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class UserCount {
    public UserCount(){
        System.out.println("New User Created");
    }
}
