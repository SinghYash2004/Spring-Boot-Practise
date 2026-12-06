package in.YashPratapstrikes.filtersDemo20.filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;

//@Component
public class AuthenticationFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain filterChain)
            throws IOException, ServletException {

        HttpServletRequest httpServletRequest =
                (HttpServletRequest) request;
        HttpServletResponse httpServletResponse =
                (HttpServletResponse) response;

        String token = httpServletRequest.getHeader("token");

        if(token == null || token.equals("token@123")){
            httpServletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            httpServletResponse.setContentType("applicaton/json");
            httpServletResponse.getWriter().write("{\n" +
                    "    \"message\" : \"Token Entered is either NULL or Incorrect!\"\n" +
                    "}");
            return;
        }

        filterChain.doFilter(request, response);
    }
}
