package in.YashPratapstrikes.filtersDemo20.filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class DummyFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpServletRequest =
                (HttpServletRequest) request;

        //Iss method se check krne pe filter call hoga hi hoga, lekin run karega ya nhi ye depend krta hai ki hum if statement ke
        //ander kya condition dete hai, lekin Configuration class mein bean creation ke time pe hi spring boot check kr lega
        //ki agar request kisi aur endpoint pe aayi hai jo iss filter ke liye nhi banaya gya hai, toh spring iss filter ko
        //call hi nhi karta hai aur bean bhi nhi banata.
        String uri = httpServletRequest.getRequestURI();
        if(!uri.startsWith("/api/")){
            chain.doFilter(request, response);
        }

        System.out.println("Dummy Filter Called!");

        chain.doFilter(request, response);
    }
}
