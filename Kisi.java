package com.bank.app.people;

public class Kisi {
    private String ad;
    private String soyad;
    private String email;
    private int telefonNumarasi;

    // Kisi constructor - ortak ozellikler
    public Kisi(String ad, String soyad, String email, int telefonNumarasi) {
        this.ad = ad;
        this.soyad = soyad;
        this.email = email;
        this.telefonNumarasi = telefonNumarasi;
    }

    // Getter ve Setter metodlari
    public String getAd() { return ad; }
    public String getSoyad() { return soyad; }

    @Override
    public String toString() {
        return ad + " " + soyad;
    }
}