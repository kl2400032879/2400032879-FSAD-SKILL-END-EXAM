package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // INSERT
        Delivery d1 = new Delivery("Order1", new Date(), "Delivered");
        Delivery d2 = new Delivery("Order2", new Date(), "Pending");

        session.save(d1);
        session.save(d2);

        System.out.println("Inserted Records");

        // DELETE using HQL positional parameter
        Query query = session.createQuery("delete from Delivery where id = ?1");
        query.setParameter(1, 1);

        int result = query.executeUpdate();
        System.out.println("Deleted: " + result);

        tx.commit();
        session.close();
    }
}