package in.YashPratapStrikes.HibernateDemo28.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
            name = "student_name"
    )
    private String name;

    @Column(
            unique = true
    )
    private String email;
    private int age;

    @Embedded
    private Address address;

    @Column(precision = 5, scale = 2)
    private BigDecimal percentage;

    private LocalDate dateOfBirth;
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private StudentStatus status;

    @Transient
    private String displayName;

    @Convert(converter = BooleanToStringConverter.class)
    public Boolean isMonitored;

    public Student(){}

    public Student(Long id, String name, String email, int age,
                   Address address, BigDecimal percentage,
                   LocalDate dateOfBirth, LocalDateTime createdAt,
                   StudentStatus status, String displayName, Boolean isMonitored) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.address = address;
        this.percentage = percentage;
        this.dateOfBirth = dateOfBirth;
        this.createdAt = createdAt;
        this.status = status;
        this.displayName = displayName;
        this.isMonitored = isMonitored;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public BigDecimal getPercentage() {
        return percentage;
    }

    public void setPercentage(BigDecimal percentage) {
        this.percentage = percentage;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public StudentStatus getStatus() {
        return status;
    }

    public void setStatus(StudentStatus status) {
        this.status = status;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public Boolean getMonitored() {
        return isMonitored;
    }

    public void setMonitored(Boolean monitored) {
        isMonitored = monitored;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                ", address=" + address +
                ", percentage=" + percentage +
                ", dateOfBirth=" + dateOfBirth +
                ", createdAt=" + createdAt +
                ", status=" + status +
                ", displayName='" + displayName + '\'' +
                ", isMonitored=" + isMonitored +
                '}';
    }
}
