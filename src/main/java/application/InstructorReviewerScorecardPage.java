package application;

import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.*;

public class InstructorReviewerScorecardPage extends Application {

    private Map<String, Integer> scoreParameters = new LinkedHashMap<>();
    private ListView<String> paramList;
    private TextField paramNameField, paramValueField;
    private Label resultLabel;

    @Override
    public void start(Stage primaryStage) {
        scoreParameters.put("Review Quality", 5);
        scoreParameters.put("Feedback Helpfulness", 3);
        scoreParameters.put("Responsiveness", 2);

        paramList = new ListView<>();
        updateParamList();

        paramNameField = new TextField();
        paramNameField.setPromptText("Parameter name");
        paramValueField = new TextField();
        paramValueField.setPromptText("Weight (int)");

        Button addOrUpdateBtn = new Button("Add/Update Parameter");
        addOrUpdateBtn.setOnAction(e -> {
            String name = paramNameField.getText().trim();
            int value;
            try {
                value = Integer.parseInt(paramValueField.getText().trim());
            } catch (NumberFormatException ex) {
                resultLabel.setText("Weight must be an integer.");
                return;
            }
            if (!name.isEmpty()) {
                scoreParameters.put(name, value);
                updateParamList();
                resultLabel.setText("Parameter updated.");
            }
        });

        Button removeBtn = new Button("Remove Parameter");
        removeBtn.setOnAction(e -> {
            String selected = paramList.getSelectionModel().getSelectedItem();
            if (selected != null) {
                String paramName = selected.split(":")[0].trim();
                scoreParameters.remove(paramName);
                updateParamList();
                resultLabel.setText("Parameter removed.");
            }
        });

        resultLabel = new Label();

        VBox vbox = new VBox(10,
                new Label("Reviewer Scorecard Parameters:"),
                paramList,
                new HBox(10, paramNameField, paramValueField, addOrUpdateBtn, removeBtn),
                resultLabel
        );
        vbox.setPadding(new Insets(20));
        paramList.setPrefHeight(120);

        Scene scene = new Scene(vbox, 550, 300);
        primaryStage.setTitle("Instructor Reviewer Scorecard");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void updateParamList() {
        paramList.getItems().setAll(scoreParameters.entrySet().stream()
                .map(e -> e.getKey() + ": " + e.getValue())
                .toList());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
