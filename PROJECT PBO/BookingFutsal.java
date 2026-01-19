package model;

public class BookingFutsal extends DataBooking {

    public BookingFutsal(String nama, int jam) {
        super(nama, jam);
    }

    @Override
    public double hitungTotalBayar() {
        double total = hargaPerJam * jam;
        double diskon = 0;

        if (jam > 5) {
            diskon = 0.2 * total;
        } else if (jam >= 3) {
            diskon = 0.1 * total;
        }

        return total - diskon;
    }
}
