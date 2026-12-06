package in.YashPratapStrikes;

import in.YashPratapStrikes.model.Student;
import in.YashPratapStrikes.repository.StudentRepository;
import in.YashPratapStrikes.repository.StudentRepositoryPS;

public class Main {
    public static void main(String[] args){

        //StudentRepository studentRepository = new StudentRepository();
        //studentRepository.createUser();
        //studentRepository.updateUser();
        //studentRepository.deleteUser();
        //studentRepository.getUserById();

        StudentRepositoryPS studentRepositoryPS = new StudentRepositoryPS();
        //studentRepositoryPS.createStudent(new Student("Rohit", "rohit@gmail.com", 25));
        //studentRepositoryPS.updateStudent(new Student("Yash Pratap", "yashpratap@gmail.com", 23), 2L);
        //studentRepositoryPS.deleteStudent(3L);
        //studentRepositoryPS.getStudentById(2L);
        studentRepositoryPS.getAllStudent();
    }
}
