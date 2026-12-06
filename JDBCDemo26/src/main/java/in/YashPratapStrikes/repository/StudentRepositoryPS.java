package in.YashPratapStrikes.repository;

import in.YashPratapStrikes.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryPS {
    String url = "jdbc:mysql://localhost:3306/jdbcdemo";
    String username = "root";
    String password = "Yash@2004";

    public void createStudent(Student student){
        String sql = """
                         INSERT INTO students(name, email, age)
                         VALUES(?, ?, ?)
                     """;

        try(
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql);
                ){

            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setInt(3, student.getAge());

            int rowsAffected = preparedStatement.executeUpdate();

            if(rowsAffected >=1 ) System.out.println("Create Student Successfull");
            else System.out.println("Creating Student failed.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateStudent(Student student, Long id){
        String sql = """
                     UPDATE students
                     SET name = ?, email = ?, age = ?
                     WHERE id = ?
                     """;
        try(
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql);
                ){

            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setInt(3, student.getAge());
            preparedStatement.setLong(4, id);

            int rowsAffected = preparedStatement.executeUpdate();

            if(rowsAffected == 1){
                System.out.println("Update operation successful");
            }else{
                System.out.println("Updation Failed");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteStudent(Long id){
        String sql = """
                DELETE FROM students WHERE id = ?
                """;
        try(
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ){

            preparedStatement.setLong(1, id);
            int rowsAffected = preparedStatement.executeUpdate();

            if(rowsAffected == 1){
                System.out.println("Delete operation successful");
            }else{
                System.out.println("Deletion Failed");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void getStudentById(Long id){
        String sql = """ 
                     SELECT id, name, email, age
                     FROM students WHERE id = ?
                     """;
        try(
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
        ){

            preparedStatement.setLong(1, id);
            try(ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    Student student = mapRow(resultSet);
                    System.out.println(student);
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getErrorCode()+e.getMessage());
        }
    }

    public void getAllStudent(){
        String sql = """ 
                     SELECT id, name, email, age
                     FROM students
                     """;
        try(
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
        ){
            try(ResultSet resultSet = preparedStatement.executeQuery()) {
                List<Student> listStudent = new ArrayList<>();

                while (resultSet.next()) {
                    Student student = mapRow(resultSet);
                    listStudent.add(student);
                    System.out.println(student);
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getErrorCode()+e.getMessage());
        }
    }

    public Student mapRow(ResultSet resultSet) throws SQLException {
        Student student = new Student();

        student.setId(resultSet.getLong("id"));
        student.setName(resultSet.getString("name"));
        student.setEmail(resultSet.getString("email"));
        student.setAge(resultSet.getInt("age"));
        return student;
    }
}
