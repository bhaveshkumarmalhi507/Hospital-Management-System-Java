package application; 

 

import javafx.application.Application; 

import javafx.scene.Scene; 

import javafx.scene.control.Button; 

import javafx.scene.control.Label; 

import javafx.scene.control.TextField; 

import javafx.scene.layout.VBox; 

import javafx.scene.text.Font; 

import javafx.stage.Stage; 

 

import java.io.FileWriter; 

import java.io.IOException; 

import java.util.List; 

import java.util.Map; 

 

public class PatientPortal extends Application { 

 

    @Override 

    public void start(Stage primaryStage) { 

        primaryStage.setTitle("Patient Portal"); 

 

        // UI elements 

        VBox vbox = new VBox(10); 

 

        Label regIdLabel = new Label("Registration ID:"); 

        TextField regIdField = new TextField(); 

        Label nameLabel = new Label("Name:"); 

        TextField nameField = new TextField(); 

 

        Button showPatientInfoButton = new Button("Show Patient Info"); 

        showPatientInfoButton.setOnAction(e -> { 

            vbox.getChildren().clear(); 

            vbox.getChildren().addAll(regIdLabel, regIdField, nameLabel, nameField, showPatientInfoButton, createBackButton(primaryStage), createSaveButton()); 

 

            int regId = Integer.parseInt(regIdField.getText()); 

            String name = nameField.getText(); 

 

            PatientManagement.Patient patient = getPatientByIdAndName(regId, name); 

            String[] medicalHistory = getMedicalHistoryById(regId); 

 

            if (patient != null) { 

                String patientInfo = String.format("Patient Info:\nName: %s\nID: %d\nAge: %d\nRoom No: %d\nEntry Date: %s\nCase: %s\nDoctor: %s", 

                        patient.name, patient.regId, patient.age, patient.roomNo, patient.entryDate, patient.patientCase, patient.doctor); 

                vbox.getChildren().add(new Label(patientInfo)); 

            } else { 

                vbox.getChildren().add(new Label("Patient not found.")); 

            } 

 

            if (medicalHistory != null) { 

                String medicalHistoryInfo = String.format("Medical History:\nCase 1: %s\nCase 2: %s\nCase 3: %s", 

                        medicalHistory[0], medicalHistory[1], medicalHistory[2]); 

                vbox.getChildren().add(new Label(medicalHistoryInfo)); 

            } else { 

                vbox.getChildren().add(new Label("No medical history found.")); 

            } 

        }); 

 

        Button backButton = createBackButton(primaryStage); 

 

        vbox.getChildren().addAll(regIdLabel, regIdField, nameLabel, nameField, showPatientInfoButton, backButton); 

 

        Scene scene = new Scene(vbox, 400, 600); 

        primaryStage.setScene(scene); 

        primaryStage.show(); 

    } 

 

    private Button createSaveButton() { 

        Button saveButton = new Button("Save the Data"); 

        saveButton.setFont(Font.font("Algerian", 20)); 

        saveButton.setOnAction(e -> savePatientPortalToFile()); 

        return saveButton; 

    } 

 

    private void savePatientPortalToFile() { 

        try (FileWriter writer = new FileWriter("PatientPortal.txt")) { 

            List<PatientManagement.Patient> patients = PatientManagement.patients; 

            for (PatientManagement.Patient patient : patients) { 

                String[] medicalHistory = getMedicalHistoryById(patient.regId); 

                writer.write(String.format("Name: %s, ID: %d, Age: %d, Room No: %d, Entry Date: %s, Case: %s, Doctor: %s\n", 

                        patient.name, patient.regId, patient.age, patient.roomNo, patient.entryDate, patient.patientCase, patient.doctor)); 

                if (medicalHistory != null) { 

                    writer.write(String.format("Medical History: Case 1: %s, Case 2: %s, Case 3: %s\n", 

                            medicalHistory[0], medicalHistory[1], medicalHistory[2])); 

                } else { 

                    writer.write("Medical History: No medical history found.\n"); 

                } 

            } 

        } catch (IOException e) { 

            e.printStackTrace(); 

        } 

    } 

 

    private Button createBackButton(Stage primaryStage) { 

        Button backButton = new Button("Go Back to Menu"); 

        backButton.setOnAction(e -> { 

            primaryStage.close(); 

            new Main().start(new Stage()); 

        }); 

        return backButton; 

    } 

 

    private PatientManagement.Patient getPatientByIdAndName(int regId, String name) { 

        List<PatientManagement.Patient> patients = PatientManagement.patients; 

        for (PatientManagement.Patient patient : patients) { 

            if (patient.regId == regId && patient.name.equals(name)) { 

                return patient; 

            } 

        } 

        return null; 

    } 

 

    private String[] getMedicalHistoryById(int regId) { 

        Map<Integer, String[]> medicalHistoryMap = MedicalHistory.medicalHistory; 

        return medicalHistoryMap.getOrDefault(regId, null); 

    } 

 

    public static void main(String[] args) { 

        launch(args); 

    } 

} 