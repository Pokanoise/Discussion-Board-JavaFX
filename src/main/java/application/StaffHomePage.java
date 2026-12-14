package application;

import databasePart1.DatabaseHelper;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * StaffHomePage displays the landing page for users with the "staff" role.
 */
public class StaffHomePage {

    private final DatabaseHelper databaseHelper;

    public StaffHomePage(DatabaseHelper databaseHelper, User user) { this(databaseHelper); }
    public StaffHomePage(DatabaseHelper databaseHelper) {
        this.databaseHelper = databaseHelper;
    }

    public void show(Stage primaryStage) {
        VBox layout = new VBox(10);
        layout.setStyle("-fx-alignment: center; -fx-padding: 20;");

        Label titleLabel = new Label("Welcome, Staff Member!");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Button questionPageButton = new Button("Go to Question Page");
        questionPageButton.setOnAction(e -> {
            new QuestionPage(databaseHelper).show(primaryStage);
        });

        Button flagQuestionsButton = new Button("Flag Questions");
        flagQuestionsButton.setOnAction(e -> {
            new StaffFlagQuestions(databaseHelper).show(primaryStage);
        });

        Button flaggedUsersButton = new Button("Flagged Users");
        flaggedUsersButton.setOnAction(e -> {
            new FlaggedUsersPage(databaseHelper).show(primaryStage);
        });    
            
        Button dashboardButton = new Button("Staff Dashboard");
        dashboardButton.setOnAction(e -> {
        	new StaffDashboardPage(databaseHelper).show(primaryStage);
        });

        layout.getChildren().addAll(titleLabel, questionPageButton, flagQuestionsButton, flaggedUsersButton, dashboardButton);

        Scene scene = new Scene(layout, 800, 400);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Staff Home Page");
        primaryStage.show();
    }
}