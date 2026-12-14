package application;

public class StaffMessage {
    
    private String sender;
    private String message;
    private String timestamp;

    public StaffMessage(String sender, String message, String timestamp) {
        this.sender = sender;
        this.message = message;
        this.timestamp = timestamp;
    }

    public String getSender() { return sender; }
    public String getMessage() { return message; }
    public String getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return sender + ": " + message + " (" + timestamp + ")";
    }
}