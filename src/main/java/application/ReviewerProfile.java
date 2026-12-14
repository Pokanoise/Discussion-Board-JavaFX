package application;

import java.util.*;

public class ReviewerProfile {
    private String reviewerName;
    private String experience;
    private List<String> reviews = new ArrayList<>();
    private List<String> feedback = new ArrayList<>();

    public ReviewerProfile(String reviewerName) {
        this.reviewerName = reviewerName;
    }

    public String getReviewerName() { return reviewerName; }

    public void setExperience(String experience) { this.experience = experience; }

    public String getExperience() { return experience; }

    public void addReview(String review) { reviews.add(review); }
    public List<String> getReviews() { return reviews; }

    public void addFeedback(String fb) { feedback.add(fb); }
    public List<String> getStudentFeedback() { return feedback; }

    public String getProfileSummary() {
        return reviewerName + ", " + experience + ", Reviews: " + reviews.toString();
    }

    public void editProfileAsOtherUser(String user) {
        if (!user.equals(reviewerName)) throw new SecurityException("Only owner can edit.");
    }
}
