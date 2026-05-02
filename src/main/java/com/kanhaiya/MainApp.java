package com.kanhaiya;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getFactory().openSession();
        Transaction tx = session.beginTransaction();

        // Insert
        Student s = new Student("kanhaiya", "1234");
        session.persist(s);

        tx.commit();

        // Login check
        session.beginTransaction();

        Query<Student> q = session.createQuery(
                "from Student where username=:u and password=:p",
                Student.class);

        q.setParameter("u", "kanhaiya");
        q.setParameter("p", "1234");

        Student result = q.uniqueResult();

        if(result != null)
            System.out.println("Login Success");
        else
            System.out.println("Invalid");

        session.close();
    }
}