package in.YashPratapStrikes.AOPDemoII23.aspect;

import in.YashPratapStrikes.AOPDemoII23.dto.Student;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Aspect
public class LoggingAspectAround {

    @Around("execution(* in.YashPratapStrikes.AOPDemoII23.service.StudentService.createStudentForAround(..))")
    public Student logAroundMethodExecution
            (ProceedingJoinPoint joinPoint)
            throws Throwable {

        System.out.println("Before Target Method Execution in @Around.");
        System.out.println("Starting: " + joinPoint.getSignature().getName());
        System.out.println(Arrays.toString(joinPoint.getArgs()));
        System.out.println(joinPoint.getTarget());
        System.out.println(joinPoint.getThis());

        try{
            Student student = (Student) joinPoint.proceed();
            System.out.println("Name: " + student.getName() + "\t Age: " + student.getAge());
            System.out.println("After Target Method Execution in @Around.");

            student.setName("Yash");
            student.setAge(25);
            System.out.println("Name: " + student.getName() + "\t Age: " + student.getAge());
            return student;
        }catch(Exception e){
            System.out.println("Execution Failed: "+e.getMessage());
            throw e;
            //return null; isse hum exception ko consume bhi kar skte hai jisse user ko pata hi nhi chalega ki exception aayi bhi thi
        }

        finally{
            System.out.println("This will always get executed.");
        }
    }
}
