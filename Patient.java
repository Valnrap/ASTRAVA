package com.mycompany.astrava;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Astrava extends Application {
    private Patient activePatient;
    private Doctor doctor;
    private HealthProgram fitnessProgram;
    private HealthProgram nutritionProgram;

    private ArrayList<Patient> patientList;
    private HashMap<String, Double> bmiMap;

    private TextField idField;
    private TextField nameField;
    private TextField ageField;
    private TextField weightField;
    private TextField heightField;
    private TextField historyField;
    private TextField searchIdField;

    private Label activeSummaryLabel;
    private TextArea outputArea;

    @Override
    public void start(Stage primaryStage) {
        patientList = new ArrayList<>();
        bmiMap = new HashMap<>();

        doctor = new Doctor("Muhaqiqin", "General & Preventive Health");
        fitnessProgram = new HealthProgram("Cardio & Mobility Plan", 8);
        nutritionProgram = new HealthProgram("Balanced Macro Diet", 12);
        doctor.addHealthProgram(fitnessProgram);
        doctor.addHealthProgram(nutritionProgram);

        String royalBlue = "#1E3A8A";
        String whiteIvory = "#FAF8F5";
        String gold = "#D4AF37";

        Label title = new Label("ASTRAVA HEALTH SYSTEM");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: " + gold + ";");

        Label subtitle = new Label("Manual Patient Registration, Vitals & Records Management");
        subtitle.setStyle("-fx-font-size: 12px; -fx-text-fill: " + whiteIvory + ";");

        VBox header = new VBox(4, title, subtitle);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(14));
        header.setStyle("-fx-background-color: " + royalBlue + "; -fx-border-color: " + gold + "; -fx-border-width: 0 0 3 0;");

        GridPane formGrid = new GridPane();
        formGrid.setHgap(12);
        formGrid.setVgap(8);
        formGrid.setPadding(new Insets(12));
        formGrid.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: " + gold + "; -fx-border-radius: 6; -fx-background-radius: 6;");

        idField = new TextField();
        idField.setPromptText("e.g., P001");
        idField.setPrefWidth(150);

        nameField = new TextField();
        nameField.setPromptText("Full Name");
        nameField.setPrefWidth(180);

        ageField = new TextField();
        ageField.setPromptText("Age (years)");
        ageField.setPrefWidth(150);

        weightField = new TextField();
        weightField.setPromptText("Weight (kg)");
        weightField.setPrefWidth(150);

        heightField = new TextField();
        heightField.setPromptText("Height (cm)");
        heightField.setPrefWidth(150);

        historyField = new TextField();
        historyField.setPromptText("e.g., None / Mild asthma");
        historyField.setPrefWidth(180);

        formGrid.add(boldLabel("Patient ID:", royalBlue), 0, 0);
        formGrid.add(idField, 1, 0);
        formGrid.add(boldLabel("Full Name:", royalBlue), 2, 0);
        formGrid.add(nameField, 3, 0);

        formGrid.add(boldLabel("Age:", royalBlue), 0, 1);
        formGrid.add(ageField, 1, 1);
        formGrid.add(boldLabel("Weight (kg):", royalBlue), 2, 1);
        formGrid.add(weightField, 3, 1);

        formGrid.add(boldLabel("Height (cm):", royalBlue), 0, 2);
        formGrid.add(heightField, 1, 2);
        formGrid.add(boldLabel("Medical History:", royalBlue), 2, 2);
        formGrid.add(historyField, 3, 2);

        Button btnRegister = new Button("Register / Save Patient");
        btnRegister.setStyle(
            "-fx-background-color: " + gold + "; -fx-text-fill: " + royalBlue + "; -fx-font-weight: bold; -fx-cursor: hand;"
        );
        Button btnUpdateVitals = styledButton("Update Active Vitals", royalBlue, whiteIvory, gold);
        Button btnClearForm = styledButton("Clear Form", royalBlue, whiteIvory, gold);

        HBox formButtons = new HBox(10, btnRegister, btnUpdateVitals, btnClearForm);
        formButtons.setAlignment(Pos.CENTER_LEFT);

        activeSummaryLabel = new Label("Active Patient: None (Please register a patient or load from .ser file)");
        activeSummaryLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: " + royalBlue + "; -fx-padding: 6 10 6 10; -fx-background-color: #FFFFFF; -fx-border-color: " + royalBlue + "; -fx-border-radius: 4;");

        searchIdField = new TextField();
        searchIdField.setPromptText("Patient ID (e.g., P001)");
        searchIdField.setPrefWidth(150);

        Button btnSelectPatient = styledButton("Select Patient by ID", royalBlue, whiteIvory, gold);
        Button btnRemovePatient = styledButton("Remove Patient by ID", royalBlue, whiteIvory, gold);
        Button btnAllPatients = styledButton("List All Patients (ArrayList & HashMap)", royalBlue, whiteIvory, gold);

        HBox manageRow = new HBox(8, boldLabel("Manage ID:", royalBlue), searchIdField, btnSelectPatient, btnRemovePatient, btnAllPatients);
        manageRow.setAlignment(Pos.CENTER_LEFT);

        Button btnProfile = styledButton("Show Profile", royalBlue, whiteIvory, gold);
        Button btnCard = styledButton("Health Card", royalBlue, whiteIvory, gold);
        Button btnPrograms = styledButton("Doctor Programs", royalBlue, whiteIvory, gold);
        Button btnConsult = styledButton("Doctor Consult", royalBlue, whiteIvory, gold);
        Button btnSaveTxt = styledButton("Save TXT", royalBlue, whiteIvory, gold);
        Button btnReadTxt = styledButton("Read TXT", royalBlue, whiteIvory, gold);
        Button btnSerialize = styledButton("Save Object (.ser)", royalBlue, whiteIvory, gold);
        Button btnDeserialize = styledButton("Load Object (.ser)", royalBlue, whiteIvory, gold);

        HBox actionRow1 = new HBox(8, btnProfile, btnCard, btnPrograms, btnConsult);
        HBox actionRow2 = new HBox(8, btnSaveTxt, btnReadTxt, btnSerialize, btnDeserialize);

        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setWrapText(true);
        outputArea.setPrefRowCount(9);
        outputArea.setStyle("-fx-control-inner-background: #FFFFFF; -fx-border-color: " + royalBlue + ";");

        btnRegister.setOnAction(e -> registerPatient());
        btnUpdateVitals.setOnAction(e -> updateActiveVitals());
        btnClearForm.setOnAction(e -> clearForm());
        btnSelectPatient.setOnAction(e -> selectPatientById());
        btnRemovePatient.setOnAction(e -> removePatientById());
        btnAllPatients.setOnAction(e -> showCollectionsData());

        btnProfile.setOnAction(e -> showProfile());
        btnCard.setOnAction(e -> showHealthCard());
        btnPrograms.setOnAction(e -> showDoctorPrograms());
        btnConsult.setOnAction(e -> showConsultation());
        btnSaveTxt.setOnAction(e -> saveToTextFile());
        btnReadTxt.setOnAction(e -> readFromTextFile());
        btnSerialize.setOnAction(e -> serializePatient());
        btnDeserialize.setOnAction(e -> deserializePatient());

        VBox content = new VBox(
            10,
            sectionLabel("INPUT PATIENT DATA", royalBlue),
            formGrid,
            formButtons,
            activeSummaryLabel,
            sectionLabel("PATIENT RECORDS (ARRAYLIST & HASHMAP)", royalBlue),
            manageRow,
            sectionLabel("OOP RELATIONS & FILE I/O", royalBlue),
            actionRow1,
            actionRow2,
            sectionLabel("SYSTEM OUTPUT", royalBlue),
            outputArea
        );
        content.setPadding(new Insets(16));
        content.setStyle("-fx-background-color: " + whiteIvory + ";");

        BorderPane root = new BorderPane();
        root.setTop(header);
        root.setCenter(content);

        Scene scene = new Scene(root, 820, 720);
        primaryStage.setTitle("ASTRAVA - PBO JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    private void updateActiveSummary() {
        if (activePatient == null) {
            activeSummaryLabel.setText("Active Patient: None (Please register a patient or load from .ser file)");
        } else {
            activeSummaryLabel.setText(String.format(
                Locale.US,
                "Active Patient: [%s] %s | Age: %d | Weight: %.1f kg | Height: %.1f cm | BMI: %.2f | Card: %s",
                activePatient.getUserId(),
                activePatient.getName(),
                activePatient.getAge(),
                activePatient.getWeight(),
                activePatient.getHeight(),
                activePatient.calculateBmi(),
                activePatient.getHealthCard().getCardNumber()
            ));
        }
    }
    private void populateFormFromPatient(Patient p) {
        idField.setText(p.getUserId());
        nameField.setText(p.getName());
        ageField.setText(String.valueOf(p.getAge()));
        weightField.setText(String.valueOf(p.getWeight()));
        heightField.setText(String.valueOf(p.getHeight()));
        historyField.setText(p.getMedicalHistory());
    }
    private void clearForm() {
        idField.clear();
        nameField.clear();
        ageField.clear();
        weightField.clear();
        heightField.clear();
        historyField.clear();
    }
    private void registerPatient() {
        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim());
            double weight = Double.parseDouble(weightField.getText().trim());
            double height = Double.parseDouble(heightField.getText().trim());
            String history = historyField.getText().trim();

            if (bmiMap.containsKey(id)) {
                throw new InvalidHealthDataException("Patient ID '" + id + "' is already registered. Use a unique ID.");
            }
            Patient newPatient = new Patient(id, name, age, weight, height, history);
            patientList.add(newPatient);
            bmiMap.put(newPatient.getUserId(), newPatient.calculateBmi());

            activePatient = newPatient;
            updateActiveSummary();

            outputArea.appendText("=== PATIENT REGISTERED ===\n");
            outputArea.appendText(String.format(
                Locale.US,
                "Registered [%s] %s | Card: %s | BMI: %.2f\n",
                newPatient.getUserId(),
                newPatient.getName(),
                newPatient.getHealthCard().getCardNumber(),
                newPatient.calculateBmi()
            ));
        } catch (NumberFormatException e) {
            outputArea.appendText("Input Error: Age, Weight, and Height must be valid numbers.\n");
        } catch (InvalidHealthDataException e) {
            outputArea.appendText("Validation Error: " + e.getMessage() + "\n");
        } finally {
            outputArea.appendText("Patient registration process finished.\n\n");
        }
    }
    private void updateActiveVitals() {
        if (activePatient == null) {
            outputArea.appendText("No active patient selected. Register or select a patient first.\n\n");
            return;
        }
        try {
            double newWeight = Double.parseDouble(weightField.getText().trim());
            double newHeight = Double.parseDouble(heightField.getText().trim());

            doctor.updatePatientVitals(activePatient, newWeight, newHeight);
            if (!nameField.getText().trim().isEmpty()) {
                activePatient.setName(nameField.getText().trim());
            }
            if (!ageField.getText().trim().isEmpty()) {
                activePatient.setAge(Integer.parseInt(ageField.getText().trim()));
            }
            activePatient.setMedicalHistory(historyField.getText());

            bmiMap.put(activePatient.getUserId(), activePatient.calculateBmi());
            updateActiveSummary();

            outputArea.appendText(String.format(
                Locale.US,
                "Updated [%s] %s | Weight: %.1f kg | Height: %.1f cm | New BMI: %.2f\n",
                activePatient.getUserId(),
                activePatient.getName(),
                activePatient.getWeight(),
                activePatient.getHeight(),
                activePatient.calculateBmi()
            ));
        } catch (NumberFormatException e) {
            outputArea.appendText("Input Error: Age, Weight, and Height must be valid numbers.\n");
        } catch (InvalidHealthDataException e) {
            outputArea.appendText("Validation Error: " + e.getMessage() + "\n");
        } finally {
            outputArea.appendText("Vitals update process completed.\n\n");
        }
    }
    private void selectPatientById() {
        String targetId = searchIdField.getText().trim();
        if (targetId.isEmpty()) {
            output
