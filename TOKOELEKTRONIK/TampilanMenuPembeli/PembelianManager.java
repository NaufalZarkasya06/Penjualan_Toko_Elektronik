package TampilanMenuPembeli;

import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class PembelianManager {

    // List pembelian saat ini
    public static List<Pembelian> listPembelian = new ArrayList<>();

    // List histori pembayaran
    public static List<Histori> listHistori = new ArrayList<>();

    // Tambah barang ke pembelian
    public static void tambahBarang(String nama, int harga) {
        listPembelian.add(new Pembelian(nama, harga));
    }

    // Hapus barang dari pembelian
    public static void hapusBarang(int index) {
        if (index >= 0 && index < listPembelian.size()) {
            listPembelian.remove(index);
        }
    }

    // Bersihkan semua pembelian
    public static void clear() {
        listPembelian.clear();
    }

    // Hitung total harga
    public static int getTotalHarga() {
        int total = 0;
        for (Pembelian p : listPembelian) {
            total += p.harga;
        }
        return total;
    }

    // DefaultTableModel untuk JTable
    public static DefaultTableModel getTableModel() {
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Nama Barang", "Harga"}, 0
        ) {
            public boolean isCellEditable(int row, int column) { return false; }
        };

        for (Pembelian p : listPembelian) {
            model.addRow(new Object[]{p.nama, p.harga});
        }

        return model;
    }

    // Simpan histori sebelum clear
    public static void simpanHistori() {
        Map<String, Integer> mapJumlah = new HashMap<>();
        Map<String, Integer> mapHarga = new HashMap<>();

        for (Pembelian p : listPembelian) {
            mapJumlah.put(p.nama, mapJumlah.getOrDefault(p.nama, 0) + 1);
            mapHarga.put(p.nama, mapHarga.getOrDefault(p.nama, 0) + p.harga);
        }

        for (String nama : mapJumlah.keySet()) {
            listHistori.add(new Histori(nama, mapJumlah.get(nama), mapHarga.get(nama)));
        }
    }

    // Kelas Pembelian
    public static class Pembelian {
        public String nama;
        public int harga;

        public Pembelian(String nama, int harga) {
            this.nama = nama;
            this.harga = harga;
        }
    }

    // Kelas Histori pembayaran
    public static class Histori {
        public String nama;
        public int jumlah;
        public int totalHarga;

        public Histori(String nama, int jumlah, int totalHarga) {
            this.nama = nama;
            this.jumlah = jumlah;
            this.totalHarga = totalHarga;
        }
    }
}
