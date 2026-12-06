package in.YashPratapstrikes.filtersDemo20.configuration;


import in.YashPratapstrikes.filtersDemo20.filters.DummyFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig {

    @Bean
    public FilterRegistrationBean<DummyFilter> getDummyFilterBean(){
        FilterRegistrationBean<DummyFilter> registrationBean =
                new FilterRegistrationBean<>();

        registrationBean.setFilter(new DummyFilter());

        //hum yaha apne filter ka order set kr skte hai
        registrationBean.setOrder(1);

        //hum yaha ye bhi set kar sakte hai ki ye filter kis particular end-point ke liye chalega
        registrationBean.addUrlPatterns("/api/*, /admin/*");
        return registrationBean;
    }
}
