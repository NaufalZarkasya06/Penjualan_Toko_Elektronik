package Login;
import javax.swing.*;

import Main.MainApp;

import java.awt.*;

public class LoginScene extends JPanel {

    private Image backgroundImage;

    public LoginScene(MainApp parent) {
        backgroundImage = new ImageIcon(
            getClass().getResource("/background.jpg")
        ).getImage();
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(15, 0, 15, 0);

        Font font = new Font("Times New Roman", Font.BOLD, 30);

        JLabel header = new JLabel("TOKO ELEKTRONIK");
        header.setFont(font);
        header.setForeground(Color.WHITE);
       
        JButton btnPenjual = new JButton("LOGIN PENJUAL");
        JButton btnPembeli = new JButton("LOGIN PEMBELI");
        JButton btnRegister = new JButton("REGISTRASI");

        JButton[] buttons = {btnPenjual, btnPembeli, btnRegister};
        for (JButton btn : buttons) {
            btn.setFont(font);
            btn.setBackground(new Color(13, 71, 161));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
        }

        btnPenjual.addActionListener(e -> parent.showScene("penjual"));
        btnPembeli.addActionListener(e -> parent.showScene("pembeli"));
        btnRegister.addActionListener(e -> parent.showScene("registrasi"));

        gbc.gridy = 0;
        add(header, gbc);
        gbc.gridy++;
        add(btnPenjual, gbc);
        gbc.gridy++;
        add(btnPembeli, gbc);
        gbc.gridy++;
        add(btnRegister, gbc);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }   
}