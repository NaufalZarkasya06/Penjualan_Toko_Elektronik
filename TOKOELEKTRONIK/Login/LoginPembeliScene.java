package Login;

import javax.swing.*;

import Main.MainApp;

import java.awt.*;


public class LoginPembeliScene extends JPanel {

    public LoginPembeliScene(MainApp parent) {
        setBackground(Color.WHITE);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 0, 10, 0);

        // AGAR tombol tidak melebar
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;


        Font font = new Font("Times New Roman", Font.PLAIN, 24);

        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(font);
        JTextField userField = new JTextField(15);
        userField.setFont(font);

        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(font);
        JPasswordField passField = new JPasswordField(15);
        passField.setFont(font);
        passField.setEchoChar('*');

        JButton loginBtn = new JButton("LOGIN"){
            @Override
            protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int height = getHeight();
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), height, height, height);

                super.paintComponent(g);
                g2.dispose();
            }

            @Override
            protected void paintBorder(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int height = getHeight();
                g2.setColor(getBackground());
                g2.drawRoundRect(0, 0, getWidth() - 1, height - 1, height, height);
                g2.dispose();
            }
        };
        loginBtn.setFont(font);
        loginBtn.setPreferredSize(new Dimension(220, 45));
        loginBtn.setMargin(new Insets(5, 25, 5, 25));
        loginBtn.setBackground(new Color(0, 153, 0));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setContentAreaFilled(false);
        loginBtn.setFocusPainted(false);
        loginBtn.setOpaque(false);
        
        JButton backBtn = new JButton("KEMBALI"){
            @Override
            protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int height = getHeight();
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), height, height, height);

                super.paintComponent(g);
                g2.dispose();
            }

            @Override
            protected void paintBorder(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int height = getHeight();
                g2.setColor(getBackground());
                g2.drawRoundRect(0, 0, getWidth() - 1, height - 1, height, height);
                g2.dispose();
            }
        };
        backBtn.setFont(font);
        backBtn.setPreferredSize(new Dimension(220, 45));
        backBtn.setMargin(new Insets(5, 25, 5, 25));
        backBtn.setBackground(new Color(0, 102, 204));
        backBtn.setForeground(Color.WHITE);
        backBtn.setContentAreaFilled(false);
        backBtn.setFocusPainted(false);
        backBtn.setOpaque(false);

        gbc.gridy = 0;
        add(userLabel, gbc);
        gbc.gridy++;
        add(userField, gbc);
        gbc.gridy++;
        add(passLabel, gbc);
        gbc.gridy++;
        add(passField, gbc);
        gbc.gridy++;
        add(loginBtn, gbc);
        gbc.gridy++;
        add(backBtn, gbc);

        loginBtn.addActionListener(e -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());

            // Ambil objek akun, bukan hanya boolean
            Akun akun = AkunManager.loginAkun(username, password, Role.PEMBELI); // metode loginAkun harus return Akun
            if (akun != null) {
                // Set akun ke MenuPembeliScene supaya saldo bisa tampil
                parent.menuPembeliScene.setAkunPembeli(akun);
                JOptionPane.showMessageDialog(this, "Login Pembeli Berhasil");
                parent.showScene("menuPembeli");
            } else {
                JOptionPane.showMessageDialog(this, "Username / Password salah");
            }
        });

        backBtn.addActionListener(e -> parent.showScene("login"));
    }
}