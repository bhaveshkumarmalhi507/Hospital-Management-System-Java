package application; 

 

import javafx.application.Application; 

import javafx.scene.Scene; 

import javafx.scene.control.Button; 

import javafx.scene.control.Label; 

import javafx.scene.control.TextField; 

import javafx.scene.layout.VBox; 

import javafx.stage.Stage; 

 

import java.util.Optional; 

 

public class ReportGeneration extends Application { 

 

    @Override 

    public void start(Stage primaryStage) { 

        primaryStage.setTitle("Report Generation"); 

 

        // UI elements 

        VBox vbox = new VBox(10); 

 

        Label regIdLabel = new Label("Registration ID:"); 

        TextField regIdField = new TextField(); 

        Label nameLabel = new Label("Name:"); 

        TextField nameField = new TextField(); 

 

        Button showReportButton = new Button("Show Report"); 

        showReportButton.setOnAction(e -> { 

            int regId = Integer.parseInt(regIdField.getText()); 

            String name = nameField.getText(); 

 

            // Fetch data from PatientManagement 

            Optional<PatientManagement.Patient> patient = PatientManagement.patients.stream() 

                    .filter(p -> p.regId == regId && p.name.equalsIgnoreCase(name)) 

                    .findFirst(); 

 

            // Check if patient exists 

            if (patient.isPresent()) { 

                String patientData = "Patient Data: [Name: " + patient.get().name +  

                                     ", ID: " + patient.get().regId +  

                                     ", Age: " + patient.get().age +  

                                     ", Room No: " + patient.get().roomNo +  

                                     ", Entry Date: " + patient.get().entryDate +  

                                     ", Case: " + patient.get().patientCase +  

                                     ", Doctor: " + patient.get().doctor + "]"; 

 

                // Fetch vaccination status 

                Boolean isVaccinated = VaccinationRecord.vaccinationStatus.get(patient.get().regId); 

                String vaccinationData = "Vaccination Data: [ID: " + patient.get().regId +  

                                         ", Vaccinated: " + (isVaccinated != null && isVaccinated ? "Yes" : "No") + "]"; 

 

                vbox.getChildren().addAll(new Label(patientData), new Label(vaccinationData)); 

            } else { 

                vbox.getChildren().addAll(new Label("Patient not found.")); 

            } 

        }); 

 

        Button backButton = new Button("Go Back to Menu"); 

        backButton.setOnAction(e -> { 

            primaryStage.close(); 

            new Main().start(new Stage()); 

        }); 

 

        vbox.getChildren().addAll(regIdLabel, regIdField, nameLabel, nameField, showReportButton, backButton); 

 

        Scene scene = new Scene(vbox, 600, 400); 

        primaryStage.setScene(scene); 

        primaryStage.show(); 

    } 

 

    public static void main(String[] args) { 

        launch(args); 

    } 

} 