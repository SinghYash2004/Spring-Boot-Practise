package in.YashPratapStrikes.AOPDemoII23.aspect;

import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    @Before("in.YashPratapStrikes.AOPDemoII23.pointCuts.CustomPointCuts.studentServiceAll()")
    public void logBeforeExecution(){
        System.out.println("Method Intercepted Before Execution.");
    }



}
