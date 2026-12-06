package in.YashPratapstrikes.filtersDemo19.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;

@Component
@Order(2)
public class LoggingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest,
                         ServletResponse servletResponse,
                         FilterChain chain)
            throws IOException, ServletException {

        long startTime = System.currentTimeMillis();

        HttpServletRequest httpServletRequest =
                (HttpServletRequest) servletRequest;
        HttpServletResponse httpServletResponse =
                (HttpServletResponse) servletResponse;

        //UseCase: Correlation or Tracing ID
        String requestId = UUID.randomUUID().toString();
        httpServletResponse.setHeader("X-Request-ID", requestId);
        //matlab hum aayi hui request ko ek header ya id assign kar de rhe hai jisse har request ki ek unique id generate ho jayegi
        //aur future mein hum same id ko use karke kisi bhi request ki details nikal payenge

        //Request ko log krne ka kaam
        System.out.println("Incoming Request: " +
                 httpServletRequest.getMethod() + " " +
                 httpServletRequest.getRequestURI());

        chain.doFilter(servletRequest, servletResponse);

        long duration = System.currentTimeMillis() - startTime;
        //Response ko log krne ka kaam
        System.out.println("Response status: " + httpServletResponse.getStatus());
        System.out.println("Api Response Time: " + duration);
    }
}

/*
//Sabse pehle jab request aayegi toh uske upar ye niche wala kaam perform kiya jayega
System.out.println("Request entering through Logging Filter.");

//phir doFilter method next filter ko call kar dega aur agar koi filter available nhi hai toh phir DispatcherServlet ko request pass kar diya jayega
 chain.doFilter(request, response);

//phir wapas se response issi filter se pass hoke user ke pass jayega tab ye niche wala kaam  perform kiya jayega uss response pe
System.out.println("Response exited through Logging Filter.");
 */