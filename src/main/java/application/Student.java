package application;

import databasePart1.DatabaseHelper;

public class Student extends User {
    public Student(String userName) {
        super(userName);
    }

    public boolean submitQuestion(String questionText) {
        try {
            Question question = new Question(questionText, "");
            DatabaseHelper.addQuestion(question); // Now DatabaseHelper is resolved!
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
