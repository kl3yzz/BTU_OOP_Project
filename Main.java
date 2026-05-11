package com.bank.app.main;
import com.bank.app.people.Musteri;
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.cards.KrediKarti;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Banka Sistemi Baslatildi ---");

        // 1. Musteri olusturma (Kendi bilgilerini buraya yaz!)
        Musteri m1 = new Musteri("Ismail", "Seidametov", "ismail@btu.edu.tr", 2336085);

        // 2. Hesap acma
        m1.hesapEkle("Vadesiz", 5000.0);
        VadesizHesap h1 = (VadesizHesap) m1.getHesaplar().get(0);
        System.out.println("Hesap acildi. Bakiye: " + h1.getBakiye());

        // 3. Kredi karti tanimlama
        m1.krediKartiEkle(10000.0, 1500.0);
        KrediKarti k1 = m1.getKrediKartlari().get(0);

        // 4. Borc odeme testi
        h1.krediKartiBorcOdeme(k1, 500.0);
        System.out.println("Kalan borc: " + k1.getGuncelBorc());
        System.out.println("Kalan bakiye: " + h1.getBakiye());

        System.out.println("--- Islem Tamamlandi ---");
    }
}