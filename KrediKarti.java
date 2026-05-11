package com.bank.app.cards;
import java.util.Random;

public class KrediKarti {
    private String kartNumarasi;
    private double limit;
    private double guncelBorc;

    public KrediKarti(double limit, double guncelBorc) {
        Random rnd = new Random();
        this.kartNumarasi = "4444" + (1000 + rnd.nextInt(9000));
        this.limit = limit;
        this.guncelBorc = guncelBorc;
    }

    public double getGuncelBorc() { return guncelBorc; }
    public void setGuncelBorc(double guncelBorc) { this.guncelBorc = guncelBorc; }
}