package application;

public class Announcement {
    private String message;
    private String postedBy;

    public Announcement(String postedBy, String message) {
        this.postedBy = postedBy;
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public String getPostedBy() {
        return postedBy;
    }

    @Override
    public String toString() {
        return postedBy + ": " + message;
    }
}
