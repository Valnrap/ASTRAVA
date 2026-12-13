package com.mycompany.astrava;

import java.util.ArrayList;
import java.util.List;

public class Doctor {
    private String doctorName;
    private String specialization;
    private List<HealthProgram> assignedPrograms;

    public Doctor(String doctorName, String specialization) {
        this.doctorName = doctorName;
        this.specialization = specialization;
        this.assignedPrograms = new ArrayList<>();
    }
    public String getDoctorName() {
        return doctorName;
    }
    public String getSpecialization() {
        return specialization;
    }
    public void addHealthProgram(HealthProgram program) {
        assignedPrograms.add(program);
    }
    public List<HealthProgram> getAssignedPrograms() {
        return assignedPrograms;
    }
    public String consultPatient(Patient patient) {
        String msg = "Dr. " + doctorName + " (" + specialization + ") is consulting patient " + patient.getName() + ".";
        System.out.println(msg);
        return msg;
    }
    public void updatePatientVitals(Patient patient, double newWeight, double newHeight) throws InvalidHealthDataException {
        if (newWeight <= 0 || newWeight > 500) {
            throw new InvalidHealthDataException(
                "Weight " + newWeight + " kg is not valid for " + patient.getName() + ". Must be between 1 and 500 kg."
            );
        }
        if (newHeight <= 0 || newHeight > 300) {
            throw new InvalidHealthDataException(
                "Height " + newHeight + " cm is not valid for " + patient.getName() + ". Must be between 1 and 300 cm."
            );
        }
        patient.setWeight(newWeight);
        patient.setHeight(newHeight);
        System.out.println("Dr. " + doctorName + " updated vitals for " + patient.getName());
    }
}
