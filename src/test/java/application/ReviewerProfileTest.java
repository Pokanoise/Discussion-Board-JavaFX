package application;

import org.junit.jupiter.api.*;

import databasePart1.DatabaseHelper;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class ReviewerProfileTest {

    @Test
    void testReviewerProfileCreation() {
        ReviewerProfile profile = new ReviewerProfile("John Doe");
        assertEquals("John Doe", profile.getReviewerName());
    }

    @Test
    void testReviewerProfileExperienceUpdate() {
        ReviewerProfile profile = new ReviewerProfile("Jane");
        profile.setExperience("3 years in Java");
        assertEquals("3 years in Java", profile.getExperience());
    }

    @Test
    void testReviewerProfileAddReview() {
        ReviewerProfile profile = new ReviewerProfile("Jane");
        profile.addReview("Great answer to Q1");
        assertTrue(profile.getReviews().contains("Great answer to Q1"));
    }

    @Test
    void testReviewerProfileAddFeedback() {
        ReviewerProfile profile = new ReviewerProfile("Jane");
        profile.addFeedback("Very helpful review!");
        assertTrue(profile.getStudentFeedback().contains("Very helpful review!"));
    }

    @Test
    void testReviewerProfileFetchReviews() {
        ReviewerProfile profile = new ReviewerProfile("Jane");
        profile.addReview("Review 1");
        profile.addReview("Review 2");
        assertEquals(2, profile.getReviews().size());
    }

    @Test
    void testReviewerProfileFetchFeedback() {
        ReviewerProfile profile = new ReviewerProfile("Jane");
        profile.addFeedback("FB 1");
        profile.addFeedback("FB 2");
        assertEquals(2, profile.getStudentFeedback().size());
    }

    @Test
    void testReviewerProfilePersistence() {
        ReviewerProfile profile = new ReviewerProfile("Jane");
        profile.setExperience("Experienced");
        DatabaseHelper.saveReviewerProfile(profile);
        ReviewerProfile loaded = DatabaseHelper.loadReviewerProfile("Jane");
        assertEquals("Experienced", loaded.getExperience());
    }

    @Test
    void testOnlyReviewerEditsOwnProfile() {
        ReviewerProfile profile = new ReviewerProfile("Jane");
        Exception ex = assertThrows(SecurityException.class, () -> {
            profile.editProfileAsOtherUser("NotJane");
        });
        assertNotNull(ex);
    }

    @Test
    void testReviewerProfileDisplayCorrectness() {
        ReviewerProfile profile = new ReviewerProfile("Jane");
        profile.setExperience("4 years");
        profile.addReview("Good Q2 explanation");
        String summary = profile.getProfileSummary();
        assertTrue(summary.contains("Jane"));
        assertTrue(summary.contains("4 years"));
        assertTrue(summary.contains("Good Q2 explanation"));
    }
}
