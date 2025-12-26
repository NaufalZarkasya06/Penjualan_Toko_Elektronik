package Main;

import javax.swing.*;
import java.awt.*;
import Login.*;
import TampilanMenuPembeli.*;
import TampilanMenuPenjual.*;

public class MainApp extends JFrame {

    CardLayout cardLayout;
    JPanel mainPanel;

    public PenjualDashboardScene penjualDashboardScene;
    public MenuPembeliScene menuPembeliScene;
    public ListPembelianScene listPembelianScene;

    public MainApp() {
        setTitle("Toko Elektronik");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Scene login dan register
        LoginScene loginScene = new LoginScene(this);
        LoginPenjualScene loginPenjualScene = new LoginPenjualScene(this);
        LoginPembeliScene loginPembeliScene = new LoginPembeliScene(this);
        RegisterScene registerScene = new RegisterScene(this);

        // Scene utama
        penjualDashboardScene = new PenjualDashboardScene(this);
        menuPembeliScene = new MenuPembeliScene(this);
        listPembelianScene = new ListPembelianScene(this);

        // Tambahkan semua scene ke mainPanel
        mainPanel.add(loginScene, "login");
        mainPanel.add(loginPenjualScene, "penjual");
        mainPanel.add(penjualDashboardScene, "dashboardPenjual");
        mainPanel.add(loginPembeliScene, "pembeli");
        mainPanel.add(registerScene, "registrasi");
        mainPanel.add(menuPembeliScene, "menuPembeli");
        mainPanel.add(listPembelianScene, "listPembelian");

        add(mainPanel);
        cardLayout.show(mainPanel, "login");
    }

    public void showScene(String name) {
        cardLayout.show(mainPanel, name);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainApp().setVisible(true));
    }
}

