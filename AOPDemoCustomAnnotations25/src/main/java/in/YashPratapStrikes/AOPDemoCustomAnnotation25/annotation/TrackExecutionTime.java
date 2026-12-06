package in.YashPratapStrikes.AOPDemoCustomAnnotation25.annotation;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface TrackExecutionTime {
    String operation() default "Operation";
    long warnAfterMillis() default 5000;
}
