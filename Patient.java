package com.mycompany.astrava;

public class Patient extends User {
    private static final long serialVersionUID = 1L;

    private String medicalHistory;

    public Patient(String userId, String name, int age, double weight, double height, String medicalHistory)
            throws InvalidHealthDataException {
        super(userId, name, age, weight, height);
        this.medicalHistory = (medicalHistory == null || medicalHistory.trim().isEmpty())
                ? "None"
                : medicalHistory.trim();
    }
    public String getMedicalHistory() {
        return medicalHistory;
    }
    public void setMedicalHistory(String medicalHistory) {
        this.medicalHistory = (medicalHistory == null || medicalHistory.trim().isEmpty())
                ? "None"
                : medicalHistory.trim();
    }
    @Override
    public void displayHealthProfile() {
        System.out.println("User ID         : " + userId);
        System.out.println("Name            : " + name);
        System.out.println("Age             : " + age);
        System.out.println("Weight          : " + weight + " kg");
        System.out.println("Height          : " + height + " cm");
        System.out.printf("BMI             : %.2f%n", calculateBmi());
        System.out.println("Medical History : " + medicalHistory);
    }
}
