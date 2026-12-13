package com.mycompany.astrava;

import java.io.Serializable;

public class HealthCard implements Serializable {
    private static final long serialVersionUID = 1L;
    private String cardNumber;

    public HealthCard(String cardNumber) {
        this.cardNumber = cardNumber;
        System.out.println("Health Card with number " + cardNumber + " issued.");
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void displayCard() {
        System.out.println("=== ASTRAVA HEALTH CARD ===");
        System.out.println("Card Number : " + cardNumber);
    }
}
