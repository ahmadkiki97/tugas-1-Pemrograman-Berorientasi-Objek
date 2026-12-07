public abstract class Barang implements OperasionalGudang {
    protected String kodeBarang;
    protected String namaBarang;
    protected int stok;
    private double hargaSatuan;

    public static int totalJenisBarang = 0;

    static {
        System.out.println("SISTEM INVENTORY GUDANG");

    }

    public Barang(String kodeBarang, String namaBarang, int stok, double hargaSatuan) {
        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;
        this.stok = stok;
        this.hargaSatuan = hargaSatuan;
        totalJenisBarang++;
    }

    public double getHargaSatuan() {
        return hargaSatuan;
    }

    public void setHargaSatuan(double hargaSatuan) {
        if (hargaSatuan > 0) {
            this.hargaSatuan = hargaSatuan;
        }
    }

    public double hitungNilaiAset() {
        return this.stok * this.hargaSatuan;
    }

    public abstract void cekStandarPenyimpanan();

    @Override
    public void tambahStok(int jumlah) {
        this.stok += jumlah;
        System.out.println("-> Stok " + this.namaBarang + " bertambah " + jumlah + " unit.");
    }

    @Override
    public void tambahStok(int jumlah, String nomorSuratJalan) {
        this.stok += jumlah;
        System.out.println(
                "-> [SJ: " + nomorSuratJalan + "] Stok " + this.namaBarang + " bertambah " + jumlah + " unit.");
    }

    @Override
    public boolean kurangiStok(int jumlah) {
        if (jumlah <= this.stok && jumlah > 0) {
            this.stok -= jumlah;
            return true;
        } else {
            System.out.println("-> GAGAL: Stok tidak mencukupi atau input tidak valid!");
            return false;
        }
    }

    public void tampilkanDetail() {
        System.out.println("Kode: " + kodeBarang + " | Nama: " + namaBarang +
                " | Stok: " + stok + " | Total Aset: Rp" + hitungNilaiAset());
    }
}
