package in.YashPratapStrikes.config;


import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@Configuration
@ComponentScan(basePackages = "in.YashPratapStrikes")
@EnableWebMvc
public class WebConfig {
}
