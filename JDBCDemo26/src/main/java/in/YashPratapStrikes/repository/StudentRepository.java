package in.YashPratapStrikes.repository;

import in.YashPratapStrikes.model.Student;

import java.sql.*;

public class StudentRepository {
    String url = "jdbc:mysql://localhost:3306/jdbcdemo";
    String username = "root";
    String password = "Yash@2004";

    public void createStudent(){
        try{
            Connection connection = DriverManager.getConnection(
                    url, username, password
            );

            Statement statement = connection.createStatement();
            String sql = "Insert INTO students(name, email, age)" +
                    "VALUES('Yash', 'yash@gmail.com', 22)";

            int result = statement.executeUpdate(sql);

            if(result == 1){
                System.out.println("Create operation successful");
            }else{
                System.out.println("Creation Failed");
            }

            connection.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateUser(){
        try{
            Connection connection = DriverManager.getConnection(
                    url, username, password
            );

            Statement statement = connection.createStatement();
            String sql = "UPDATE students SET age = 25 WHERE id = 1";

            int result = statement.executeUpdate(sql);

            if(result == 1){
                System.out.println("Update operation successful");
            }else{
                System.out.println("Updation Failed");
            }

            connection.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteUser(){
        try{
            Connection connection = DriverManager.getConnection(
                    url, username, password
            );

            Statement statement = connection.createStatement();
            String sql = "DELETE from students WHERE id = 1";

            int result = statement.executeUpdate(sql);

            if(result == 1){
                System.out.println("Delete operation successful");
            }else{
                System.out.println("Deletion Failed");
            }

            connection.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void getUserById(){
        try{
            Connection connection = DriverManager.getConnection(
                    url, username, password
            );

            Statement statement = connection.createStatement();
            String sql = "SELECT id, name, email, age " +
                    "FROM students WHERE id = 2";

            ResultSet resultSet = statement.executeQuery(sql);
            resultSet.next();

            Student student = mapRow(resultSet);
            System.out.println(student);

            connection.close();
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
