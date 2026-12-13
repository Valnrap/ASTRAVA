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

            outputArea.appendText("=== PATIENT REGISTERED ===");
            outputArea.appendText(String.format(
                Locale.US,
                "Registered [%s] %s | Card: %s | BMI: %.2f",
                newPatient.getUserId(),
                newPatient.getName(),
                newPatient.getHealthCard().getCardNumber(),
                newPatient.calculateBmi()
            ));
        } catch (NumberFormatException e) {
            outputArea.appendText("Input Error: Age, Weight, and Height must be valid numbers.");
        } catch (InvalidHealthDataException e) {
            outputArea.appendText("Validation Error: " + e.getMessage() + "");
        } finally {
            outputArea.appendText("Patient registration process finished.");
        }
    }
    private void updateActiveVitals() {
        if (activePatient == null) {
            outputArea.appendText("No active patient selected. Register or select a patient first.");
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
                "Updated [%s] %s | Weight: %.1f kg | Height: %.1f cm | New BMI: %.2f",
                activePatient.getUserId(),
                activePatient.getName(),
                activePatient.getWeight(),
                activePatient.getHeight(),
                activePatient.calculateBmi()
            ));
        } catch (NumberFormatException e) {
            outputArea.appendText("Input Error: Age, Weight, and Height must be valid numbers.");
        } catch (InvalidHealthDataException e) {
            outputArea.appendText("Validation Error: " + e.getMessage() + "");
        } finally {
            outputArea.appendText("Vitals update process completed.");
        }
    }
    private void selectPatientById() {
        String targetId = searchIdField.getText().trim();
        if (targetId.isEmpty()) {
            outputArea.appendText("Enter a Patient ID to select.");
            return;
        }
        for (Patient p : patientList) {
            if (p.getUserId().equalsIgnoreCase(targetId)) {
                activePatient = p;
                populateFormFromPatient(p);
                updateActiveSummary();
                outputArea.appendText("Selected active patient: [" + p.getUserId() + "] " + p.getName() + "");
                return;
            }
        }
        outputArea.appendText("Patient ID '" + targetId + "' not found in ArrayList.");
    }
    private void removePatientById() {
        String targetId = searchIdField.getText().trim();
        if (targetId.isEmpty()) {
            outputArea.appendText("Enter a Patient ID to remove.");
            return;
        }
        Patient found = null;
        for (Patient p : patientList) {
            if (p.getUserId().equalsIgnoreCase(targetId)) {
                found = p;
                break;
            }
        }
        if (found != null) {
            patientList.remove(found);
            bmiMap.remove(found.getUserId());
            if (activePatient == found) {
                activePatient = patientList.isEmpty() ? null : patientList.get(0);
                if (activePatient != null) {
                    populateFormFromPatient(activePatient);
                } else {
                    clearForm();
                }
                updateActiveSummary();
            }
            outputArea.appendText("Removed patient [" + found.getUserId() + "] " + found.getName() + " from ArrayList & HashMap.");
            outputArea.appendText("Remaining patients: " + patientList.size() + "");
        } else {
            outputArea.appendText("Patient ID '" + targetId + "' not found.");
        }
    }
    private void showCollectionsData() {
        outputArea.appendText("=== COLLECTION FRAMEWORK (ArrayList & HashMap) ===");
        outputArea.appendText("Total Registered Patients (ArrayList): " + patientList.size() + "");
        if (patientList.isEmpty()) {
            outputArea.appendText("(No patients registered yet. Use the form above to add patients.)");
            return;
        }
        for (Patient p : patientList) {
            Double savedBmi = bmiMap.get(p.getUserId());
            outputArea.appendText(String.format(
                Locale.US,
                "- [%s] %s | Age: %d | Weight: %.1f kg | Height: %.1f cm | HashMap BMI: %.2f",
                p.getUserId(), p.getName(), p.getAge(), p.getWeight(), p.getHeight(), savedBmi
            ));
        }
        outputArea.appendText("");
    }
    private void showProfile() {
        if (activePatient == null) {
            outputArea.appendText("No active patient. Please register or select a patient first.");
            return;
        }
        activePatient.displayHealthProfile();
        outputArea.appendText("=== PATIENT PROFILE ===");
        outputArea.appendText("ID      : " + activePatient.getUserId() + "");
        outputArea.appendText("Name    : " + activePatient.getName() + "");
        outputArea.appendText("Age     : " + activePatient.getAge() + "");
        outputArea.appendText("Weight  : " + activePatient.getWeight() + " kg");
        outputArea.appendText("Height  : " + activePatient.getHeight() + " cm");
        outputArea.appendText(String.format(Locale.US, "BMI     : %.2f", activePatient.calculateBmi()));
        outputArea.appendText("History : " + activePatient.getMedicalHistory() + "");
    }
    private void showHealthCard() {
        if (activePatient == null) {
            outputArea.appendText("No active patient. Please register or select a patient first.");
            return;
        }
        activePatient.displayHealthCard();
        outputArea.appendText("=== COMPOSITION: HEALTH CARD ===");
        outputArea.appendText("Card Number : " + activePatient.getHealthCard().getCardNumber() + "");
        outputArea.appendText("Owner       : " + activePatient.getName() + "");
    }
    private void showDoctorPrograms() {
        outputArea.appendText("=== AGGREGATION: HEALTH PROGRAMS (Dr. " + doctor.getDoctorName() + ") ===");
        for (HealthProgram hp : doctor.getAssignedPrograms()) {
            outputArea.appendText("- " + hp.getProgramName() + " (" + hp.getDurationWeeks() + " weeks)");
        }
        outputArea.appendText("");
    }
    private void showConsultation() {
        if (activePatient == null) {
            outputArea.appendText("No active patient. Please register or select a patient first.");
            return;
        }
        String msg = doctor.consultPatient(activePatient);
        outputArea.appendText("=== ASSOCIATION: CONSULTATION ===" + msg + "");
    }
    private void saveToTextFile() {
        if (activePatient == null) {
            outputArea.appendText("No active patient to save. Register a patient first.");
            return;
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("astrava_patient.txt"))) {
            writer.write("ASTRAVA PATIENT RECORD");
            writer.newLine();
            writer.write("ID      : " + activePatient.getUserId());
            writer.newLine();
            writer.write("Name    : " + activePatient.getName());
            writer.newLine();
            writer.write("Age     : " + activePatient.getAge());
            writer.newLine();
            writer.write("Weight  : " + activePatient.getWeight() + " kg");
            writer.newLine();
            writer.write("Height  : " + activePatient.getHeight() + " cm");
            writer.newLine();
            writer.write(String.format(Locale.US, "BMI     : %.2f", activePatient.calculateBmi()));
            writer.newLine();
            writer.write("History : " + activePatient.getMedicalHistory());
            writer.newLine();
            outputArea.appendText("=== FILE I/O: SAVE TEXT ===Saved [" + activePatient.getUserId() + "] " + activePatient.getName() + " to astrava_patient.txt.");
        } catch (IOException e) {
            outputArea.appendText("Failed to save text file: " + e.getMessage() + "");
        }
    }
    private void readFromTextFile() {
        outputArea.appendText("=== FILE I/O: READ TEXT ===");
        try (BufferedReader reader = new BufferedReader(new FileReader("astrava_patient.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                outputArea.appendText(line + "");
            }
            outputArea.appendText("");
        } catch (IOException e) {
            outputArea.appendText("Failed to read text file (save first): " + e.getMessage() + "");
        }
    }
    private void serializePatient() {
        if (activePatient == null) {
            outputArea.appendText("No active patient to serialize. Register a patient first.");
            return;
        }
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream("patient.ser"))) {
            output.writeObject(activePatient);
            outputArea.appendText("=== SERIALIZATION ===Serialized [" + activePatient.getUserId() + "] " + activePatient.getName() + " to patient.ser.");
        } catch (IOException e) {
            outputArea.appendText("Serialization failed: " + e.getMessage() + "");
        }
    }
    private void deserializePatient() {
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream("patient.ser"))) {
            Patient loaded = (Patient) input.readObject();
            activePatient = loaded;
            boolean exists = false;
            for (int i = 0; i < patientList.size(); i++) {
                if (patientList.get(i).getUserId().equalsIgnoreCase(loaded.getUserId())) {
                    patientList.set(i, loaded);
                    exists = true;
                    break;
                }
            }
            if (!exists) {
                patientList.add(loaded);
            }
            bmiMap.put(loaded.getUserId(), loaded.calculateBmi());

            populateFormFromPatient(loaded);
            updateActiveSummary();

            outputArea.appendText("=== DESERIALIZATION === Loaded Patient from patient.ser:");
            outputArea.appendText("ID: " + loaded.getUserId() + " | Name: " + loaded.getName() + " | Card: " + loaded.getHealthCard().getCardNumber() + " | History: " + loaded.getMedicalHistory() + "");
        } catch (IOException | ClassNotFoundException e) {
            outputArea.appendText("Deserialization failed (serialize first): " + e.getMessage() + "");
        }
    }

    private Label boldLabel(String text, String color) {
        Label lbl = new Label(text);
        lbl.setStyle("-fx-font-weight: bold; -fx-text-fill: " + color + ";");
        return lbl;
    }

    private Label sectionLabel(String text, String color) {
        Label lbl = new Label(text);
        lbl.setStyle("-fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: " + color + ";");
        return lbl;
    }

    private Button styledButton(String text, String bg, String fg, String border) {
        Button btn = new Button(text);
        btn.setStyle(
            "-fx-background-color: " + bg + "; " +
            "-fx-text-fill: " + fg + "; " +
            "-fx-border-color: " + border + "; " +
            "-fx-border-radius: 4; " +
            "-fx-background-radius: 4; " +
            "-fx-cursor: hand;"
        );
        return btn;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
