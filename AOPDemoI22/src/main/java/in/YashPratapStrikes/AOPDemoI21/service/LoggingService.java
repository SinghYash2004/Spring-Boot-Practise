package in.YashPratapStrikes.AOPDemoI21.service;

public class LoggingService {

    public static void logStart(String className, String methodName){
        System.out.println("Executing -> " + className + ": " +  methodName);
    }

    public static void logEnd(String className, String methodName){
        System.out.println("Finishing -> " + className + ": " +  methodName);
    }
}
