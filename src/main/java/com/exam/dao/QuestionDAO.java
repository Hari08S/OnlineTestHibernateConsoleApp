package com.exam.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.exam.bean.Question;
import com.exam.util.HibernateUtil;

public class QuestionDAO {

    public boolean insertQuestion(Question q) {

        Session session = HibernateUtil.getFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(q);

        tx.commit();
        session.close();

        return true;
    }

    public Question findQuestion(String id) {

        Session session = HibernateUtil.getFactory().openSession();
        Question q = session.get(Question.class, id);
        session.close();

        return q;
    }

    public List<Question> viewAllQuestions() {

        Session session = HibernateUtil.getFactory().openSession();

        List<Question> list =
                session.createQuery("from Question", Question.class).list();

        session.close();
        return list;
    }

    public boolean deleteQuestion(String id) {

        Session session = HibernateUtil.getFactory().openSession();
        Transaction tx = session.beginTransaction();

        Question q = session.get(Question.class, id);

        if (q != null) {
            session.delete(q);
        }

        tx.commit();
        session.close();

        return true;
    }

    public List<Question> findQuestionsBySubjectAndDifficulty(String subject, String difficulty) {

        Session session = HibernateUtil.getFactory().openSession();

        List<Question> list = session.createQuery(
                "from Question where subject=:sub and difficulty=:diff and status='ACTIVE'",
                Question.class)
                .setParameter("sub", subject)
                .setParameter("diff", difficulty)
                .list();

        session.close();
        return list;
    }
}