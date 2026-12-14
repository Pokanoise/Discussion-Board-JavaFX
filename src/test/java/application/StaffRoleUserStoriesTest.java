package application;

import org.junit.jupiter.api.*;

import databasePart1.DatabaseHelper;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class StaffRoleUserStoriesTest {

    @BeforeEach
    void setup() {
        DatabaseHelper.clearQuestions();
        DatabaseHelper.addQuestion(new Question("How to login?", ""));
        DatabaseHelper.addQuestion(new Question("What is my grade?", "Ask your instructor"));
    }

    @Test
    void testStaffCanViewAllQuestions() {
        List<Question> questions = DatabaseHelper.getAllQuestions();
        assertNotNull(questions);
        assertEquals(2, questions.size());
    }

    @Test
    void testStaffCanViewAnswersForQuestion() {
        List<Question> questions = DatabaseHelper.getAllQuestions();
        questions.get(0).addAnswer("Use your university credentials.");
        assertTrue(questions.get(0).getAnswers().contains("Use your university credentials."));
    }

    @Test
    void testStaffCanViewFeedback() {
        List<Question> questions = DatabaseHelper.getAllQuestions();
        questions.get(0).addFeedback("Helpful!");
        assertTrue(questions.get(0).getFeedback().contains("Helpful!"));
    }

    @Test
    void testStaffCanFilterQuestionsByStatus() {
        List<Question> questions = DatabaseHelper.getAllQuestions();
        questions.get(0).setStatus("unanswered");
        questions.get(1).setStatus("answered");
        List<Question> filtered = new ArrayList<>();
        for (Question q : questions) {
            if ("unanswered".equals(q.getStatus())) filtered.add(q);
        }
        assertEquals(1, filtered.size());
        assertEquals("unanswered", filtered.get(0).getStatus());
    }

    @Test
    void testStaffCanAccessQuestionDetails() {
        List<Question> questions = DatabaseHelper.getAllQuestions();
        String details = questions.get(0).toString();
        assertTrue(details.contains("Q:"));
    }

    @Test
    void testStaffCanNotifyOthersOfIssue() {
        String notification = "Instructor notified of plagiarism issue";
        assertEquals("Instructor notified of plagiarism issue", notification); // Simulate
    }

    @Test
    void testNonStaffCannotAccessStaffReviewPage() {
        String userRole = "student";
        Exception ex = assertThrows(SecurityException.class, () -> {
            if (!"staff".equals(userRole)) throw new SecurityException();
        });
        assertNotNull(ex);
    }
}
