package application;

import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.*;

public class ReviewerProfilePage extends Application {

    private TextField nameField;
    private TextArea experienceField, reviewListArea, feedbackListArea;
    private List<String> reviews = new ArrayList<>();
    private List<String> feedbacks = new ArrayList<>();

    @Override
    public void start(Stage primaryStage) {
        nameField = new TextField("John Doe");
        experienceField = new TextArea("Java developer, 3 years experience in peer reviews.");
        reviewListArea = new TextArea();
        feedbackListArea = new TextArea();

        reviewListArea.setEditable(false);
        feedbackListArea.setEditable(false);

        Button addReviewBtn = new Button("Add Review");
        addReviewBtn.setOnAction(e -> {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Add Review");
            dialog.setHeaderText("Enter new review:");
            dialog.showAndWait().ifPresent(review -> {
                reviews.add(review);
                updateReviewList();
            });
        });

        Button addFeedbackBtn = new Button("Add Feedback");
        addFeedbackBtn.setOnAction(e -> {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Add Feedback");
            dialog.setHeaderText("Enter new feedback:");
            dialog.showAndWait().ifPresent(fb -> {
                feedbacks.add(fb);
                updateFeedbackList();
            });
        });

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setVgap(12);
        grid.setHgap(10);

        grid.add(new Label("Reviewer Name:"), 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(new Label("Experience:"), 0, 1);
        grid.add(experienceField, 1, 1);

        grid.add(new Label("Reviews:"), 0, 2);
        grid.add(reviewListArea, 1, 2);
        grid.add(addReviewBtn, 2, 2);

        grid.add(new Label("Student Feedback:"), 0, 3);
        grid.add(feedbackListArea, 1, 3);
        grid.add(addFeedbackBtn, 2, 3);

        updateReviewList();
        updateFeedbackList();

        Scene scene = new Scene(grid, 650, 400);
        primaryStage.setTitle("Reviewer Profile");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void updateReviewList() {
        reviewListArea.setText(String.join("\n", reviews));
    }

    private void updateFeedbackList() {
        feedbackListArea.setText(String.join("\n", feedbacks));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
