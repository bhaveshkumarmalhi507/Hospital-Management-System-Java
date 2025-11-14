package application; 

 

import javafx.application.Application; 

import javafx.scene.Scene; 

import javafx.scene.control.Button; 

import javafx.scene.control.Label; 

import javafx.scene.control.TextField; 

import javafx.scene.layout.VBox; 

import javafx.stage.Stage; 

 

import java.util.HashMap; 

import java.util.Map; 

 

public class MedicalHistory extends Application { 

    public static Map<Integer, String[]> medicalHistory = new HashMap<>(); 

 

    @Override 

    public void start(Stage primaryStage) { 

        primaryStage.setTitle("Medical History"); 

 

        // UI elements 

        VBox vbox = new VBox(10); 

 

        Label regIdLabel = new Label("Registration ID:"); 

        TextField regIdField = new TextField(); 

        Label nameLabel = new Label("Name:"); 

        TextField nameField = new TextField(); 

        Label case1Label = new Label("Case 1:"); 

        TextField case1Field = new TextField(); 

        Label case2Label = new Label("Case 2:"); 

        TextField case2Field = new TextField(); 

        Label case3Label = new Label("Case 3:"); 

        TextField case3Field = new TextField(); 

 

        Button addButton = new Button("Save Medical History"); 

        addButton.setOnAction(e -> { 

            int regId = Integer.parseInt(regIdField.getText()); 

            String[] cases = {case1Field.getText(), case2Field.getText(), case3Field.getText()}; 

            medicalHistory.put(regId, cases); 

            regIdField.clear(); 

            nameField.clear(); 

            case1Field.clear(); 

            case2Field.clear(); 

            case3Field.clear(); 

        }); 

 

        Button backButton = new Button("Go Back to Menu"); 

        backButton.setOnAction(e -> { 

            primaryStage.close(); 

            new Main().start(new Stage()); 

        }); 

 

        vbox.getChildren().addAll(regIdLabel, regIdField, nameLabel, nameField, case1Label, case1Field, case2Label, case2Field, case3Label, case3Field, addButton, backButton); 

 

        Scene scene = new Scene(vbox, 400, 400); 

        primaryStage.setScene(scene); 

        primaryStage.show(); 

    } 

 

    public static void main(String[] args) { 

        launch(args); 

    } 

} 

 