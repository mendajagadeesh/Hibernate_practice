package com.jagdev;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.SessionFactory;

public class Fetch_Hibernate {
    public static void main(String[] args){
        SessionFactory factory=new Configuration()
                .addAnnotatedClass(com.jagdev.Students.class)
                .configure()
                .buildSessionFactory();

        Session session=factory.openSession();
        Students s=session.get(Students.class,563);//one method to get the data from database
       // Students s=session.find(Students.class,563);//second method to retrieve data from database

        System.out.println(s);
        session.close();
    }
}