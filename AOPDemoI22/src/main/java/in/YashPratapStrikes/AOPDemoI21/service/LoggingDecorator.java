package in.YashPratapStrikes.AOPDemoI21.service;

import in.YashPratapStrikes.AOPDemoI21.dto.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class LoggingDecorator implements StudentService{

    private final StudentServiceImpl studentServiceImpl;

    @Autowired
    public LoggingDecorator(StudentServiceImpl studentServiceImpl) {
        this.studentServiceImpl = studentServiceImpl;
    }

    @Override
    public void createStudent(Student student) {
        //Logging related logic
        LoggingService.logStart("StudentServiceImpl", "createStudent");

        studentServiceImpl.createStudent(student);

        LoggingService.logEnd("StudentServiceImpl", "createStudent");
    }
}
