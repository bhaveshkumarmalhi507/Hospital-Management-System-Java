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

import java.util.Optional; 

 

public class VaccinationRecord extends Application { 

    public static Map<Integer, Boolean> vaccinationStatus = new HashMap<>(); 

 

    @Override 

    public void start(Stage primaryStage) { 

        primaryStage.setTitle("Vaccination Record"); 

 

        // UI elements 

        VBox vbox = new VBox(10); 

 

        Label regIdLabel = new Label("Registration ID:"); 

        TextField regIdField = new TextField(); 

        Label nameLabel = new Label("Name:"); 

        TextField nameField = new TextField(); 

        Label vaccinatedLabel = new Label("Vaccinated (yes/no):"); 

        TextField vaccinatedField = new TextField(); 

 

        Button addButton = new Button("Update Vaccination Record"); 

        addButton.setOnAction(e -> { 

            int regId = Integer.parseInt(regIdField.getText()); 

            String vaccinated = vaccinatedField.getText(); 

            boolean isVaccinated = vaccinated.equalsIgnoreCase("yes"); 

 

            // Check if patient exists in the patient list 

            Optional<PatientManagement.Patient> patient = PatientManagement.patients.stream() 

                    .filter(p -> p.regId == regId) 

                    .findFirst(); 

 

            if (patient.isPresent()) { 

                vaccinationStatus.put(regId, isVaccinated); 

                regIdField.clear(); 

                nameField.clear(); 

                vaccinatedField.clear(); 

            } else { 

                // Display error message or handle accordingly 

                System.out.println("Patient with Registration ID " + regId + " not found."); 

            } 

        }); 

 

        Button backButton = new Button("Go Back to Menu"); 

        backButton.setOnAction(e -> { 

            primaryStage.close(); 

            new Main().start(new Stage()); 

        }); 

 

        vbox.getChildren().addAll(regIdLabel, regIdField, nameLabel, nameField, vaccinatedLabel, vaccinatedField, addButton, backButton); 

 

        Scene scene = new Scene(vbox, 400, 400); 

        primaryStage.setScene(scene); 

        primaryStage.show(); 

    } 

 

    public static void main(String[] args) { 

        launch(args); 

    } 

} 