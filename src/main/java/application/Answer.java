package application;

/**
 * This is the answer class for the answers in the discussion board
 */
public class Answer {
    private String answerText;

    public Answer(String answerText) {
        this.answerText = answerText;
    }

    public String getAnswerText() {
        return answerText;
    }

    public void setAnswerText(String answerText) {
        this.answerText = answerText;
    }

    @Override
    public String toString() {
        return answerText;
    }
}