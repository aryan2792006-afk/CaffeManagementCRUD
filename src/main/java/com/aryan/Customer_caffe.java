package com.aryan;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Customer_caffe {

    String url="jdbc:mysql://localhost:3306/caffe";
    String user="root";
    String password="aryan123";

//-------------------------------------------------------------
      public void addCustomer(String name,int age,String email,String phone,double payment){
            try {
                Connection connection =DriverManager.getConnection(url, user, password);
                String query="INSERT INTO customer_caffe (name,age, email,phone,payment)" + 
                                        "VALUES(?,?,?,?,?)";
                PreparedStatement ps=connection.prepareStatement(query);
                ps.setString(1, name);
                ps.setInt(2, age);
                ps.setString(3, email);
                ps.setString(4,phone);
                ps.setDouble(5, payment);
                
                int rows=ps.executeUpdate();
                if(rows==1)System.out.println("successfully added");
                else System.out.println("failed to adde");
                connection.close();
                
            } catch (Exception e) {
                System.out.println("Failed to add");
            }
      }

//-----------------------------------------------------------------------------------------------

     

//-------------------------------------------------------------------------
      public void updateCustomer(String name,int age,String email,String phone,double payment){
         try {
                Connection connection =DriverManager.getConnection(url, user, password);
                String query="UPDATE employee_caffe SET salary = ?,age=?, work = ?,phone=?WHERE name=?and email=?;";
                PreparedStatement ps=connection.prepareStatement(query);
                ps.setString(5, name);
                ps.setInt(2, age);
                ps.setString(6, email);
                ps.setString(4,phone );
                ps.setDouble(1, payment);
                int rows=ps.executeUpdate();
                if(rows==1)System.out.println("successfully added");
                else System.out.println("failed to add");
                connection.close();


                
            } catch (Exception e) {
                System.out.println("Failed to add");
            }
      }

    //---------------------------------------------------------------------
      public void listCustomer(){
        String query="select * from customer_caffe";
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
               System.out.println("payement_sum: " + resultset.getDouble("payment"));

              System.out.println("-----------------------------");
                }

            connection.close();         
            } 
        catch (Exception e) {
                System.out.println("Failed to add");
            }

         }
//-----------------------------------------------------------------------------------
   
  public void totalPayments(){
        String query="SELECT SUM(payment) AS total FROM customer_caffe;";
        try {
                Connection connection =DriverManager.getConnection(url, user, password);
               Statement statement = connection.createStatement();
                ResultSet resultset=statement.executeQuery(query);
                while(resultset.next()){

               
               System.out.println("payement_sum: " + resultset.getDouble("total"));

              System.out.println("-----------------------------");
                }

            connection.close();         
            } 
        catch (Exception e) {
                System.out.println("Failed to add");
            }

         }


}

