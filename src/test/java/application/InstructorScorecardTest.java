package application;

import org.junit.jupiter.api.*;

import databasePart1.DatabaseHelper;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

class InstructorScorecardTest {

    // 17. Instructor can create reviewer scorecard
    @Test
    void testInstructorCreatesScorecard() {
        ReviewerScorecard scorecard = new ReviewerScorecard();
        assertNotNull(scorecard.getAllParameters());
    }

    // 18. Instructor can update scorecard parameters
    @Test
    void testInstructorUpdatesScorecardParameters() {
        ReviewerScorecard scorecard = new ReviewerScorecard();
        scorecard.setParameter("clarity", 4);
        assertEquals(4, scorecard.getParameter("clarity"));
    }

    // 19. Scorecard parameters have correct default values
    @Test
    void testScorecardDefaultParameters() {
        ReviewerScorecard scorecard = new ReviewerScorecard();
        assertTrue(scorecard.getAllParameters().containsKey("review_quality"));
    }


    // 20. Scorecard updates reflected in reviewer listings (mock)
    @Test
    void testScorecardAffectsReviewerListings() {
        ReviewerScorecard scorecard = new ReviewerScorecard();
        scorecard.setParameter("feedback_helpfulness", 5);
        List<Reviewer> reviewers = ReviewerManager.getReviewersSortedByScore(scorecard);
        assertNotNull(reviewers);
    }

    // 21. Only instructor can modify scorecard
    @Test
    void testOnlyInstructorCanModifyScorecard() {
        ReviewerScorecard scorecard = new ReviewerScorecard();
        assertThrows(SecurityException.class, () -> {
            scorecard.setParameterAsOtherUser("nonInstructor", "clarity", 3);
        });
    }

    // 22. Scorecard changes persist in database (mock)
    @Test
    void testScorecardPersistence() {
        ReviewerScorecard scorecard = new ReviewerScorecard();
        scorecard.setParameter("clarity", 5);
        DatabaseHelper.saveScorecard(scorecard);
        ReviewerScorecard loaded = DatabaseHelper.loadScorecard();
        assertEquals(5, loaded.getParameter("clarity"));
    }
}
