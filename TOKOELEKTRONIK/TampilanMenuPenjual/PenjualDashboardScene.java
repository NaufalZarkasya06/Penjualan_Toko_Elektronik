package TampilanMenuPenjual;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import Main.MainApp;
import TampilanMenuPembeli.PembelianManager;
import java.awt.*;

public class PenjualDashboardScene extends JPanel {

    private DefaultTableModel tableModel;
    private JTable table;

    public PenjualDashboardScene(MainApp parent) {

        setLayout(new BorderLayout());

        JLabel title = new JLabel("DAFTAR BARANG TOKO", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        String[] kolom = {"Nama Barang", "Harga", "Stok"};
        tableModel = new DefaultTableModel(kolom, 0);
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        JTextField txtNama = new JTextField(10);
        JTextField txtHarga = new JTextField(7);
        JTextField txtStok = new JTextField(5);

        JButton btnTambah = new JButton("Tambah Barang");
        JButton btnHapus = new JButton("Hapus");
        JButton btnHistori = new JButton("Histori"); // Tombol histori baru
        JButton btnLogout = new JButton("Logout");

        bottom.add(new JLabel("Nama"));
        bottom.add(txtNama);
        bottom.add(new JLabel("Harga"));
        bottom.add(txtHarga);
        bottom.add(new JLabel("Stok"));
        bottom.add(txtStok);
        bottom.add(btnTambah);
        bottom.add(btnHapus);
        bottom.add(btnHistori); // di antara Hapus dan Logout
        bottom.add(btnLogout);

        add(bottom, BorderLayout.SOUTH);

        // Tombol Logout → kembali ke login
        btnLogout.addActionListener(e -> parent.showScene("login"));

        // Tombol Histori → menampilkan histori pembelian
        btnHistori.addActionListener(e -> tampilHistori());

        // Tambah Barang
        btnTambah.addActionListener(e -> {
            try {
                String nama = txtNama.getText().trim();
                int harga = Integer.parseInt(txtHarga.getText());
                int stok = Integer.parseInt(txtStok.getText());

                if (nama.isEmpty() || stok <= 0) {
                    JOptionPane.showMessageDialog(this, "Data tidak valid");
                    return;
                }

                BarangData.listBarang.add(new BarangData.Barang(nama, harga, stok));
                refreshTable();
                parent.menuPembeliScene.refreshTable(); // sinkron ke pembeli

                txtNama.setText("");
                txtHarga.setText("");
                txtStok.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Harga dan stok harus angka");
            }
        });

        // Hapus Barang
        btnHapus.addActionListener(e -> {
            int[] selectedRows = table.getSelectedRows();
            if (selectedRows.length == 0) {
                JOptionPane.showMessageDialog(this, "Pilih barang yang ingin dihapus");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Yakin ingin menghapus " + selectedRows.length + " barang?",
                    "Konfirmasi",
                    JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                for (int i = selectedRows.length - 1; i >= 0; i--) {
                    BarangData.listBarang.remove(selectedRows[i]);
                }
                refreshTable();
                parent.menuPembeliScene.refreshTable(); // sinkron ke pembeli
            }
        });

        // Refresh awal tabel
        refreshTable();
    }

    // Refresh tabel stok
    public void refreshTable() {
        tableModel.setRowCount(0);
        for (BarangData.Barang b : BarangData.listBarang) {
            tableModel.addRow(new Object[]{b.nama, b.harga, b.stok});
        }
    }

    // Tampilkan histori pembelian
    private void tampilHistori() {
        JFrame historiFrame = new JFrame("Histori Pembelian");
        historiFrame.setSize(500,400);
        historiFrame.setLocationRelativeTo(null);
        historiFrame.setLayout(new BorderLayout(10,10));

        DefaultTableModel historiModel = new DefaultTableModel(
                new String[]{"Nama Barang", "Jumlah", "Total Harga"}, 0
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

        JPanel bottomPanel = new JPanel();
        JButton btnKembali = new JButton("KEMBALI");
        bottomPanel.add(btnKembali);
        historiFrame.add(bottomPanel, BorderLayout.SOUTH);

        btnKembali.addActionListener(e -> historiFrame.dispose());

        historiFrame.setVisible(true);
    }
}
