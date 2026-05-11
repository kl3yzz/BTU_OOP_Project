package com.bank.app.accounts;
import com.bank.app.cards.KrediKarti;

public class VadesizHesap extends BankaHesabi {
    private String hesapTuru = "Vadesiz";

    public VadesizHesap(double bakiye) { super(bakiye); }

    // Para transferi metodu
    public void paraTransferi(BankaHesabi alici, double miktar) {
        if (this.getBakiye() >= miktar) {
            this.setBakiye(this.getBakiye() - miktar);
            alici.setBakiye(alici.getBakiye() + miktar);
            System.out.println("Transfer basarili!");
        } else {
            System.out.println("Yetersiz bakiye!");
        }
    }

    // Kart borcu odeme
    public void krediKartiBorcOdeme(KrediKarti kart, double miktar) {
        if (this.getBakiye() >= miktar) {
            this.setBakiye(this.getBakiye() - miktar);
            kart.setGuncelBorc(kart.getGuncelBorc() - miktar);
            System.out.println("Kart borcu odendi.");
        }
    }
}