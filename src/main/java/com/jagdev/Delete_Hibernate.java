package com.jagdev;

import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.Session;
public class Delete_Hibernate {
    public static void main(String[] args){
        SessionFactory factory=new Configuration().addAnnotatedClass(com.jagdev.Students.class).configure().buildSessionFactory();
        Session session=factory.openSession();
        Transaction transaction=session.beginTransaction();
        Students s=session.find(com.jagdev.Students.class,0);
        session.remove(s);//pass the parameter as obj
        //it is used to delete the data from the database
        transaction.commit();
        session.close();
        factory.close();

    }
}
