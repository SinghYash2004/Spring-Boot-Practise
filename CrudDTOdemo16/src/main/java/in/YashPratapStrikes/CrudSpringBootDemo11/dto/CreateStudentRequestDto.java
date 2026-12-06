package in.YashPratapStrikes.CrudSpringBootDemo11.dto;

import jakarta.validation.constraints.*;
import org.aspectj.bridge.IMessage;

public class CreateStudentRequestDto {

    @NotBlank(message = "Name cannot be Null/Empty/Blank.")
    @Size(min = 2, max = 50, message = "Student name must be within 2 to 50 Characters.")
    private String name;

    @NotNull(message = "Age is Required")
    @Min(value = 18, message = "Student must be 18+ to use this application.")
    private int age;

    @NotBlank(message = "Student email must not be blank.")
    @Email(message = "Provide a Valid Email.")
    private String email;

    @NotNull(message = "Roll No must be valid.")
    private int rollNo;

    @NotBlank(message = "Subject is required.")
    private String subject;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
