public class BarangKimia extends Barang {
    private String tingkatBahaya;

    public BarangKimia(String kodeBarang, String namaBarang, int stok, double hargaSatuan, String tingkatBahaya) {
        super(kodeBarang, namaBarang, stok, hargaSatuan);
        this.tingkatBahaya = tingkatBahaya;
    }

    @Override
    public void cekStandarPenyimpanan() {
        System.out.println("   [SOP Rak] Wajib simpan di Gudang B3 terpisah dengan ventilasi");
    }

    public void tampilkanProsedurAPD() {
        System.out.println("   [K3 / MSDS] Kategori " + tingkatBahaya
                + ": Operator wajib pakai sarung tangan & masker respirator.");
    }

    @Override
    public void tampilkanDetail() {
        System.out.println("[KIMIA/B3]   Kode: " + kodeBarang + " | Nama: " + namaBarang +
                " | Stok: " + stok + " | Hazard: " + tingkatBahaya +
                " | Total Aset: Rp" + hitungNilaiAset());
    }
}