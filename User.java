package com.mycompany.astrava;

import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    protected String userId;
    protected String name;
    protected int age;
    protected double weight;
    protected double height;
    private final HealthCard healthCard;

    public User(String userId, String name, int age, double weight, double height) throws InvalidHealthDataException {
        if (userId == null || userId.trim().isEmpty()) {
            throw new InvalidHealthDataException("Patient ID cannot be empty.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidHealthDataException("Name cannot be empty.");
        }
        if (age <= 0 || age > 150) {
            throw new InvalidHealthDataException("Age " + age + " is invalid. Must be between 1 and 150.");
        }
        if (weight <= 0 || weight > 500) {
            throw new InvalidHealthDataException("Weight " + weight + " kg is invalid. Must be between 1 and 500 kg.");
        }
        if (height <= 0 || height > 300) {
            throw new InvalidHealthDataException("Height " + height + " cm is invalid. Must be between 1 and 300 cm.");
        }
        this.userId = userId.trim();
        this.name = name.trim();
        this.age = age;
        this.weight = weight;
        this.height = height;
        this.healthCard = new HealthCard("AST-" + this.userId);
    }
    public String getUserId() {
        return userId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) throws InvalidHealthDataException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidHealthDataException("Name cannot be empty.");
        }
        this.name = name.trim();
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) throws InvalidHealthDataException {
        if (age <= 0 || age > 150) {
            throw new InvalidHealthDataException("Age " + age + " is invalid. Must be between 1 and 150.");
        }
        this.age = age;
    }
    public double getWeight() {
        return weight;
    }
    public void setWeight(double weight) throws InvalidHealthDataException {
        if (weight <= 0 || weight > 500) {
            throw new InvalidHealthDataException("Weight " + weight + " kg is invalid. Must be between 1 and 500 kg.");
        }
        this.weight = weight;
    }
    public double getHeight() {
        return height;
    }
    public void setHeight(double height) throws InvalidHealthDataException {
        if (height <= 0 || height > 300) {
            throw new InvalidHealthDataException("Height " + height + " cm is invalid. Must be between 1 and 300 cm.");
        }
        this.height = height;
    }
    public HealthCard getHealthCard() {
        return healthCard;
    }
    public double calculateBmi() {
        if (height <= 0) {
            return 0.0;
        }
        double heightMeters = height / 100.0;
        return weight / (heightMeters * heightMeters);
    }
    public void displayHealthCard() {
        healthCard.displayCard();
    }
    public void displayHealthProfile() {
        System.out.println("User ID : " + userId);
        System.out.println("Name    : " + name);
        System.out.println("Age     : " + age);
        System.out.println("Weight  : " + weight + " kg");
        System.out.println("Height  : " + height + " cm");
        System.out.printf("BMI     : %.2f%n", calculateBmi());
    }
}
