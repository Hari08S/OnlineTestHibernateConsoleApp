package com.exam.app;

import com.exam.bean.Question;
import com.exam.service.ExamService;

public class ExamMain {

    public static void main(String[] args) {

        ExamService service = new ExamService();

        System.out.println("--- Online Exam Question Bank Console ---");
        try {
            // Add new questions with NEW IDs
            Question q1 = new Question();
            q1.setQuestionID("QST4006");
            q1.setSubject("DBMS");
            q1.setTopic("Basics");
            q1.setDifficulty("EASY");
            q1.setMarks(5);
            service.addNewQuestion(q1);
            System.out.println("Questions Inserted Successfully!");
            // Create paper
            boolean paper = service.createTestPaper(
                    "DBMS Practice Test",
                    "DBMS",
                    10,
                    "EASY=5,MEDIUM=8"
            );
            System.out.println(paper ? "TEST PAPER CREATED!" : "FAILED");
        } catch (Exception e) {
            System.out.println("System Error: " + e.getMessage());
        }
    }
}