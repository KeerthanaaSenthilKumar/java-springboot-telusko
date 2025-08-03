package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.List;

public class Main {
    public static void main(String[] args) {

//        Laptop l1 = new Laptop();
//        l1.setLid(4);
//        l1.setBrand("Asus");
//        l1.setModel("strix");
//        l1.setRam(32);

        SessionFactory sf = new Configuration().
                addAnnotatedClass(Laptop.class).
                configure().
                buildSessionFactory();

        Session session = sf.openSession();

        Laptop l1 = session.get(Laptop.class,2);
        System.out.println(l1);

        Session session1 = sf.openSession();
        Laptop l2 = session1.get(Laptop.class,2);
        System.out.println(l2);

        session.close();
        session1.close();
        sf.close();

    }
}