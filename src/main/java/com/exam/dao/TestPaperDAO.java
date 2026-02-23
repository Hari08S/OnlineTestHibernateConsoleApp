package com.exam.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.exam.bean.TestPaper;
import com.exam.util.HibernateUtil;

public class TestPaperDAO {

    public boolean recordTestPaper(TestPaper p) {

        Session session = HibernateUtil.getFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(p);

        tx.commit();
        session.close();

        return true;
    }

    public TestPaper findPaperByID(int id) {

        Session session = HibernateUtil.getFactory().openSession();
        TestPaper p = session.get(TestPaper.class, id);
        session.close();

        return p;
    }

    public int generatePaperID() {
        return (int) (Math.random() * 100000 + 810000);
    }
}