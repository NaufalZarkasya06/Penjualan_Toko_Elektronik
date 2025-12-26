package TampilanMenuPembeli;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import Main.MainApp;
import TampilanMenuPenjual.BarangData;
import java.awt.*;

public class ListPembelianScene extends JPanel {

    private JTable table;
    private DefaultTableModel model;
    private JLabel totalLabel;
    private MainApp parent;

    public ListPembelianScene(MainApp parent) {
        this.parent = parent;

        setLayout(new BorderLayout(10,10));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

        // Header
        JLabel header = new JLabel("LIST PEMBELIAN", SwingConstants.CENTER);
        header.setFont(new Font("Times New Roman", Font.BOLD, 26));
        add(header, BorderLayout.NORTH);

        // Table model
        model = new DefaultTableModel(new String[]{"Nama Barang", "Harga"}, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        table.getTableHeader().setFont(new Font("Times New Roman", Font.BOLD, 18));
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Panel bawah
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(Color.WHITE);

        // Total harga
        JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        totalPanel.setBackground(Color.WHITE);
        totalPanel.add(new JLabel("Total Harga : "));
        totalLabel = new JLabel("Rp " + PembelianManager.getTotalHarga());
        totalLabel.setFont(new Font("Times New Roman", Font.BOLD, 18));
        totalPanel.add(totalLabel);

        // Tombol aksi
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        JButton btnKembali = new JButton("KEMBALI");
        JButton btnHapus = new JButton("HAPUS");
        JButton btnBayar = new JButton("BAYAR");
        JButton btnHistori = new JButton("HISTORI");

        buttonPanel.add(btnKembali);
        buttonPanel.add(btnHapus);
        buttonPanel.add(btnBayar);
        buttonPanel.add(btnHistori);

        bottomPanel.add(totalPanel, BorderLayout.NORTH);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        // Action tombol
        btnKembali.addActionListener(e -> parent.showScene("menuPembeli"));

        btnHapus.addActionListener(e -> hapusBarang());

        btnBayar.addActionListener(e -> bayarBarang());

        btnHistori.addActionListener(e -> tampilHistori());

        refreshTable();
    }

    // Refresh tabel & total harga
    public void refreshTable() {
        model.setRowCount(0);
        for (PembelianManager.Pembelian p : PembelianManager.listPembelian) {
            model.addRow(new Object[]{p.nama, p.harga});
        }
        totalLabel.setText("Rp " + PembelianManager.getTotalHarga());
    }

    // Hapus barang dari list pembelian
    private void hapusBarang() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih barang yang ingin dihapus!");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Apakah yakin ingin menghapus barang ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION);
        if (konfirmasi == JOptionPane.YES_OPTION) {
            String nama = PembelianManager.listPembelian.get(row).nama;

            // Hapus dari list pembelian
            PembelianManager.hapusBarang(row);

            // Kembalikan stok ke BarangData
            for (BarangData.Barang b : BarangData.listBarang) {
                if (b.nama.equals(nama)) {
                    b.stok++;
                    break;
                }
            }

            // Refresh semua tabel
            refreshTable();
            parent.menuPembeliScene.refreshTable();
            parent.penjualDashboardScene.refreshTable();
        }
    }

    // Bayar semua barang
    private void bayarBarang() {
        int total = PembelianManager.getTotalHarga();
        if (total == 0) {
            JOptionPane.showMessageDialog(this, "Belum ada barang untuk dibayar!");
            return;
        }

        // Simpan histori sebelum clear
        PembelianManager.simpanHistori();

        JOptionPane.showMessageDialog(this,
                "Total pembayaran: Rp " + total + "\nTerima kasih telah berbelanja!");

        // Bersihkan list pembelian
        PembelianManager.clear();

        // Refresh tabel
        refreshTable();

        parent.showScene("menuPembeli");
    }

    // Tampilkan histori pembayaran
    private void tampilHistori() {
        JFrame historiFrame = new JFrame("Histori Pembelian");
        historiFrame.setSize(500,400);
        historiFrame.setLocationRelativeTo(null);
        historiFrame.setLayout(new BorderLayout(10,10));

        // Table histori
        DefaultTableModel historiModel = new DefaultTableModel(
                new String[]{"Nama Barang", "Jumlah", "Harga Total"}, 0
        ) {
            public boolean isCellEditable(int row, int column) { return false; }
        };

        JTable historiTable = new JTable(historiModel);
        historiTable.setRowHeight(25);
        historiTable.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        historiTable.getTableHeader().setFont(new Font("Times New Roman", Font.BOLD, 16));

        for (PembelianManager.Histori h : PembelianManager.listHistori) {
            historiModel.addRow(new Object[]{h.nama, h.jumlah, h.totalHarga});
        }

        historiFrame.add(new JScrollPane(historiTable), BorderLayout.CENTER);

        // Tombol kembali
        JPanel bottomPanel = new JPanel();
        JButton btnKembali = new JButton("KEMBALI");
        bottomPanel.add(btnKembali);
        historiFrame.add(bottomPanel, BorderLayout.SOUTH);

        btnKembali.addActionListener(e -> historiFrame.dispose());

        historiFrame.setVisible(true);
    }
}
