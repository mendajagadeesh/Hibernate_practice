package com.jagdev;
import java.sql.*;
import java.util.*;
public class Callable_statement {
    public static void main(String[] args){

        try{
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter marks:");
            String marks=sc.next();
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","root");
            CallableStatement cst=con.prepareCall("{call procedure1(?)}");
            cst.setString(1,marks);
           ResultSet rs=cst.executeQuery();
           if(rs.next()){
               System.out.println("Your name is :"+rs.getString(1));
           }
           else{
               System.out.println("No such student");
           }

        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
