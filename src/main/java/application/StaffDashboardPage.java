package application;

import databasePart1.DatabaseHelper;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.sql.SQLException;
import java.util.List;
import javafx.geometry.Insets;

public class StaffDashboardPage {

    private ListView<String> bannedListView = new ListView<>();
    private ListView<StaffMessage> staffChatView = new ListView<>();
    private ListView<String> feedbackListView = new ListView<>();
    private ListView<String> flaggedContentView = new ListView<>();

    private final DatabaseHelper databaseHelper;

    public StaffDashboardPage(DatabaseHelper databaseHelper) {
        this.databaseHelper = databaseHelper;
    }

    public void show(Stage primaryStage) {
        primaryStage.setTitle("Staff Dashboard");

        // ===== LEFT PANEL: Banned Users =====
        Button unbanButton = new Button("Unban Selected");
        unbanButton.setOnAction(e -> unbanUser());

        VBox bannedBox = new VBox(10, new Label("\ud83d\udd12 Banned Users"), bannedListView, unbanButton);
        bannedBox.setPadding(new Insets(10));
        bannedBox.setPrefWidth(250);

        // ===== RIGHT PANEL: Staff Chat =====
        TextField staffMessageInput = new TextField();
        Button sendStaffMessage = new Button("Send");
        sendStaffMessage.setOnAction(e -> {
            sendMessage(staffMessageInput.getText());
            staffMessageInput.clear();
        });

        HBox staffInputBox = new HBox(5, staffMessageInput, sendStaffMessage);
        VBox staffChatBox = new VBox(10, new Label("\ud83d\udd23 Staff Chat"), staffChatView, staffInputBox);
        staffChatBox.setPadding(new Insets(10));
        staffChatBox.setPrefWidth(400);

        staffChatView.setCellFactory(lv -> new ListCell<StaffMessage>() {
            @Override
            protected void updateItem(StaffMessage item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    Label senderLabel = new Label(item.getSender() + ":");
                    senderLabel.setStyle("-fx-font-weight: bold;");

                    Label messageLabel = new Label(item.getMessage());
                    messageLabel.setWrapText(true);

                    Label timestampLabel = new Label(item.getTimestamp());
                    timestampLabel.setStyle("-fx-font-size: 10px; -fx-text-fill: gray;");

                    Region spacer = new Region();
                    HBox.setHgrow(spacer, Priority.ALWAYS);

                    HBox layout = new HBox(5, senderLabel, messageLabel, spacer, timestampLabel);
                    layout.setPadding(new Insets(5));
                    setGraphic(layout);
                }
            }
        });

        // ===== CENTER: Feedback + Flags =====
        ComboBox<String> feedbackFilter = new ComboBox<>();
        feedbackFilter.getItems().addAll("All", "Bug Report", "UI Suggestion", "Content Issue");
        feedbackFilter.setValue("All");
        feedbackFilter.setOnAction(e -> filterFeedback(feedbackFilter.getValue()));

        VBox feedbackBox = new VBox(10, new Label("\ud83d\udcdd Feedback Panel"), feedbackFilter, feedbackListView);
        feedbackBox.setPadding(new Insets(10));

        VBox flaggedBox = new VBox(10, new Label("\ud83d\udea9 Flagged Content"), flaggedContentView);
        flaggedBox.setPadding(new Insets(10));

        VBox centerBox = new VBox(20, feedbackBox, flaggedBox);
        centerBox.setPadding(new Insets(10));
        centerBox.setPrefWidth(400);

        // ===== MAIN LAYOUT =====
        HBox topRow = new HBox(20, bannedBox, staffChatBox, centerBox);
        BorderPane mainLayout = new BorderPane();
        mainLayout.setTop(new Label("Welcome, Staff Member!"));
        mainLayout.setCenter(topRow);

        Scene scene = new Scene(mainLayout, 1100, 700);
        primaryStage.setScene(scene);
        primaryStage.show();

        loadDataIntoUI();
    }

    private void loadDataIntoUI() {
        try {
            databaseHelper.connectToDatabase();

            // Seed the test data first
            seedTestDataIfEmpty();

            // Load the data into the UI lists after seeding
            reloadLists();

        } catch (SQLException e) {
            e.printStackTrace();
            showErrorDialog("Database Error", "Failed to load data from the database.");
        }
    }

    private void reloadLists() throws SQLException {
        bannedListView.getItems().setAll(databaseHelper.getBannedUsers());
        staffChatView.getItems().setAll(databaseHelper.getStaffMessages());
        feedbackListView.getItems().setAll(databaseHelper.getFeedbackByCategory("All"));
        flaggedContentView.getItems().setAll(databaseHelper.getFlaggedContent());
    }

    private void unbanUser() {
        String selectedUser = bannedListView.getSelectionModel().getSelectedItem();
        if (selectedUser != null) {
            try {
                databaseHelper.unbanUser(selectedUser);
                bannedListView.getItems().remove(selectedUser);
            } catch (SQLException e) {
                e.printStackTrace();
                showErrorDialog("Database Error", "Unable to unban the user.");
            }
        }
    }

    private void sendMessage(String message) {
        if (!message.isEmpty()) {
            try {
            	String name = "Staff";
                String timestamp = java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
                databaseHelper.sendStaffMessage(name, message);
                staffChatView.getItems().add(new StaffMessage(name, message, timestamp));
            } catch (SQLException e) {
                e.printStackTrace();
                showErrorDialog("Database Error", "Failed to send the message.");
            }
        }
    }

    private void filterFeedback(String category) {
        try {
            List<String> filteredFeedback = databaseHelper.getFeedbackByCategory(category);
            feedbackListView.getItems().clear();
            feedbackListView.getItems().addAll(filteredFeedback);
        } catch (SQLException e) {
            e.printStackTrace();
            showErrorDialog("Database Error", "Failed to filter feedback.");
        }
    }

    private void showErrorDialog(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void seedTestDataIfEmpty() {
        try {
            //if (databaseHelper.getFeedbackByCategory("All").isEmpty()) {
                databaseHelper.submitFeedback("Test Student", "Bug Report", "The submit button crashes the app.");
                databaseHelper.submitFeedback("Test Reviewer", "UI Suggestion", "Can we get dark mode?");
                databaseHelper.submitFeedback("Test Reviewer", "Content Issue", "Question 3 in HW2 is missing requirements.");
                databaseHelper.submitFeedback("Test Student", "Bug Report", "Page doesn’t load after login.");
                databaseHelper.submitFeedback("Test Reviewer", "UI Suggestion", "Make the text editor resizable!");
            //}

            //if (databaseHelper.getFlaggedContent().isEmpty()) {
                databaseHelper.flagContent("Test Staff", "Inappropriate answer in QID-203", "Reported multiple times.");
                databaseHelper.flagContent("Test Instructor", "Spam detected in user post ID-487", "Repeated copy-paste answers.");
                databaseHelper.flagContent("Test Staff", "Plagiarized answer in HW1", "Matches external source.");
            //}

            //if (databaseHelper.getBannedUsers().isEmpty()) {
                // Only ban existing users
                databaseHelper.banUser("Student1");
                databaseHelper.banUser("Reviewer1");
            //}

        } catch (SQLException e) {
          //  e.printStackTrace();
         //   showErrorDialog("Test Data Error", "Failed to seed test data.");
     //   }
    }
}
}
