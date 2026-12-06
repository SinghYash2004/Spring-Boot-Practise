package in.YashPratapstrikes.filtersDemo20.filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

//@Component
public class ResponseBodyFilter implements Filter{
    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain filterChain)
            throws IOException, ServletException {

        HttpServletRequest httpServletRequest =
                (HttpServletRequest) request;
        HttpServletResponse httpServletResponse =
                (HttpServletResponse) response;

// Original HTTP response ko wrap kar rahe hain taaki response body ko directly client ko bhejne ke bajaye temporarily cache (store) kar sakein.
// Isse hum response ko read bhi kar sakte hain aur modify bhi kar sakte hain.
        ContentCachingResponseWrapper wrappedResponse =
                new ContentCachingResponseWrapper(httpServletResponse);


        filterChain.doFilter(httpServletRequest, wrappedResponse);


// Cache ki gayi response body ko byte array ke form mein retrieve kar rahe hain.
// getContentAsByteArray() response ke body content ko bytes mein return karta hai.
// Abhi response body client ko directly send nahi hui hai.
        byte[] originalBodyBytes = wrappedResponse.getContentAsByteArray();


// Byte array ko String mein convert kar rahe hain taaki response body ko readable text ke form mein access kar sakein.
// Yahan default platform charset use ho raha hai; charset explicitly dena zyada safe hai, jaise StandardCharsets.UTF_8.
        String originalBody = new String(originalBodyBytes, StandardCharsets.UTF_8);


// Ek naya JSON response create kar rahe hain jismein do fields hongi:
// 1. originalResponse -> Controller se aaya original response
// 2. appName -> Application ka naam
//
// %s ek placeholder hai jise formatted() originalBody se replace karega.
// Dhyan rahe: originalBody valid JSON hona chahiye, tabhi usse directly
// JSON ke andar insert karna valid hoga.
        String modifiedBody =
                """
               {
                  "originalResponse" : %s,
                  "appName" : "Student Management System"
               }
               """.formatted(originalBody);


// Response buffer ko clear kar rahe hain taaki purani cached response body hata di jaye aur uski jagah modified response body likh sakein.
// Isse response body ka purana content replace ho jayega.
        wrappedResponse.resetBuffer();


// Modified JSON response ko response writer ke through buffer mein likh rahe hain.
// Ab response mein original response ke saath appName bhi include hoga.
// Yeh content abhi wrapper ke buffer mein hai, client ko bhejna baaki hai.
        wrappedResponse.getWriter().write(modifiedBody);


// Wrapper mein cached modified response body ko actual HTTP response mein copy
// kar rahe hain, taaki client ko modified JSON response mil sake.
// Is line ko call karna important hai, kyunki wrapper response ko cache karta hai
// aur automatically original response mein body copy nahi karta.
        wrappedResponse.copyBodyToResponse();
    }
}
