package in.YashPratapstrikes.filtersDemo19.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;


@Component
@Order(1)
public class AuthenticationFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest,
                         ServletResponse servletResponse,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpServletRequest =
                (HttpServletRequest) servletRequest;
        HttpServletResponse httpServletResponse =
                (HttpServletResponse) servletResponse;

        String token = httpServletRequest.getHeader("token");
        String api_key = httpServletRequest.getHeader(("x-api-key"));

        //yaha hum iska authentication check krenge, agar token invalid hua toh request aage nhi badhegi
        if(token == null || !token.equals("12345")){
            httpServletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            System.out.println("Unauthorized Access");
            return;
        }

        if(api_key == null || !api_key.equals("secretkey123")){
            httpServletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            httpServletResponse.setContentType("application/json");
            httpServletResponse.getWriter().write(
                    "{\n" +
                            "    \"message\" : \"API Key is either missing or Invalid.\"\n" +
                            "}"
            );
            System.out.println("Invalid Api Key");
            return;
        }

        chain.doFilter(servletRequest, servletResponse);
    }
}
