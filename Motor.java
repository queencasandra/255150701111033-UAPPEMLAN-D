public class Motor extends Kendaraan {

    private String jenisTransmisi;
    public Motor(String kode, String nama, double harga, String jenisTransmisi) {
        super(kode, nama, harga);
        this.jenisTransmisi = jenisTransmisi;
    }
    public String getJenisTransmisi() {
        return jenisTransmisi;
    }
    public void setJenisTransmisi(String jenisTransmisi) {
        this.jenisTransmisi = jenisTransmisi;
    }
    @Override
    public void tampilInfo() {
        System.out.println(
                "[MOTOR] Kode: " + getKodeKendaraan()
                + " | Nama: " + getNamaKendaraan()
                + " | Transmisi: " + jenisTransmisi
                + " | Tarif: Rp" + String.format("%,.0f", getHargaSewaPerHari()) + "/hari"
                + " | Status: " + (isTersedia() ? "Tersedia" : "Disewa")
        );
    }
    @Override
    public double hitungBiayaDasar(int lamaSewa) {
        double total = super.hitungBiayaDasar(lamaSewa);
        if (jenisTransmisi.equalsIgnoreCase("matik")) {
            total += (10000 * lamaSewa);
        }
        return total;
    }
}