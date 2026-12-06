package in.YashPratapStrikes.AOPDemoII23.pointCuts;

import org.aspectj.lang.annotation.Pointcut;

public class CustomPointCuts {
    //we can create custom pointcuts which we can use multiple times in our programs, and we just have to pass the whole
    //path of the method nd the method will be empty.

    //for all classes inside service packages or it's subpackages
    @Pointcut("within(in.YashPratapStrikes.AOPDemoII23.service..*)")
    public void studentServiceAll(){

    }


}
