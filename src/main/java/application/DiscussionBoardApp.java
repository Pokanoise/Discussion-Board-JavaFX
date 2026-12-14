package application;

import javafx.application.Application;
import javafx.stage.Stage;
import java.sql.SQLException;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import databasePart1.DatabaseHelper;

public class DiscussionBoardApp extends Application {

    private static final DatabaseHelper databaseHelper = new DatabaseHelper();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        try {
            databaseHelper.connectToDatabase(); // Connect to the database
                new SetupLoginSelectionPage(databaseHelper).show(primaryStage);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}