package application;

import databasePart1.DatabaseHelper;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.util.List;

/**
 * Displays a list of all questions and their answers for staff to review.
 * Includes a working flag button that updates the FLAGGED column.
 */
public class StaffFlagQuestions {

    private final DatabaseHelper databaseHelper;
    private final ListView<String> questionList;

    /**
     * Constructor for StaffFlagQuestions.
     *
     * @param databaseHelper The database helper instance for DB operations.
     */
    public StaffFlagQuestions(DatabaseHelper databaseHelper) {
        this.databaseHelper = databaseHelper;
        this.questionList = new ListView<>();
    }

    /**
     * Displays the staff interface to view and flag submitted questions.
     *
     * @param primaryStage The main JavaFX stage to display the scene.
     */
    public void show(Stage primaryStage) {
        Label title = new Label("All Submitted Questions and Answers");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Button flagButton = new Button("Flag Selected Question");
        flagButton.setDisable(true); // Enable only when something is selected

        // Enable the flag button when a question is selected
        questionList.setOnMouseClicked(e -> {
            if (questionList.getSelectionModel().getSelectedItem() != null) {
                flagButton.setDisable(false);
            }
        });

        // Flag logic
        flagButton.setOnAction(e -> {
            String selected = questionList.getSelectionModel().getSelectedItem();
            if (selected != null) {
                String questionText = extractQuestionText(selected);

                try {
                    databaseHelper.flagQuestion(questionText);
                    showAlert("Flagged", "Question has been flagged.");
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    showAlert("Error", "Could not flag question.");
                }
            }
        });

        Button backButton = new Button("Return to Staff Home");
        backButton.setOnAction(e -> new StaffHomePage(databaseHelper).show(primaryStage));

        VBox layout = new VBox(10);
        layout.setStyle("-fx-padding: 20; -fx-alignment: center;");
        layout.getChildren().addAll(title, questionList, flagButton, backButton);

        loadQuestions();

        primaryStage.setScene(new Scene(layout, 800, 400));
        primaryStage.setTitle("Staff - View Questions");
        primaryStage.show();
    }

    /**
     * Loads all questions with answers from the database into the ListView.
     */
    private void loadQuestions() {
        try {
            List<String> questions = databaseHelper.getAllQuestionsWithAnswers(); // must return List<String>
            questionList.getItems().setAll(questions);
        } catch (SQLException ex) {
            ex.printStackTrace();
            questionList.getItems().add("Error loading questions from database.");
        }
    }

    /**
     * Extracts the question text from a formatted ListView item string.
     * Removes answer text and username tag for accurate DB lookup.
     *
     * @param fullText The full display string from the ListView.
     * @return The cleaned question text.
     */
    private String extractQuestionText(String fullText) {
        String cleaned = fullText;

        if (cleaned.startsWith("Q: ")) {
            cleaned = cleaned.substring(3);
        }

        if (cleaned.contains("\nA:")) {
            cleaned = cleaned.substring(0, cleaned.indexOf("\nA:"));
        }

        // Remove " (by username)" if present
        if (cleaned.contains(" (by ")) {
            cleaned = cleaned.substring(0, cleaned.indexOf(" (by "));
        }

        return cleaned.trim();
    }

    /**
     * Displays a basic alert dialog with the given title and message.
     *
     * @param title The title of the alert window.
     * @param msg   The content message of the alert.
     */
    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}