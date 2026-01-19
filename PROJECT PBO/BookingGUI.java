import javax.swing.*;
import java.awt.event.*;
import java.text.DecimalFormat;
import java.util.ArrayList;

// PARENT CLASS
class DataBooking {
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

// CHILD CLASS
class BookingFutsal extends DataBooking {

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

// ================= GUI CLASS =================
public class BookingGUI extends JFrame {

    JTextField tfNama, tfJam;
    JTextArea areaOutput;
    JButton btnBooking;

    static ArrayList<DataBooking> daftarBooking = new ArrayList<>();
    DecimalFormat rupiah = new DecimalFormat("#,###");

    public BookingGUI() {
        setTitle("Aplikasi Booking Futsal");
        setSize(420, 500);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lblJudul = new JLabel("BOOKING LAPANGAN FUTSAL");
        lblJudul.setBounds(100, 10, 250, 25);
        add(lblJudul);

        JLabel lblNama = new JLabel("Nama Penyewa");
        lblNama.setBounds(20, 50, 120, 25);
        add(lblNama);

        tfNama = new JTextField();
        tfNama.setBounds(150, 50, 220, 25);
        add(tfNama);

        JLabel lblJam = new JLabel("Durasi (Jam)");
        lblJam.setBounds(20, 85, 120, 25);
        add(lblJam);

        tfJam = new JTextField();
        tfJam.setBounds(150, 85, 220, 25);
        add(tfJam);

        btnBooking = new JButton("Simpan Booking");
        btnBooking.setBounds(130, 120, 150, 30);
        add(btnBooking);

        areaOutput = new JTextArea();
        areaOutput.setEditable(false);

        JScrollPane scroll = new JScrollPane(areaOutput);
        scroll.setBounds(20, 170, 350, 270);
        add(scroll);

        btnBooking.addActionListener(e -> prosesBooking());
    }

    static double getPersenDiskon(int jam) {
        if (jam > 5) return 20;
        else if (jam >= 3) return 10;
        else return 0;
    }

    void prosesBooking() {
        try {
            String nama = tfNama.getText().trim();
            int jam = Integer.parseInt(tfJam.getText());

            if (nama.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Nama tidak boleh kosong!",
                        "Peringatan",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (jam <= 0) {
                throw new ArithmeticException("Durasi harus lebih dari 0 jam");
            }

            // POLYMORPHISM
            DataBooking booking = new BookingFutsal(nama, jam);
            daftarBooking.add(booking);

            tampilkanOutput();

            tfNama.setText("");
            tfJam.setText("");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Durasi harus berupa angka!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        } catch (ArithmeticException e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    void tampilkanOutput() {
        areaOutput.setText("");
        areaOutput.append("===== RIWAYAT BOOKING FUTSAL =====\n\n");

        int no = 1;
        for (DataBooking b : daftarBooking) {
            areaOutput.append("Booking ke-" + no++ + "\n");
            areaOutput.append("Nama     : " + b.getNama() + "\n");
            areaOutput.append("Durasi   : " + b.getJam() + " jam\n");
            areaOutput.append("Diskon   : " + getPersenDiskon(b.getJam()) + "%\n");
            areaOutput.append("Total    : Rp " + rupiah.format(b.hitungTotalBayar()) + "\n");
            areaOutput.append("---------------------------------\n");
        }
    }

    public static void main(String[] args) {
        new BookingGUI().setVisible(true);
    }
}
