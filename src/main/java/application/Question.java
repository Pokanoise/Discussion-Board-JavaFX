package application;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a question in the discussion board
 */
public class Question {
    private String questionText;
    private List<String> answers;
    private List<String> feedback;
    private String status; // e.g. "answered" or "unanswered"

    // Constructor for just a question (unanswered)
    public Question(String questionText) {
        this.questionText = questionText;
        this.answers = new ArrayList<>();
        this.feedback = new ArrayList<>();
        this.status = "unanswered";
    }

    // Constructor for question and status
    public Question(String questionText, String status) {
        this.questionText = questionText;
        this.answers = new ArrayList<>();
        this.feedback = new ArrayList<>();
        this.status = status;
    }

    // Add an answer
    public void addAnswer(String answer) {
        if (answer != null && !answer.trim().isEmpty()) {
            this.answers.add(answer);
            this.status = "answered";
        }
    }

    // Add feedback
    public void addFeedback(String fb) {
        if (fb != null && !fb.trim().isEmpty()) {
            this.feedback.add(fb);
        }
    }

    // Get all answers
    public List<String> getAnswers() {
        return answers;
    }

    // Get all feedback
    public List<String> getFeedback() {
        return feedback;
    }

    public String getQuestionText() {
        return questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    // You may keep this for backward compatibility, but it's better to use addAnswer/getAnswers
    @Deprecated
    public String getAnswer() {
        return answers.isEmpty() ? "" : answers.get(0);
    }

    @Deprecated
    public void setAnswer(String answer) {
        answers.clear();
        if (answer != null && !answer.trim().isEmpty()) {
            answers.add(answer);
            this.status = "answered";
        } else {
            this.status = "unanswered";
        }
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        String ans = answers.isEmpty() ? "(No answer yet)" : String.join("; ", answers);
        return "Q: " + questionText + "\nA: " + ans;
    }
}
