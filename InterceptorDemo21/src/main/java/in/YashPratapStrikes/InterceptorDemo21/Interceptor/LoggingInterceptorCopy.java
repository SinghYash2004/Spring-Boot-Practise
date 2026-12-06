package in.YashPratapStrikes.InterceptorDemo21.Interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

//@Component
public class LoggingInterceptorCopy implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler)
            throws Exception {
        System.out.println("Inside preHandler Method!");
        Thread.sleep(1000);

        HandlerMethod handlerMethod = (HandlerMethod) handler;
        String controllerName = handlerMethod.getBeanType().getName();
        String methodName = handlerMethod.getMethod().getName();
        System.out.println("Controller Called: " + controllerName);
        System.out.println("Method Called: " + methodName );

        /*
        However incase handler is not an instance of HandlerMethod (Controller ka representation hota hai),
        it may throw error so for safety purpose we generally use below method
        if(handler instanceof HandlerMethod handlerMethod){
            String controllerName = handlerMethod.getBeanType().getName();
            String methodName = handlerMethod.getMethod().getName();
            System.out.println("Controller Called: " + controllerName);
            System.out.println("Method Called: " + methodName );
        }*/

        Thread.sleep(1000);
        System.out.println("Exiting preHandler Method!");
        Thread.sleep(1000);
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request,
                           HttpServletResponse response,
                           Object handler,
                           @Nullable ModelAndView modelAndView)
            throws Exception {
        Thread.sleep(1000);
        System.out.println("PostHandler Called!");
    }

    @Override
    public void afterCompletion(HttpServletRequest request,
                                HttpServletResponse response,
                                Object handler,
                                @Nullable Exception ex)
            throws Exception {
        Thread.sleep(1000);
        System.out.println("afterCompletion Called!");

    }
}
