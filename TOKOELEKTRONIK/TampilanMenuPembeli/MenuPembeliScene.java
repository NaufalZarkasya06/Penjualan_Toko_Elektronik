package TampilanMenuPembeli;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import Main.MainApp;
import TampilanMenuPenjual.BarangData;
import Login.Akun; // pastikan class Akun ada
import java.awt.*;

public class MenuPembeliScene extends JPanel {

    private JTable table;
    private DefaultTableModel model;
    private MainApp parent;

    private Akun akunPembeli; // akun yang login
    private JLabel saldoLabel; // label untuk menampilkan saldo

    public MenuPembeliScene(MainApp parent) {
        this.parent = parent;

        setLayout(new BorderLayout(10,10));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

        // Header & saldo
        JLabel header = new JLabel("PILIH BARANG", SwingConstants.CENTER);
        header.setFont(new Font("Times New Roman", Font.BOLD, 26));

        saldoLabel = new JLabel("Saldo: Rp 0", SwingConstants.CENTER);
        saldoLabel.setFont(new Font("Times New Roman", Font.BOLD, 18));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(header, BorderLayout.NORTH);
        topPanel.add(saldoLabel, BorderLayout.SOUTH);
        add(topPanel, BorderLayout.NORTH);

        // Tabel barang
        model = new DefaultTableModel(
                new String[]{"Nama Barang", "Stok", "Harga"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        table.getTableHeader().setFont(new Font("Times New Roman", Font.BOLD, 18));

        add(new JScrollPane(table), BorderLayout.CENTER);

        // Panel tombol bawah
        JPanel panelBtn = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panelBtn.setBackground(Color.WHITE);

        JButton btnKembali = new JButton("KEMBALI");
        JButton btnBeli = new JButton("TAMBAH KE PEMBELIAN");
        JButton btnLihat = new JButton("LIST PEMBELIAN");

        panelBtn.add(btnKembali);
        panelBtn.add(btnBeli);
        panelBtn.add(btnLihat);

        add(panelBtn, BorderLayout.SOUTH);

        // Action tombol
        btnKembali.addActionListener(e -> parent.showScene("login"));
        btnLihat.addActionListener(e -> parent.showScene("listPembelian"));
        btnBeli.addActionListener(e -> tambahBarang());

        refreshTable();
    }

    // Set akun pembeli setelah login
    public void setAkunPembeli(Akun akun) {
        this.akunPembeli = akun;
        updateSaldo();
    }

    // Refresh tampilan saldo
    public void updateSaldo() {
        if (akunPembeli != null) {
            saldoLabel.setText("Saldo: Rp " + akunPembeli.getSaldo());
        }
    }


    // Refresh tabel barang
    public void refreshTable() {
        model.setRowCount(0);
        for (BarangData.Barang b : BarangData.listBarang) {
            model.addRow(new Object[]{b.nama, b.stok, b.harga});
        }
    }

    // Tambah barang ke pembelian
    private void tambahBarang() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih barang terlebih dahulu!");
            return;
        }

        String nama = model.getValueAt(row, 0).toString();
        int stok = (int) model.getValueAt(row, 1);
        int harga = (int) model.getValueAt(row, 2);

        if (stok <= 0) {
            JOptionPane.showMessageDialog(this, "Stok habis!");
            return;
        }

        if (akunPembeli.getSaldo() < harga) {
            JOptionPane.showMessageDialog(this, "Saldo tidak cukup!");
            return;
        }

        // Kurangi stok di tabel pembeli
        model.setValueAt(stok - 1, row, 1);

        // Kurangi stok di penjual
        for (BarangData.Barang b : BarangData.listBarang) {
            if (b.nama.equals(nama)) {
                b.stok--;
                break;
            }
        }

        // Kurangi saldo pembeli
        akunPembeli.kurangiSaldo(harga);
        updateSaldo();

        // Tambahkan ke list pembelian
        PembelianManager.tambahBarang(nama, harga);

        // Refresh tampilan ListPembelianScene dan PenjualDashboardScene
        parent.listPembelianScene.refreshTable();
        parent.penjualDashboardScene.refreshTable();

        JOptionPane.showMessageDialog(this, "Barang ditambahkan ke list pembelian");
    }
}
