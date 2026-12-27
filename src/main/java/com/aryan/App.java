package com.aryan;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

/**
 * Hello world!
 */
public class App {
    public static void menu(){
     System.out.println("\n==========================================");
        System.out.println("          ☕ WELCOME TO L'CAFFE ☕");
        System.out.println("==========================================");

        System.out.println("\n--------- HOT BEVERAGES ---------");
        System.out.println("101. Espresso             Rs. 80");
        System.out.println("102. Cappuccino           Rs. 120");
        System.out.println("103. Cafe Latte           Rs. 130");
        System.out.println("104. Americano             Rs. 100");
        System.out.println("105. Hot Chocolate         Rs. 140");
        System.out.println("106. Masala Tea            Rs. 40");

        System.out.println("\n--------- COLD BEVERAGES ---------");
        System.out.println("201. Cold Coffee           Rs. 130");
        System.out.println("202. Chocolate Shake       Rs. 150");
        System.out.println("203. Oreo Shake            Rs. 170");
        System.out.println("204. Iced Americano        Rs. 110");
        System.out.println("205. Lemon Iced Tea         Rs. 90");

        System.out.println("\n--------- FAST FOOD ---------");
        System.out.println("301. Veg Burger            Rs. 100");
        System.out.println("302. Cheese Burger         Rs. 140");
        System.out.println("303. French Fries           Rs. 90");
        System.out.println("304. Veg Sandwich          Rs. 110");
        System.out.println("305. Cheese Sandwich       Rs. 140");
        System.out.println("306. Margherita Pizza      Rs. 199");

        System.out.println("\n--------- DESSERTS ---------");
        System.out.println("401. Chocolate Brownie     Rs. 120");
        System.out.println("402. Chocolate Pastry       Rs. 90");
        System.out.println("403. Vanilla Ice Cream      Rs. 70");
        System.out.println("404. Chocolate Waffle     Rs. 160");
        System.out.println("405. Chocolate Donut        Rs. 80");

        System.out.println("\n==========================================");
        System.out.println("       THANK YOU FOR VISITING L'CAFFE");
        System.out.println("==========================================");
    }

    

    public static void main(String[] args) {
        System.out.println("Hello Caffe!");

//----------------------------------------------------------------
 String url="jdbc:mysql://localhost:3306/caffe";
 String user="root";
 String password="aryan123";

 Employee_caffe emp=new Employee_caffe();
Customer_caffe cust=new Customer_caffe();

//----------------------------------------------------------------
try {
    Connection Connection=DriverManager.getConnection(url, user, password);
    System.out.println("connected successfully");
    
    
} catch (Exception e) {
    System.out.println("failed to connect");
    e.printStackTrace();
}

//--------------------------------------------------------------------
while(true){
System.out.println("=====================================================================================");

System.out.println("WELCOME THE THE L'CAFFE!!!");
System.out.println("select options-->");
System.out.println("1->menu");
System.out.println("2->add employee");
System.out.println("3->Delete employee");
System.out.println("4->update employee");
System.out.println("5->employee List");
System.out.println("6->Find employee");
System.out.println("7->Add Customer");
System.out.println("8->update customer");
System.out.println("9-> Customer list ");
System.out.println("10->Total payments");
System.out.println("11->End");
System.out.println("=====================================================================================");


Scanner sc =new Scanner(System.in);
int command=sc.nextInt();

//-------------------------------------------------------------------

if(command==1){
    menu();
    
}
 else if(command==2){
    sc.nextLine();
    System.out.println("name");
    String name=sc.nextLine();
    System.out.println("age");
    int age=sc.nextInt();
    System.out.println("email");
    String email=sc.next();
   

    System.out.println("phone");
    String phone=sc.next();

    System.out.println("salary");
    double salary=sc.nextDouble();
    System.out.println("work");
    String work=sc.next();

    emp.addEmployee(name, age, email, phone, salary, work);    
}

 else if(command==3){
    sc.nextLine();
    System.out.println("name");
    String name=sc.nextLine();

  
    System.out.println("email");
    String email=sc.next();
    
    emp.deleteEmployee(name, email);

}

else if(command==4){
    sc.nextLine();
    System.out.println("name");
    String name=sc.nextLine();

    System.out.println("age");
    int age=sc.nextInt();
    System.out.println("email");
    String email=sc.next();

    System.out.println("phone");
    String phone=sc.next();

    System.out.println("salary");
    double salary=sc.nextDouble();
    System.out.println("work");
    String work=sc.next();

    emp.updateEmployee(name, age, email, phone, salary, work);    
}

else if(command==5){
   emp.listEmployee();   
}

else if(command==6){
   
    System.out.println("id");
    int id=sc.nextInt();
    emp.findEmployee(id);

   
}

else if(command==7){
    sc.nextLine();
    System.out.println("name");
        String name=sc.nextLine();

    System.out.println("age");
    int age=sc.nextInt();
    System.out.println("email");
     System.out.println("write x if not need");
    
    String email=sc.next();
    if("x".equals(email)){
        email="";
    }
   

    System.out.println("phone");
    String phone=sc.next();

    System.out.println("payement");
    double payement=sc.nextDouble();

    cust.addCustomer(name, age, email, phone, payement);    
}

else if(command==8){
    sc.nextLine();
    System.out.println("name");
    String name=sc.nextLine();
    
    System.out.println("age");
    int age=sc.nextInt();
    System.out.println("email");
    String email=sc.next();

    System.out.println("phone");
    String phone=sc.next();

    System.out.println("payement");
    double payement=sc.nextDouble();

    cust.updateCustomer(name, age, email, phone, payement);   
}

else if(command==9){
   cust.listCustomer();  
}
else if(command==10){
    cust.totalPayments();
}
else if(command==11){
    System.out.println("Ending of current session!!!");
    System.out.println("================================");
    System.out.println("================================");

   continue;
}
else{
    System.out.println("INVALID CHOICEE----");
     System.out.println("================================");
    System.out.println("================================");
    continue;
}


}

    }

   
}
