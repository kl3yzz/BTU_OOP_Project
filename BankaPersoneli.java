package com.bank.app.people;
import java.util.ArrayList;
import java.util.Random;

public class BankaPersoneli extends Kisi {
    private String personelID;
    private ArrayList<Musteri> musteriler;

    public BankaPersoneli(String ad, String soyad, String email, int telefonNumarasi) {
        super(ad, soyad, email, telefonNumarasi);
        Random rnd = new Random();
        this.personelID = "P" + (100 + rnd.nextInt(900));
        this.musteriler = new ArrayList<>();
    }

    public ArrayList<Musteri> getMusteriler() { return musteriler; }
}