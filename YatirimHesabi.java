package com.bank.app.accounts;

public class YatirimHesabi extends BankaHesabi {
    private String hesapTuru = "Yatirim";

    public YatirimHesabi(double bakiye) { super(bakiye); }

    public void paraEkle(double miktar) {
        setBakiye(getBakiye() + miktar);
    }

    public void paraCek(double miktar) {
        if (getBakiye() >= miktar) {
            setBakiye(getBakiye() - miktar);
        }
    }
}