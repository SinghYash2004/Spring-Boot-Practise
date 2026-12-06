package in.YashPratapStrikes.repository;

import in.YashPratapStrikes.entity.Student;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepository {

    private JdbcTemplate jdbcTemplate;

    public StudentRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public void createStudent(Student student){
        String sql = """
                     INSERT INTO students(name, email, age)
                     VALUES(?, ?, ?)
                """;

        int rowsAffected = jdbcTemplate.update(sql,
                student.getName(), student.getEmail(), student.getAge());

        if(rowsAffected>=1) {
            System.out.println("Create Student Successful"
                    + "\n" + student);
        }
        else System.out.println("Creating Student failed");
    }

    public void updateStudent(Student student, Long id) {
        String sql = """
                 UPDATE students
                 SET name = ?, email = ?, age = ?
                 WHERE id = ?
                 """;

        int rowsAffected = jdbcTemplate.update(sql,
                student.getName(), student.getEmail(), student.getAge(), id);

        if (rowsAffected == 1) {
            System.out.println("Student Updated Successfully!"
                    + "\n" + getStudentByIdForUD(id));
        } else {
            System.out.println("Updation Failed: Student not found");
        }
    }

    public void deleteStudent(Long id) {
        String sql = """
                 DELETE FROM students WHERE id = ?
                 """;

        Student deletedStudent = getStudentByIdForUD(id);
        int rowsAffected = jdbcTemplate.update(sql, id);

        if (rowsAffected == 1) {
            System.out.println("Student Deleted Successfully!"
                    + "\n" + deletedStudent);
        } else {
            System.out.println("Deletion Failed");
        }

    }

    public Student getStudentById(Long id){
        String sql = """ 
                     SELECT id, name, email, age
                     FROM students WHERE id = ?
                     """;

        Student student  =  jdbcTemplate.queryForObject(sql, new StudentRowMapper(), id);
        System.out.println("Fetching details for Student with id: " + id + ".");
        System.out.println(student);
        return student;
    }

    public Student getStudentByIdForUD(Long id){
        String sql = """ 
                     SELECT id, name, email, age
                     FROM students WHERE id = ?
                     """;

        return jdbcTemplate.queryForObject(sql, new StudentRowMapper(), id);
    }

    private final RowMapper<Student> studentBeanPropertyRowMapperRowMapper =
            new BeanPropertyRowMapper<>(Student.class);

    public List<Student> getAllStudent(){
        String sql = """ 
                     SELECT id, name, email, age
                     FROM students
                     """;

        List<Student> students =  jdbcTemplate.query(sql, studentBeanPropertyRowMapperRowMapper);
        System.out.println("Fetching details of all Students.");
        System.out.println(students);
        return students;
    }
}
