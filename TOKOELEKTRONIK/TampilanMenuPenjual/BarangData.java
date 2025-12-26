package TampilanMenuPenjual;

import java.util.ArrayList;
import java.util.List;

public class BarangData {
    public static List<Barang> listBarang = new ArrayList<>();

    static {
        listBarang.add(new Barang("AC", 3500000, 10));
        listBarang.add(new Barang("TV", 4500000, 7));
        listBarang.add(new Barang("Lampu", 50000, 30));
    }

    public static class Barang {
        public String nama;
        public int harga;
        public int stok;

        public Barang(String nama, int harga, int stok) {
            this.nama = nama;
            this.harga = harga;
            this.stok = stok;
        }
    }
}
