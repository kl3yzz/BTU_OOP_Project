package com.bank.app.people;
import com.bank.app.accounts.BankaHesabi;
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.accounts.YatirimHesabi;
import com.bank.app.cards.KrediKarti;
import java.util.ArrayList;
import java.util.Random;

public class Musteri extends Kisi {
    private String musteriNumarasi;
    private ArrayList<BankaHesabi> hesaplar;
    private ArrayList<KrediKarti> krediKartlari;

    public Musteri(String ad, String soyad, String email, int telefonNumarasi) {
        super(ad, soyad, email, telefonNumarasi);
        Random rnd = new Random();
        this.musteriNumarasi = "M" + (1000 + rnd.nextInt(9000)); // Rastgele numara
        this.hesaplar = new ArrayList<>();
        this.krediKartlari = new ArrayList<>();
    }

    // Hesap ekleme metodu
    public void hesapEkle(String tur, double bakiye) {
        if (tur.equalsIgnoreCase("Vadesiz")) {
            hesaplar.add(new VadesizHesap(bakiye));
        } else {
            hesaplar.add(new YatirimHesabi(bakiye));
        }
    }

    public void krediKartiEkle(double limit, double borc) {
        krediKartlari.add(new KrediKarti(limit, borc));
    }

    public ArrayList<BankaHesabi> getHesaplar() { return hesaplar; }
    public ArrayList<KrediKarti> getKrediKartlari() { return krediKartlari; }
}