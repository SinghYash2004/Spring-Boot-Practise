package in.YashPratapStrikes;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("in.YashPratapStrikes")
public class AppConfig {

    //ye CartService4init ke demonstration ke liye tha
    //jab bhi initMethod ka demonstration chahiye toh isko uncomment kar do
//    @Bean(value = "myCart", initMethod = "start")
//    public CartService4init getCartBean(){
//        return new CartService4init();
//    }
}
