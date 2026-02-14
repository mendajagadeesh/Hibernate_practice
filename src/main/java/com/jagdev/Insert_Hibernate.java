package com.jagdev;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Insert_Hibernate {
    public static void main(String[] args) {
        Students s = new Students();
        s.setName("vivek");
        s.setId(566);
        s.setTech("Machine learning");
        Configuration config=new Configuration();
        config.configure("hibernate.cfg.xml");
        config.addAnnotatedClass(com.jagdev.Students.class);
        SessionFactory factory=config.buildSessionFactory();
        Session session=factory.openSession();
        Transaction transaction=session.beginTransaction();
        session.persist(s);//used for insertion of data
        transaction.commit();
        session.close();
        factory.close();
    }
}
