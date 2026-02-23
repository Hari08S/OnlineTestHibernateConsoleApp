package com.exam.service;

import java.util.*;

import com.exam.bean.Question;
import com.exam.bean.TestPaper;
import com.exam.dao.QuestionDAO;
import com.exam.dao.TestPaperDAO;

public class ExamService {

    private QuestionDAO qdao = new QuestionDAO();
    private TestPaperDAO pdao = new TestPaperDAO();

    public boolean addNewQuestion(Question q) throws Exception {

        if (qdao.findQuestion(q.getQuestionID()) != null) {
            throw new Exception("Question Already Exists!");
        }

        q.setStatus("ACTIVE");
        return qdao.insertQuestion(q);
    }

    public boolean removeQuestion(String qid) {
        return qdao.deleteQuestion(qid);
    }

    public boolean createTestPaper(String title, String subject,
                                   double marks, String mix) throws Exception {

        Map<String, Double> req = new HashMap<>();

        for (String part : mix.split(",")) {
            String[] kv = part.split("=");
            req.put(kv[0], Double.parseDouble(kv[1]));
        }

        List<String> selected = new ArrayList<>();
        double total = 0;

        for (String d : req.keySet()) {

            double need = req.get(d);
            double got = 0;

            List<Question> pool =
                    qdao.findQuestionsBySubjectAndDifficulty(subject, d);

            if (pool.isEmpty()) {
                throw new Exception("Question Pool Not Enough!");
            }

            for (Question q : pool) {
                selected.add(q.getQuestionID());
                got += q.getMarks();

                if (got >= need)
                    break;
            }

            total += got;
        }

        TestPaper p = new TestPaper();
        p.setPaperID(pdao.generatePaperID());
        p.setPaperTitle(title);
        p.setSubject(subject);
        p.setTotalMarks(total);
        p.setQuestionIdList(String.join(",", selected));
        p.setStatus("DRAFT");

        return pdao.recordTestPaper(p);
    }
}