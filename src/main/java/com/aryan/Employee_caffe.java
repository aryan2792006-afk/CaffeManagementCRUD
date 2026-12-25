package com.aryan;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class Employee_caffe {

    String url="jdbc:mysql://localhost:3306/caffe";
    String user="root";
    String password="aryan123";

//-------------------------------------------------------------
      public void addEmployee(String name,int age,String email,String phone,double salary,String work){
            try {
                Connection connection =DriverManager.getConnection(url, user, password);
                String query="INSERT INTO employee_caffe (name,age, email,phone,salary,work)" + 
                                        "VALUES(?,?,?,?,?,?)";
                PreparedStatement ps=connection.prepareStatement(query);
                ps.setString(1, name);
                ps.setInt(2, age);
                ps.setString(3, email);
                ps.setString(4,phone );
                ps.setDouble(5, salary);
                ps.setString(6, work);
                int rows=ps.executeUpdate();
                if(rows==1)System.out.println("successfully added");
                else System.out.println("failed to add");
                connection.close();
                
            } catch (Exception e) {
                System.out.println("Failed to add");
            }
      }

//-----------------------------------------------------------------------------------------------

      public void deleteEmployee(String name,String email){
        String query="delete from employee_caffe where name=? and email=?";
        try {
                Connection connection =DriverManager.getConnection(url, user, password);
                PreparedStatement ps=connection.prepareStatement(query);
                 ps.setString(1, name);
                ps.setString(2, email);
                int rows=ps.executeUpdate();
                if(rows==1)System.out.println("successfully deleted");
                else System.out.println("failed to add");  
                connection.close();

            } 
        catch (Exception e) {
                System.out.println("Failed to delete");
            }

      }

//-------------------------------------------------------------------------
      public void updateEmployee(String name,int age,String email,String phone,double salary,String work){
         try {
                Connection connection =DriverManager.getConnection(url, user, password);
                String query="UPDATE employee_caffe SET salary = ?,age=?, work = ?,phone=?WHERE name=?and email=?;";
                PreparedStatement ps=connection.prepareStatement(query);
                ps.setString(5, name);
                ps.setInt(2, age);
                ps.setString(6, email);
                ps.setString(4,phone );
                ps.setDouble(1, salary);
                ps.setString(3, work);
                int rows=ps.executeUpdate();
                if(rows==1)System.out.println("successfully added");
                else System.out.println("failed to add");
                connection.close();


                
            } catch (Exception e) {
                System.out.println("Failed to add");
            }
      }

    //---------------------------------------------------------------------
      public void listEmployee(){
        String query="select * from employee_caffe";
        try {
                Connection connection =DriverManager.getConnection(url, user, password);
               Statement statement = connection.createStatement();
                ResultSet resultset=statement.executeQuery(query);
                while(resultset.next()){
                       System.out.println("ID: " + resultset.getInt("id"));
               System.out.println("Name: " + resultset.getString("name"));
               System.out.println("Age: " + resultset.getInt("age"));
               System.out.println("email: " + resultset.getString("email"));

               System.out.println("Phone: " + resultset.getString("phone"));
               System.out.println("Salary: " + resultset.getDouble("salary"));
               System.out.println("Work: " + resultset.getString("work"));

              System.out.println("-----------------------------");
                }

            connection.close();         
            } 
        catch (Exception e) {
                System.out.println("Failed to add");
            }

         }
//-----------------------------------------------------------------------------------
   
public void findEmployee(int id){
        String query="select * from employee_caffe where id="+ id;
        try {
                Connection connection =DriverManager.getConnection(url, user, password);
               Statement statement = connection.createStatement();
                ResultSet resultset=statement.executeQuery(query);
                while(resultset.next()){
                       System.out.println("ID: " + resultset.getInt("id"));
               System.out.println("Name: " + resultset.getString("name"));
               System.out.println("Age: " + resultset.getInt("age"));
               System.out.println("email: " + resultset.getString("email"));

               System.out.println("Phone: " + resultset.getString("phone"));
               System.out.println("Salary: " + resultset.getDouble("salary"));
               System.out.println("Work: " + resultset.getString("work"));

              System.out.println("-----------------------------");
                }

            connection.close();         
            } 
        catch (Exception e) {
                System.out.println("Failed to add");
            }

}


}

