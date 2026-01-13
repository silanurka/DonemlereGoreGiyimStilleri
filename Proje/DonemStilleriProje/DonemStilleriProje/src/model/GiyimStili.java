package model;

import enums.renk;
import enums.mevsim;

public abstract class GiyimStili {

    private String donem;
    private String genelOzellik;
    private renk renk;
    private mevsim mevsim;

    public GiyimStili(String donem, String genelOzellik, renk renk, mevsim mevsim) {
        this.donem = donem;
        this.genelOzellik = genelOzellik;
        this.renk = renk;
        this.mevsim = mevsim;
    }

    public String getDonem() {
        return donem;
    }

    public String getGenelOzellik() {
        return genelOzellik;
    }

    public renk getRenk() {
        return renk;
    }

    public mevsim getMevsim() {
        return mevsim;
    }

    public abstract void stilAcikla();

    // Overloading
    public void stilAcikla(String detay) {
        System.out.println(detay);
    }

    public void stilAcikla(int yil) {
        System.out.println("Bu stil " + yil + " yılına aittir.");
    }
    // enum bilgilerini yazdıran metot
    public void detayYazdir() {
        System.out.println("Ana renk: " + renk);
        System.out.println("Mevsim: " + mevsim);
    }

}
