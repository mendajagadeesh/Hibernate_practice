package com.jagdev;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
public class Update_Hibernate {
    public static void main(String[] args){
        Students s = new Students();
        s.setName("viajy");
        s.setId(563);
        s.setTech("Game developer");

        SessionFactory factory=new Configuration()
                .addAnnotatedClass(com.jagdev.Students.class)
                .configure().
                buildSessionFactory();
        Session session =factory.openSession();
        Transaction transaction=session.beginTransaction();
         session.merge(s);//it is used to update the data in the database
        // if it is present otherwise it insert the data in to the database
        transaction.commit();
        session.close();
        factory.close();


    }
}
