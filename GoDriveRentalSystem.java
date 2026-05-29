import java.util.ArrayList;

public class GoDriveRentalSystem {
    private ArrayList<Kendaraan> daftarKendaraan = new ArrayList<>();
    public void tambahKendaraan(Kendaraan k) {
        daftarKendaraan.add(k);

        System.out.println("[INFO] Kendaraan berhasil ditambahkan: "
                + k.getNamaKendaraan()
                + " (" + k.getKodeKendaraan() + ")");
    }
    public void tampilkanDaftarKendaraan() {
        System.out.println("\n=== DAFTAR ARMADA GODRIVE ===");

        int no = 1;

        for (Kendaraan k : daftarKendaraan) {
            System.out.print(no + ". ");
            k.tampilInfo();
            no++;
        }
    }
    public void sewaKendaraan(String kode, int lamaSewa, boolean vip)
            throws KendaraanTidakTersediaException {

        for (Kendaraan k : daftarKendaraan) {
            if (k.getKodeKendaraan().equalsIgnoreCase(kode)) {
                if (!k.isTersedia()) {
                    throw new KendaraanTidakTersediaException(
                            "Kendaraan dengan kode " + kode
                            + " gagal disewa. \nAlasan: Kendaraan sedang disewa!");
                }
                k.setTersedia(false);
                double total = k.hitungBiayaDasar(lamaSewa);
                double diskon = 0;

                System.out.println("\n=== TRANSAKSI SEWA GODRIVE ===");
                System.out.println("Kendaraan Berhasil Disewa!");
                System.out.println("Unit        : "
                        + k.getNamaKendaraan()
                        + " (" + k.getKodeKendaraan() + ")");
                System.out.println("Lama Sewa   : " + lamaSewa + " hari");
                System.out.println("Biaya Dasar : Rp "
                        + String.format("%,.0f", total));

                if (k instanceof Mobil) {
                    Mobil m = (Mobil) k;
                    if (m.getJumlahKursi() > 5) {
                        System.out.println("Tambahan Kursi (>5): Rp 50,000");
                    }
                }
                if (vip) {
                    diskon = total * 0.10;
                    System.out.println("Diskon Member VIP (10%): -Rp "
                            + String.format("%,.0f", diskon));
                }
                total -= diskon;

                System.out.println("------------------------------------");
                System.out.println("TOTAL BIAYA AKHIR: Rp "
                        + String.format("%,.0f", total));
                return;
            }
        }
        throw new KendaraanTidakTersediaException(
                "Kendaraan dengan kode " + kode
                + " gagal disewa. \nAlasan: Kendaraan tidak ditemukan!");
    }
    public void kembalikanKendaraan(String kode) {
        for (Kendaraan k : daftarKendaraan) {
            if (k.getKodeKendaraan().equalsIgnoreCase(kode)) {
                k.setTersedia(true);
                System.out.println("[INFO] Kendaraan "
                        + k.getNamaKendaraan()
                        + " (" + k.getKodeKendaraan()
                        + ") berhasil dikembalikan. Status: Tersedia.");
                return;
            }
        }
        System.out.println("Kode kendaraan tidak ditemukan!");
    }
}