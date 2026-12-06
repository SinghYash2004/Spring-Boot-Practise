package in.YashPratapStrikes.AOPDemoII23.aspect;

import in.YashPratapStrikes.AOPDemoII23.dto.Student;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

//@Component
@Aspect
public class LoggingAspect {

    /*
    Here is a Before Method with method which do not take any argument
    @Before("execution(String in.YashPratapStrikes.AOPDemoII23.service.StudentService.createStudent())")
    public void logBeforeMethodExecutionWithNoArgument{
        System.out.println("A StudentService method is about to execute. (Before)");
    }
    */

    @Before("execution(in.YashPratapStrikes.AOPDemoII23.dto.Student " +
            "in.YashPratapStrikes.AOPDemoII23.service.StudentService" +
            ".createStudent(in.YashPratapStrikes.AOPDemoII23.dto.Student))")
    public void logBeforeMethodExecution() {
        System.out.println(
                "A StudentService method is about to execute. (Before)"
        );
    }

    /*
    This method will execute only when the target method will execute successfully and will not throw any exception.
    @AfterReturning(pointcut = "execution(in.YashPratapStrikes.AOPDemoII23.dto.Student " +
                               "in.YashPratapStrikes.AOPDemoII23.service.StudentService" +
                               ".createStudent(in.YashPratapStrikes.AOPDemoII23.dto.Student))",
                    returning = "result")
    public void logAfterReturningMethodExecution(Student result) {
        System.out.println(
                "StudentService method executed successfully! (AfterReturning)" + "\n" +
                "Target Method Returned-> " +
                        "NAME: " + result.getName() +
                        " AGE: " + result.getAge()
        );

        result.setAge(20);
        result.setName("YASH");
        System.out.println(
                        "Modification By @AfterReturning Advice-> " +
                        "NAME: " + result.getName() +
                        "  AGE: " + result.getAge()
        );
        //But this is not a correct method to do so.
    }
    */

    //Executes when target method throws an exception
    @AfterThrowing(value = "execution(* in.YashPratapStrikes.AOPDemoII23.service.StudentService.createStudent(..))",
                   throwing = "exception")
    public void logAfterThrowingMethod(Throwable exception){
        System.out.println("Inside @AfterThrowing Advice.");

        System.out.println(
                "Exception type: " +
                        exception.getClass().getSimpleName()
        );
        System.out.println(
                "Exception message: " +
                        exception.getMessage()
        );
    }

    //ye method dono time execute hoga chahe target method exception throw kare ya fir kuch return kre
    @After(value = "execution(* in.YashPratapStrikes.AOPDemoII23.service.StudentService.createStudent(..))")
    public void logAfterMethod(){
        System.out.println("LogAfterMethod executed successfully.");
    }
}
