public interface OperasionalGudang {
    void tambahStok(int jumlah);

    void tambahStok(int jumlah, String nomorSuratJalan);

    boolean kurangiStok(int jumlah);
}
