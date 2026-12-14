package application;

import databasePart1.DatabaseHelper;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.util.List;

/**
 * Displays a list of users who have submitted flagged questions.
 */
public class FlaggedUsersPage {

    private final DatabaseHelper databaseHelper;

    public FlaggedUsersPage(DatabaseHelper databaseHelper) {
        this.databaseHelper = databaseHelper;
    }

    public void show(Stage primaryStage) {
        Label title = new Label("Users with Flagged Questions");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        ListView<String> flaggedUserList = new ListView<>();

        try {
            List<String> users = databaseHelper.getUsersWithFlaggedQuestions();
            if (users.isEmpty()) {
                flaggedUserList.getItems().add("No flagged users found.");
            } else {
                flaggedUserList.getItems().addAll(users);
            }
        } catch (SQLException e) {
            flaggedUserList.getItems().add("Error loading flagged users.");
            e.printStackTrace();
        }

        Button backButton = new Button("Return to Staff Home");
        backButton.setOnAction(e -> new StaffHomePage(databaseHelper).show(primaryStage));

        VBox layout = new VBox(10);
        layout.setStyle("-fx-alignment: center; -fx-padding: 20;");
        layout.getChildren().addAll(title, flaggedUserList, backButton);

        Scene scene = new Scene(layout, 800, 400);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Flagged Users");
        primaryStage.show();
    }
}