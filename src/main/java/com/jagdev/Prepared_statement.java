package com.jagdev;
import java.sql.*;
import java.util.*;
public class Prepared_statement {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter name:");
        String name=sc.next();
        String driver="com.mysql.cj.jdbc.Driver";
        String url="jdbc:mysql://localhost:3306/test";
        String username="root";
        String password="root";
        try {
            Class.forName(driver);
            Connection con = DriverManager.getConnection(url, username, password);
            String sql="Select marks from students where name=?";

            PreparedStatement st=con.prepareStatement(sql);
           st.setString(1,name);
           ResultSet rs=st.executeQuery();
           if(rs.next()){
               System.out.println(rs.getString("marks"));
           }
           else{
               System.out.println("No such student");
           }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }

    }
}
