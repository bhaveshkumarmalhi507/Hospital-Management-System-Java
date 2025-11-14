package application; 

 

import javafx.application.Application; 

import javafx.scene.Scene; 

import javafx.scene.control.Button; 

import javafx.scene.control.Label; 

import javafx.scene.control.TextField; 

import javafx.scene.layout.VBox; 

import javafx.stage.Stage; 

 

import java.util.ArrayList; 

import java.util.List; 

 

public class PatientManagement extends Application { 

    public static List<Patient> patients = new ArrayList<>(); 

 

    @Override 

    public void start(Stage primaryStage) { 

        primaryStage.setTitle("Patient Management"); 

 

        // UI elements 

        VBox vbox = new VBox(10); 

 

        Label regIdLabel = new Label("Registration ID:"); 

        TextField regIdField = new TextField(); 

        Label nameLabel = new Label("Name:"); 

        TextField nameField = new TextField(); 

        Label ageLabel = new Label("Age:"); 

        TextField ageField = new TextField(); 

        Label roomNoLabel = new Label("Room Number:"); 

        TextField roomNoField = new TextField(); 

        Label entryDateLabel = new Label("Entry Date:"); 

        TextField entryDateField = new TextField(); 

        Label patientCaseLabel = new Label("Patient Case:"); 

        TextField patientCaseField = new TextField(); 

        Label doctorLabel = new Label("Doctor:"); 

        TextField doctorField = new TextField(); 

 

        Button addButton = new Button("Add Patient"); 

        addButton.setOnAction(e -> { 

            int regId = Integer.parseInt(regIdField.getText()); 

            String name = nameField.getText(); 

            int age = Integer.parseInt(ageField.getText()); 

            int roomNo = Integer.parseInt(roomNoField.getText()); 

            String entryDate = entryDateField.getText(); 

            String patientCase = patientCaseField.getText(); 

            String doctor = doctorField.getText(); 

            patients.add(new Patient(regId, name, age, roomNo, entryDate, patientCase, doctor)); 

            regIdField.clear(); 

            nameField.clear(); 

            ageField.clear(); 

            roomNoField.clear(); 

            entryDateField.clear(); 

            patientCaseField.clear(); 

            doctorField.clear(); 

        }); 

 

        Button backButton = new Button("Go Back to Menu"); 

        backButton.setOnAction(e -> { 

            primaryStage.close(); 

            new Main().start(new Stage()); 

        }); 

 

        vbox.getChildren().addAll(regIdLabel, regIdField, nameLabel, nameField, ageLabel, ageField, roomNoLabel, roomNoField, 

                entryDateLabel, entryDateField, patientCaseLabel, patientCaseField, doctorLabel, doctorField, addButton, backButton); 

 

        Scene scene = new Scene(vbox, 400, 600); 

        primaryStage.setScene(scene); 

        primaryStage.show(); 

    } 

 

    public static void main(String[] args) { 

        launch(args); 

    } 

 

    // Patient class 

    public static class Patient { 

        int regId; 

        String name; 

        int age; 

        int roomNo; 

        String entryDate; 

        String patientCase; 

        String doctor; 

 

        Patient(int regId, String name, int age, int roomNo, String entryDate, String patientCase, String doctor) { 

            this.regId = regId; 

            this.name = name; 

            this.age = age; 

            this.roomNo = roomNo; 

            this.entryDate = entryDate; 

            this.patientCase = patientCase; 

            this.doctor = doctor; 

        } 

    } 

} 