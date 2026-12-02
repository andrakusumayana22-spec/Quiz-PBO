import java.util.Scanner;

class Kendaraan {
    private String merk;
    private String model;
    private String nomorPlat;
    private int hargaSewa;

    Kendaraan(String merk, String model, String nomorPlat, int hargaSewa) {
        this.merk = merk;
        this.model = model;
        this.nomorPlat = nomorPlat;
        this.hargaSewa = hargaSewa;
    }

    String getMerk() {
        return merk;
    }

    String getModel() {
        return model;
    }

    void setHargaSewa(int hargaSewa) {
        this.hargaSewa = hargaSewa;
    }

    void tampilkanInfo() {
        System.out.println("Merk        : " + merk);
        System.out.println("Model       : " + model);
        System.out.println("Nomor Plat  : " + nomorPlat);
        System.out.println("Harga Sewa  : Rp" + hargaSewa + " / hari");
    }

    void tampilkanInfo(String tambahan) {
        tampilkanInfo();
        System.out.println("Catatan     : " + tambahan);
    }

    void tampilkanKarakteristik() {
        System.out.println("Kendaraan ini dapat disewa.");
    }
}

class Mobil extends Kendaraan {

    Mobil(String merk, String model, String nomorPlat, int hargaSewa) {
        super(merk, model, nomorPlat, hargaSewa);
    }

    @Override
    void tampilkanKarakteristik() {
        System.out.println("Mobil cocok digunakan untuk perjalanan bersama.");
    }
}

class Motor extends Kendaraan {

    Motor(String merk, String model, String nomorPlat, int hargaSewa) {
        super(merk, model, nomorPlat, hargaSewa);
    }

    @Override
    void tampilkanKarakteristik() {
        System.out.println("Motor cocok digunakan untuk perjalanan yang praktis.");
    }
}

class Pelanggan {
    private String nama;
    private String noHp;
    private int umur;

    Pelanggan(String nama, String noHp, int umur) {
        this.nama = nama;
        this.noHp = noHp;
        this.umur = umur;
    }

    void tampilkanData() {
        System.out.println("Nama        : " + nama);
        System.out.println("No. HP      : " + noHp);
        System.out.println("Umur        : " + umur + " tahun");
    }

    void checkAge() {
        if (umur < 17) {
            throw new ArithmeticException(
                "Pelanggan harus berusia minimal 17 tahun."
            );
        } else {
            System.out.println("Pelanggan memenuhi batas umur.");
        }
    }

    void sewa(Kendaraan kendaraan) {
        System.out.println(
            nama + " menyewa " +
            kendaraan.getMerk() + " " +
            kendaraan.getModel()
        );
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            Mobil mobil = new Mobil(
                "Toyota",
                "Avanza",
                "DK 1234 AB",
                350000
            );

            Motor motor = new Motor(
                "Honda",
                "Scoopy",
                "DK 5678 CD",
                100000
            );

            System.out.println("RENTAL KENDARAAN");

            System.out.print("Masukkan nama pelanggan: ");
            String nama = input.nextLine();

            System.out.print("Masukkan No. HP: ");
            String noHp = input.nextLine();

            System.out.print("Masukkan umur: ");
            int umur = input.nextInt();

            Pelanggan pelanggan = new Pelanggan(nama, noHp, umur);

            System.out.println("\nDATA PELANGGAN");
            pelanggan.tampilkanData();

            pelanggan.checkAge();

            System.out.println("\nPILIH KENDARAAN");
            System.out.println("1. Mobil");
            System.out.println("2. Motor");

            System.out.print("Masukkan pilihan: ");
            int pilihan = input.nextInt();

            if (pilihan == 1) {
                System.out.println("\nINFO MOBIL");
                mobil.tampilkanInfo();

                System.out.println("\nPELANGGAN MENYEWA");
                pelanggan.sewa(mobil);

            } else if (pilihan == 2) {
                System.out.println("\nINFO MOTOR");
                motor.tampilkanInfo("Helm disediakan");

                System.out.println("\nPELANGGAN MENYEWA");
                pelanggan.sewa(motor);

            } else {
                System.out.println("Pilihan kendaraan tidak tersedia.");
            }

        } catch (ArithmeticException e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: Input harus berupa angka.");

        } finally {
            System.out.println("\nProgram selesai dijalankan.");
            input.close();
        }
    }
}