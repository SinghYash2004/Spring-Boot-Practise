package in.YashPratapStrikes.AOPDemoI21.service;

import in.YashPratapStrikes.AOPDemoI21.dto.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class ExecutionTimeService implements StudentService{
    private final LoggingDecorator loggingDecorator;

    @Autowired
    public ExecutionTimeService(LoggingDecorator loggingDecorator) {
        this.loggingDecorator = loggingDecorator;
    }

    @Override
    public void createStudent(Student student) {
        long start = System.currentTimeMillis();

        loggingDecorator.createStudent(student);

        long end  = System.currentTimeMillis();
        System.out.println("Total time taken = " + (end-start));
    }
}
