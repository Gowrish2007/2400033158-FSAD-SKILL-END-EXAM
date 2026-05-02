package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

     
        Ticket t = new Ticket("Gowrish", new Date(), "close");
        session.save(t);

        tx.commit();
        session.close();


        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Transaction tx2 = session2.beginTransaction();

        String hql = "update Ticket set name=?1, status=?2 where id=?3";
        Query query = session2.createQuery(hql);

        query.setParameter(1, "Naveen");
        query.setParameter(2, "open");
        query.setParameter(3, 1); 

        int result = query.executeUpdate();
        System.out.println("Rows Updated: " + result);

        tx2.commit();
        session2.close();
    }
}