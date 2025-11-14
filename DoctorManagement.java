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

 

public class DoctorManagement extends Application { 

    private List<Doctor> doctors = new ArrayList<>(); 

 

    @Override 

    public void start(Stage primaryStage) { 

        primaryStage.setTitle("Doctor Management"); 

 

        // Sample doctors 

        doctors.add(new Doctor("Dr. Smith", "Cardiology", 2000)); 

        doctors.add(new Doctor("Dr. Johnson", "Neurology", 2500)); 

        // Add more doctors as needed 

 

        // UI elements 

        VBox vbox = new VBox(10); 

 

        Label nameLabel = new Label("Name:"); 

        TextField nameField = new TextField(); 

        Label specialityLabel = new Label("Speciality:"); 

        TextField specialityField = new TextField(); 

        Label feeLabel = new Label("Fee:"); 

        TextField feeField = new TextField(); 

 

        Button addButton = new Button("Add Doctor"); 

        addButton.setOnAction(e -> { 

            String name = nameField.getText(); 

            String speciality = specialityField.getText(); 

            double fee = Double.parseDouble(feeField.getText()); 

            doctors.add(new Doctor(name, speciality, fee)); 

            nameField.clear(); 

            specialityField.clear(); 

            feeField.clear(); 

        }); 

 

        Button backButton = new Button("Go Back to Menu"); 

        backButton.setOnAction(e -> { 

            primaryStage.close(); 

            new Main().start(new Stage()); 

        }); 

 

        vbox.getChildren().addAll(nameLabel, nameField, specialityLabel, specialityField, feeLabel, feeField, addButton, backButton); 

 

        Scene scene = new Scene(vbox, 600, 600); 

        primaryStage.setScene(scene); 

        primaryStage.show(); 

    } 

 

    public static void main(String[] args) { 

        launch(args); 

    } 

 

    // Doctor class 

    class Doctor { 

        String name; 

        String speciality; 

        double fee; 

 

        Doctor(String name, String speciality, double fee) { 

            this.name = name; 

            this.speciality = speciality; 

            this.fee = fee; 

        } 

    } 

} 