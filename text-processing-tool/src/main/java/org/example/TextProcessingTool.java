package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.*;
import java.util.regex.*;

public class TextProcessingTool extends Application {

    private final TextArea inputText = new TextArea();
    private final TextField regexField = new TextField();
    private final TextField replaceField = new TextField();
    private final TextArea resultArea = new TextArea();

    private final TextField idField = new TextField();
    private final TextField nameField = new TextField();
    private final TextArea dataArea = new TextArea();

    private final Map<String, String> dataMap = new HashMap<>();
    private Pattern pattern;

    @Override
    public void start(Stage stage) {
        // Regex Section
        VBox regexBox = new VBox(5);
        regexBox.getChildren().addAll(
                new Label("Input Text:"), inputText,
                new Label("Regex Pattern:"), regexField,
                new Label("Replacement (optional):"), replaceField,
                makeRegexButtons(),
                new Label("Results:"), resultArea
        );

        inputText.setPrefRowCount(5);
        resultArea.setEditable(false);
        resultArea.setPrefRowCount(5);

        // Data Section
        VBox dataBox = new VBox(5);
        idField.setPromptText("ID");
        nameField.setPromptText("Name");
        dataArea.setEditable(false);
        dataBox.getChildren().addAll(
                new Label("Data Manager:"),
                new HBox(5, idField, nameField,
                        new Button("Add") {{
                            setOnAction(e -> addItem());
                        }},
                        new Button("Update") {{
                            setOnAction(e -> updateItem());
                        }},
                        new Button("Delete") {{
                            setOnAction(e -> deleteItem());
                        }},
                        new Button("List") {{
                            setOnAction(e -> listItems());
                        }}
                ),
                dataArea
        );

        VBox root = new VBox(15, regexBox, new Separator(), dataBox);
        root.setPadding(new javafx.geometry.Insets(10));

        Scene scene = new Scene(root, 600, 700);
        stage.setTitle("Simple Text Processing Tool");
        stage.setScene(scene);
        stage.show();
    }

    private HBox makeRegexButtons() {
        Button findBtn = new Button("Find Matches");
        Button replaceBtn = new Button("Replace All");

        findBtn.setOnAction(e -> findMatches());
        replaceBtn.setOnAction(e -> replaceAll());

        return new HBox(10, findBtn, replaceBtn);
    }

    private void findMatches() {
        resultArea.clear();
        try {
            pattern = Pattern.compile(regexField.getText());
            Matcher matcher = pattern.matcher(inputText.getText());
            while (matcher.find()) {
                resultArea.appendText(matcher.group() + "\n");
            }
            if (resultArea.getText().isEmpty()) {
                resultArea.setText("No matches found.");
            }
        } catch (Exception ex) {
            resultArea.setText("Regex error: " + ex.getMessage());
        }
    }

    private void replaceAll() {
        resultArea.clear();
        try {
            pattern = Pattern.compile(regexField.getText());
            Matcher matcher = pattern.matcher(inputText.getText());
            String replaced = matcher.replaceAll(replaceField.getText());
            resultArea.setText(replaced);
        } catch (Exception ex) {
            resultArea.setText("Regex error: " + ex.getMessage());
        }
    }

    private void addItem() {
        String id = idField.getText();
        String name = nameField.getText();
        if (id.isEmpty() || name.isEmpty()) {
            dataArea.appendText("ID and Name required.\n");
            return;
        }
        dataMap.put(id, name);
        dataArea.appendText("Added: " + id + " -> " + name + "\n");
    }

    private void updateItem() {
        String id = idField.getText();
        if (!dataMap.containsKey(id)) {
            dataArea.appendText("Not found: " + id + "\n");
            return;
        }
        dataMap.put(id, nameField.getText());
        dataArea.appendText("Updated: " + id + "\n");
    }

    private void deleteItem() {
        String id = idField.getText();
        if (dataMap.remove(id) != null) {
            dataArea.appendText("Deleted: " + id + "\n");
        } else {
            dataArea.appendText("Not found: " + id + "\n");
        }
    }

    private void listItems() {
        dataArea.clear();
        if (dataMap.isEmpty()) {
            dataArea.setText("No items.\n");
        } else {
            dataMap.forEach((id, name) -> dataArea.appendText(id + " -> " + name + "\n"));
        }
    }


}

