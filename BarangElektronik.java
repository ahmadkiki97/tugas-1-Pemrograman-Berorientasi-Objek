public class BarangElektronik extends Barang {
    private int masaGaransiBulan;

    public BarangElektronik(String kodeBarang, String namaBarang, int stok, double hargaSatuan, int masaGaransiBulan) {
        super(kodeBarang, namaBarang, stok, hargaSatuan);
        this.masaGaransiBulan = masaGaransiBulan;
    }

    @Override
    public void cekStandarPenyimpanan() {
        System.out.println("   [SOP Rak] Simpan di area kering, suhu ruang 18-25°C, hindari kelembapan.");
    }

    public void infoGaransiVendor() {
        System.out.println("   [Garansi] Klaim garansi berlaku " + masaGaransiBulan + " bulan sejak tanggal invoice.");
    }

    @Override
    public void tampilkanDetail() {
        System.out.println("[ELEKTRONIK] Kode: " + kodeBarang + " | Nama: " + namaBarang +
                " | Stok: " + stok + " | Garansi: " + masaGaransiBulan + " bulan" +
                " | Total Aset: Rp" + hitungNilaiAset());
    }
}
