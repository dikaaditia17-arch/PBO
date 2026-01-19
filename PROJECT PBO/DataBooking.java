package model;

public class DataBooking {
    protected String nama;
    protected int jam;
    protected double hargaPerJam = 140000;

    public DataBooking(String nama, int jam) {
        this.nama = nama;
        this.jam = jam;
    }

    public double hitungTotalBayar() {
        return hargaPerJam * jam;
    }

    public String getNama() {
        return nama;
    }

    public int getJam() {
        return jam;
    }
}
