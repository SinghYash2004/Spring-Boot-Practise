package in.YashPratapCircularDependency6;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("in.YashPratapCircularDependency6")
public class AppConfig {

    @Bean
    public OrderService2 getOrder1(){
        return new OrderService2();
    }

    @Bean
    public OrderService2 getOrder2(){
        return new OrderService2();
    }
}
