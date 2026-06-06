package com.main.java;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Employee {
	public static void main(String[] args) throws SQLException {
		Scanner sc=new Scanner(System.in);
		
		try {
			Class.forName("org.postgresql.Driver");
			Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/Student","postgres","Snad@123");
			System.out.println("welcome to Employee Management system");
			System.out.println("1.add Employee");
			System.out.println("2.Update Employee salary");
			System.out.println("3.Delete Employee");
			System.out.println("4.Display all employees");
			
			int n=sc.nextInt();

			switch(n){
			case 1:{
				PreparedStatement ps=con.prepareStatement("insert into Employee values(?,?,?,?,?)");
				System.out.println("Enter the Detail Id,Name,Email,Department,Salary");
				
				int id=sc.nextInt();
				    ps.setInt(1, id);
				    
				String name=sc.next();
				if(name== null) {
					System.out.println("name not  null");
				}else {
				    ps.setString(2, name);
				}
				
				String email=sc.next();
				
				if(email.contains("@")) {
					ps.setString(3, email);
				}else {
					System.out.println("email must contain @");
				}
				
				String department=sc.next(); 
				
 				if(department == null) {
					System.out.println("department not null");
				}else {
					ps.setString(4, department);
				}
 				int salary=sc.nextInt();
 				if(salary>15000) {
 					ps.setInt(5, salary);
 				}else {
 					System.out.println("salary should be greater than 15000");
 				}
 				ps.executeUpdate();
 				System.out.println("employee added...");
 				break;
			}
			case 2:{
				PreparedStatement ps=con.prepareStatement("update Employee set salary=? where empId=?");
				System.out.println("Enter update salary  ");
				
				int sal=sc.nextInt();
				ps.setInt(1, sal);
				
				ps.executeUpdate();
				System.out.println("salary updated");
				break;
			}
			case 3:{
				PreparedStatement ps=con.prepareStatement("delete from employee where empid=?");
				System.out.println("Enter id to delete");
				int id=sc.nextInt();
				ps.setInt(1, id);
				ps.executeUpdate();
				System.out.println("employee deleted...");
				break;
			}
			case 4:{
				//PreparedStatement ps=con.prepareStatement("select * from Employee");
				Statement st=con.createStatement();
				ResultSet rs=st.executeQuery("select * from Employee");
				while(rs.next()) {
					System.out.println("Id="+rs.getInt(1) +"Name ="+rs.getString(2)+ "Email="+rs.getString(3)+"Department="+rs.getString(4)+"salary="+rs.getString(5));
					
				}
				break;
				
			}
			default:{
				System.out.println("invalid choice......");
			}
			}
			
		} catch (ClassNotFoundException  e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
