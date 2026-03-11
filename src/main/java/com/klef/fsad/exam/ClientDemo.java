package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.List;

public class ClientDemo {
    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Booking.class)
                .buildSessionFactory();

        // ---------------- INSERT ----------------
        Session session1 = factory.openSession();
        Transaction tx1 = session1.beginTransaction();

        session1.save(new Booking("Rahul","2026-03-10","Confirmed"));
        session1.save(new Booking("Anita","2026-03-11","Pending"));

        tx1.commit();
        session1.close();

        // ---------------- UPDATE ----------------
        Session session2 = factory.openSession();
        Transaction tx2 = session2.beginTransaction();

        Booking b1 = session2.get(Booking.class, 1);
        if(b1 != null) {
            b1.setStatus("Completed");
            session2.update(b1);
        }

        tx2.commit();
        session2.close();

        // ---------------- DELETE ----------------
        Session session3 = factory.openSession();
        Transaction tx3 = session3.beginTransaction();

        Booking b2 = session3.get(Booking.class, 2);
        if(b2 != null) {
            session3.delete(b2);
        }

        tx3.commit();
        session3.close();

        // ---------------- SELECT ----------------
        Session session4 = factory.openSession();

        List<Booking> bookings = session4
                .createQuery("from Booking", Booking.class)
                .list();

        for(Booking b : bookings) {
            System.out.println(b);
        }

        session4.close();
        factory.close();
    }
}