package com.bank.app.accounts;
import java.util.Random;

public class BankaHesabi {
    private String iban;
    private double bakiye;

    public BankaHesabi(double bakiye) {
        Random rnd = new Random();
        this.iban = "TR" + (10000 + rnd.nextInt(90000));
        this.bakiye = bakiye;
    }

    public double getBakiye() { return bakiye; }
    public void setBakiye(double bakiye) { this.bakiye = bakiye; }
    public String getIban() { return iban; }
}