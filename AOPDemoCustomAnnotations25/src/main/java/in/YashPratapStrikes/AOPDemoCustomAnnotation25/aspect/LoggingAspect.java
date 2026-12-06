package in.YashPratapStrikes.AOPDemoCustomAnnotation25.aspect;

import in.YashPratapStrikes.AOPDemoCustomAnnotation25.annotation.TrackExecutionTime;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    @Before("execution(String " +
            "in.YashPratapStrikes.AOPDemoCustomAnnotation25.service.StudentService.getStudent(String))")
    public void logBeforeExecution(){
        System.out.println("Method Intercepted!");
    }

    @Around("@annotation(trackExecutionTime)")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint,
                                       TrackExecutionTime trackExecutionTime)
            throws Throwable{

        long startTime = System.currentTimeMillis();

        try{
            return joinPoint.proceed();
        } finally {
            long timeTaken = System.currentTimeMillis() - startTime;

            String operation = trackExecutionTime.operation();
            if(operation.isBlank()){
                operation = joinPoint.getSignature().getName();
            }

            long warningThreshold = trackExecutionTime.warnAfterMillis();

            if(timeTaken>=warningThreshold){
                System.out.println(
                        "SLOW OPERATION: " + operation + " took "+ timeTaken+ " ms"
                );
            }else{
                System.out.println(
                        "Time taken by " + operation + " execution(ms): " + timeTaken
                  );
            }
        }
    }
}
