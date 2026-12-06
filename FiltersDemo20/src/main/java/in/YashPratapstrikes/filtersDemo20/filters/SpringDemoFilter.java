package in.YashPratapstrikes.filtersDemo20.filters;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/*
OncePerRequestFilter: Spring Framework ki abstract class hai jo ek request ke normal processing flow mein filter ko ek
baar execute karne ke liye design ki gayi hai. Iska use logging, JWT authentication aur request validation jaise tasks mein hota hai.
Ismein doFilterInternal() method override karte hain.
 */
public class SpringDemoFilter extends OncePerRequestFilter {


    /*
    shouldNotFilter() OncePerRequestFilter ka ek method hai jo decide karta hai ki kisi particular request par
    filter execute karna hai ya skip karna hai.
     */
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request){
        String uri = request.getRequestURI();

        return !uri.startsWith("/api/*");
    }


    /*
    doFilterInternal() ek method hai jo OncePerRequestFilter class ke andar hota hai. Is method ke andar hum define karte
    hain ki request aane par filter ko kya kaam karna hai.

    Ye automatic HttpServletRequest aur HttpServletResponse leta hai as parameter, toh hume typecast krne ki jaruart nhi  padti.
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        //perform Filter Business Logic
        //then call doFilter Method
        filterChain.doFilter(request, response);
    }
}
