package in.YashPratap;

import in.strikes.CartService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("in.YashPratap")
public class AppConfig {

    @Bean
    public User createUser() {
        return new User("Yash", 22);
    }

    @Bean("newCartBean")
    public CartService createCartService(){
        return new CartService();
    }
}
