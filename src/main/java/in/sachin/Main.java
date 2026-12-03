package in.sachin;

import in.sachin.model.Student;
import in.sachin.repository.StudentRepository;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        System.out.println("Hello World");

        StudentRepository studentRepository=new StudentRepository();

//        studentRepository.createUser(new Student("ssachin4487@gmail.com",21,"sachin"));

//        studentRepository.getStudentById(8);
//        studentRepository.deleteStudent("ssachin4487@gmail.com");

        studentRepository.getAllUser();
    }
}
