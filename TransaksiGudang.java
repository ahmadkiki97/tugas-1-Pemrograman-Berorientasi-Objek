public class TransaksiGudang {
    public static void prosesDeliveryOrder(Barang barang, int qtyKeluar, String nomorDO) {
        System.out.println("\nMemproses Delivery Order (" + nomorDO + ")...");
        if (barang.kurangiStok(qtyKeluar)) {
            System.out.println("-> SUKSES DO: " + qtyKeluar + " unit " + barang.namaBarang + " telah dikeluarkan.");
            System.out.println("-> Sisa stok aktual di sistem: " + barang.stok + " unit.");
        }
    }
}