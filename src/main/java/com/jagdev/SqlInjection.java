package com.jagdev;
import java.sql.*;
import java.sql.DriverManager;
import java.util.Scanner;
public class SqlInjection {
    public static void main(String[] args) {
        String driver="com.mysql.cj.jdbc.Driver";
        String url="jdbc:mysql://localhost:3306/test";
        String username="root";
        String password="root";
        try {
            Scanner sc=new Scanner(System.in);
            Connection con = DriverManager.getConnection(url, username, password);
            Statement stmt = con.createStatement();
            //System.out.println("Enter id");
            //int id=sc.nextInt();
            System.out.println("Enter name");
            String name=sc.next();
            //System.out.println("Enter marks");
            //String marks=sc.next();
            //String sql="insert into students values("+id+",'"+name+"','"+marks+"')";
            //stmt.executeUpdate(sql);
            String sql="SELECT marks FROM students WHERE name='"+name+"'";

            ResultSet rs=stmt.executeQuery(sql);
            if (rs.next()) {
                System.out.println(rs.getString("marks"));
            }
            else{
                System.out.println("Invalid credentials");
            }
        }
        catch (SQLException ex) {
            System.err.println("SQLException caught: " + ex.getMessage());
        }
    }
}
