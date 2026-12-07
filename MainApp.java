import java.util.ArrayList;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Barang> daftarBarang = new ArrayList<>();

        daftarBarang.add(new BarangElektronik("EL-001", "printer", 15, 25000, 12));
        daftarBarang.add(new BarangKimia("CH-002", "Tinner Industrial 20L", 40, 45000, "Flammable"));

        boolean berjalan = true;

        while (berjalan) {
            System.out.println("\n==========================================");
            System.out.println("   SISTEM MANAJEMEN INVENTARIS GUDANG     ");
            System.out.println("   Total Jenis Item Terdaftar: " + Barang.totalJenisBarang);
            System.out.println("==========================================");
            System.out.println("1. Laporan Stock Opname & Audit SOP (Polymorphism)");
            System.out.println("2. Barang Masuk (Inbound / Surat Jalan)");
            System.out.println("3. Barang Keluar (Outbound / Delivery Order)");
            System.out.println("4. Tambah Stock Baru");
            System.out.println("5. Keluar Aplikasi");
            System.out.print("Pilih menu [1-5]: ");

            int pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.println("\n--- LAPORAN STOCK OPNAME & AUDIT SOP GUDANG ---");
                    for (Barang b : daftarBarang) {
                        b.tampilkanDetail();
                        b.cekStandarPenyimpanan();

                        if (b instanceof BarangElektronik) {
                            BarangElektronik be = (BarangElektronik) b;
                            be.infoGaransiVendor();
                        } else if (b instanceof BarangKimia) {
                            BarangKimia bk = (BarangKimia) b;
                            bk.tampilkanProsedurAPD();
                        }
                        System.out.println("------------------------------------------");
                    }
                    break;

                case 2:
                    System.out.print("Masukkan Kode Barang: ");
                    String kodeIn = input.nextLine();
                    Barang barangIn = cariBarang(daftarBarang, kodeIn);

                    if (barangIn == null) {
                        System.out.println("Barang tidak ditemukan!");
                        break;
                    }

                    System.out.print("Jumlah Masuk: ");
                    int qtyIn = input.nextInt();
                    input.nextLine();
                    System.out.print("Nomor Surat Jalan (Kosongkan jika tanpa SJ): ");
                    String noSJ = input.nextLine();

                    if (noSJ.isEmpty()) {
                        barangIn.tambahStok(qtyIn);
                    } else {
                        barangIn.tambahStok(qtyIn, noSJ);
                    }
                    break;

                case 3:
                    System.out.print("Masukkan Kode Barang: ");
                    String kodeOut = input.nextLine();
                    Barang barangOut = cariBarang(daftarBarang, kodeOut);

                    if (barangOut == null) {
                        System.out.println("Barang tidak ditemukan!");
                        break;
                    }

                    System.out.print("Nomor Delivery Order (DO): ");
                    String noDO = input.nextLine();
                    System.out.print("Jumlah Keluar: ");
                    int qtyOut = input.nextInt();

                    TransaksiGudang.prosesDeliveryOrder(barangOut, qtyOut, noDO);
                    break;

                case 4:
                    System.out.println("Jenis Barang: 1. Elektronik | 2. Kimia/B3");
                    System.out.print("Pilih jenis: ");
                    int jenis = input.nextInt();
                    input.nextLine();

                    System.out.print("Kode Barang: ");
                    String kodeBaru = input.nextLine();
                    System.out.print("Nama Barang: ");
                    String namaBaru = input.nextLine();
                    System.out.print("Stok Awal: ");
                    int stokBaru = input.nextInt();
                    System.out.print("Harga Satuan: ");
                    double hargaBaru = input.nextDouble();
                    input.nextLine();

                    if (jenis == 1) {
                        System.out.print("Masa Garansi (bulan): ");
                        int garansi = input.nextInt();
                        daftarBarang.add(new BarangElektronik(kodeBaru, namaBaru, stokBaru, hargaBaru, garansi));
                        System.out.println("-> SKU Elektronik berhasil ditambahkan!");
                    } else if (jenis == 2) {
                        System.out.print("Tingkat Bahaya (Hazard): ");
                        String hazard = input.nextLine();
                        daftarBarang.add(new BarangKimia(kodeBaru, namaBaru, stokBaru, hargaBaru, hazard));
                        System.out.println("-> SKU Kimia berhasil ditambahkan!");
                    } else {
                        System.out.println("-> Jenis tidak valid (Class Barang bersifat abstract, pilih 1 atau 2).");
                    }
                    break;

                case 5:
                    System.out.println("Menutup sistem gudang. Terima kasih!");
                    berjalan = false;
                    break;

                default:
                    System.out.println("Pilihan tidak valid, silakan coba lagi.");
                    continue;
            }
        }
        input.close();
    }

    private static Barang cariBarang(ArrayList<Barang> list, String kode) {
        for (Barang b : list) {
            if (b.kodeBarang.equalsIgnoreCase(kode)) {
                return b;
            }
        }
        return null;
    }
}
