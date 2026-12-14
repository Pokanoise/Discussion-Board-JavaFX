package application;

import org.junit.jupiter.api.*;

import databasePart1.DatabaseHelper;

import static org.junit.jupiter.api.Assertions.*;

class RegressionAndIntegrationTest {

    // 27. Old user flows not broken by new features
    @Test
    void testRegressionStudentQuestionSubmission() {
        Student student = new Student("studX");
        boolean submitted = student.submitQuestion("Test Q?");
        assertTrue(submitted);
    }

    // 28. Questions/answers created before update still display
    @Test
    void testLegacyQuestionsDisplay() {
        Question oldQuestion = new Question("Legacy Q");
        oldQuestion.addAnswer("Legacy answer");
        assertTrue(oldQuestion.getAnswers().contains("Legacy answer"));
    }

    // 29. Navigation from homepage to new features works (mock)
    @Test
    void testNavigationToNewFeaturePages() {
        HomePage page = new HomePage(new User("staff1", "staff"));
        assertDoesNotThrow(() -> page.openStaffReviewPage());
    }

    // 30. DatabaseHelper handles new entities correctly (mock)
    @Test
    void testDatabaseHelperNewEntities() {
        ReviewerProfile profile = new ReviewerProfile("testRev");
        DatabaseHelper.saveReviewerProfile(profile);
        ReviewerProfile loaded = DatabaseHelper.loadReviewerProfile("testRev");
        assertNotNull(loaded);
    }
}
