import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GoDriveRentalSystem rental = new GoDriveRentalSystem();

        rental.tambahKendaraan(new Mobil("MBL01", "Toyota Avanza", 350000, 7));
        rental.tambahKendaraan(new Mobil("MBL02", "Daihatsu Sigra", 300000, 7));
        rental.tambahKendaraan(new Mobil("MBL03", "Honda Brio", 280000, 5));

        rental.tambahKendaraan(new Motor("MTR01", "Honda Vario", 80000, "Matik"));
        rental.tambahKendaraan(new Motor("MTR02", "Yamaha NMAX", 100000, "Matik"));
        rental.tambahKendaraan(new Motor("MTR03", "Kawasaki KLX", 90000, "Manual"));

        int pilihan;

        do {
            System.out.println("\n====== MENU GO DRIVE RENTAL SYSTEM ======");
            System.out.println("1. Tambah Kendaraan");
            System.out.println("2. Tampilkan Daftar Armada");
            System.out.println("3. Sewa Kendaraan");
            System.out.println("4. Kembalikan Kendaraan");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:
                    System.out.print("Masukkan jenis kendaraan (mobil/motor): ");
                    String jenis = input.nextLine();

                    System.out.print("Masukkan kode kendaraan: ");
                    String kode = input.nextLine();

                    System.out.print("Masukkan nama kendaraan: ");
                    String nama = input.nextLine();

                    System.out.print("Masukkan harga sewa per hari: ");
                    double harga = input.nextDouble();
                    input.nextLine();

                    if (jenis.equalsIgnoreCase("mobil")) {

                        System.out.print("Masukkan kapasitas kursi: ");
                        int kursi = input.nextInt();
                        input.nextLine();

                        rental.tambahKendaraan(
                                new Mobil(kode, nama, harga, kursi));

                    } else if (jenis.equalsIgnoreCase("motor")) {

                        System.out.print("Masukkan jenis transmisi: ");
                        String transmisi = input.nextLine();

                        rental.tambahKendaraan(
                                new Motor(kode, nama, harga, transmisi));
                    }
                    break;

                case 2:
                    rental.tampilkanDaftarKendaraan();
                    break;

                case 3:
                    try {

                        System.out.print("Masukkan kode kendaraan yang ingin disewa: ");
                        String kodeSewa = input.nextLine();
                        System.out.print("Masukkan durasi sewa (dalam hari): ");
                        int lama = input.nextInt();
                        input.nextLine();
                        System.out.print("Apakah Anda Member VIP? (y/n): ");

                        char vipInput = input.next().charAt(0);
                        boolean vip = (vipInput == 'y' || vipInput == 'Y');
                        rental.sewaKendaraan(kodeSewa, lama, vip);
                    } catch (KendaraanTidakTersediaException e) {
                        System.out.println("Exception in thread \"main\" "
                                + e.getClass().getSimpleName()
                                + ": " + e.getMessage()
                    );
                }
                    break;

                case 4:
                    System.out.print("Masukkan kode kendaraan yang ingin dikembalikan: ");
                    String kodeKembali = input.nextLine();
                    rental.kembalikanKendaraan(kodeKembali);
                    break;

                case 5:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Menu tidak tersedia!");
            }
        } while (pilihan != 5);
        input.close();
    }
}