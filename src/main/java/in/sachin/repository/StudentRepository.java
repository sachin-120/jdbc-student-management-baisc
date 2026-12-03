package in.sachin.repository;

import in.sachin.model.Student;

import javax.swing.*;
import java.sql.*;
import java.util.List;

public class StudentRepository {

    String url = System.getenv("DB_URL");
    String user = System.getenv("DB_USERNAME");
    String password = System.getenv("DB_PASSWORD");

    public void createUser(Student student){
        String sql="INSERT INTO student (name,email,age) VALUES (?,?,?)";
        try(Connection connection = DriverManager.getConnection(url, user, password);
            PreparedStatement preparedStatement=connection.prepareStatement(sql);
        ){
            preparedStatement.setString(1,student.getName());
            preparedStatement.setString(2,student.getEmail());
            preparedStatement.setInt(3,student.getAge());

            int result=preparedStatement.executeUpdate();

            if(result==1){
                System.out.println("Inserted Successfully");
            }
            else{
                System.out.println("Failed To Insert Successfully");
            }

        } catch (SQLException ex) {
            System.out.println("Database Connnection Failed");
            ex.printStackTrace();
        }
    }

    public void getStudentById(long id){

        String sql = """
        SELECT name, email, age
        FROM student
        WHERE id = ?;
        """;

        try( Connection connection=DriverManager.getConnection(url,user,password);
             PreparedStatement preparedStatement=connection.prepareStatement(sql);
        ){

            preparedStatement.setLong(1,id);

            ResultSet resultSet=preparedStatement.executeQuery();

            if (resultSet.next()) {
                Student student = mapRow(resultSet);
                System.out.println(student.toString());
            } else {
                System.out.println("Student Not Found");
            }
        }
        catch (SQLException ex) {
            System.out.println("Database Connnection Failed");
            ex.printStackTrace();
        }
    }


    public void deleteStudent(String email){
        String sql= """
                Delete from student where email=?
                    """;

        try{
            Connection connection=DriverManager.getConnection(url,user,password);
            PreparedStatement preparedStatement=connection.prepareStatement(sql);

            preparedStatement.setString(1,email);

            int result = preparedStatement.executeUpdate();

            if(result>0){
                System.out.println("Delete Element");
            }
            else{
                System.out.println("Not Successfully");
            }

        }
        catch (SQLException ex){
            System.out.println("Exception Errored!!");
            ex.printStackTrace();
        }

    }

    public void getAllUser(){
        String sql= """
                   SELECT id,name,email,age from student
                """;

        try{
            Connection connection=DriverManager.getConnection(url,user,password);
            PreparedStatement preparedStatement= connection.prepareStatement(sql);

            ResultSet resultSet=preparedStatement.executeQuery();

            System.out.println("Fetching students...");


            while(resultSet.next()){
               Student student=mapRow(resultSet);
                System.out.println(student.toString());
            }


        }
        catch(Exception ex){

        }
    }



    public Student mapRow(ResultSet set) throws SQLException {
        Student student=new Student();

        student.setName(set.getString("name"));
        student.setEmail(set.getString("email"));
        student.setAge(set.getInt("age"));

        return student;
    }


}
