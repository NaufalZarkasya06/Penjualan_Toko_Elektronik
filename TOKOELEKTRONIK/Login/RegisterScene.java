package Login;

import javax.swing.*;

import Main.MainApp;

import java.awt.*;

public class RegisterScene extends JPanel {

    public RegisterScene(MainApp parent) {

        // Background
        setBackground(Color.WHITE);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;

        Font headerFont = new Font("Times New Roman", Font.BOLD, 28);
        Font fieldFont = new Font("Times New Roman", Font.PLAIN, 24);

        // Header
        JLabel headerLabel = new JLabel("Registrasi Akun Pembeli", SwingConstants.CENTER);
        headerLabel.setFont(headerFont);

        // Username
        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(fieldFont);
        JTextField userField = new JTextField(15);
        userField.setFont(fieldFont);

        // Password
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(fieldFont);
        JPasswordField passField = new JPasswordField(15);
        passField.setFont(fieldFont);
        passField.setEchoChar('*');

        // Konfirmasi Password
        JLabel confirmLabel = new JLabel("Konfirmasi Password");
        confirmLabel.setFont(fieldFont);
        JPasswordField confirmField = new JPasswordField(15);
        confirmField.setFont(fieldFont);
        confirmField.setEchoChar('*');

        // Button Registrasi
        JButton registerBtn = new JButton("REGISTRASI"){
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

        registerBtn.setFont(fieldFont);
        registerBtn.setPreferredSize(new Dimension(220, 45));
        registerBtn.setMargin(new Insets(5, 25, 5, 25));
        registerBtn.setBackground(new Color(0, 150, 0));
        registerBtn.setForeground(Color.WHITE);
        registerBtn.setFocusPainted(false);
        registerBtn.setContentAreaFilled(false);
        registerBtn.setOpaque(false);
        registerBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                registerBtn.setBackground(new Color(39, 174, 96));
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                registerBtn.setBackground(new Color(46, 204, 113));
            }
        });
        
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

        backBtn.setFont(fieldFont);
        backBtn.setPreferredSize(new Dimension(220, 45));
        backBtn.setMargin(new Insets(5, 25, 5, 25));
        backBtn.setBackground(new Color(0, 102, 204));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.setContentAreaFilled(false);
        backBtn.setOpaque(false);

        // Layouting
        gbc.gridy = 0;
        add(headerLabel, gbc);

        gbc.gridy++;
        add(userLabel, gbc);
        gbc.gridy++;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(userField, gbc);

        gbc.gridy++;
        gbc.fill = GridBagConstraints.NONE;
        add(passLabel, gbc);
        gbc.gridy++;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(passField, gbc);

        gbc.gridy++;
        gbc.fill = GridBagConstraints.NONE;
        add(confirmLabel, gbc);
        gbc.gridy++;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(confirmField, gbc);

        gbc.gridy++;
        gbc.fill = GridBagConstraints.NONE;
        add(registerBtn, gbc);

        gbc.gridy++;
        add(backBtn, gbc);

        // Logic Registrasi
        registerBtn.addActionListener(e -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());
            String confirm  = new String(confirmField.getPassword());

            if (username.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Semua field wajib diisi");
                return;
            }

            if (!password.equals(confirm)) {
                JOptionPane.showMessageDialog(this, "Password tidak sama");
                return;
            }

            boolean sukses = AkunManager.registerPembeli(username, password);

            if (sukses) {
                JOptionPane.showMessageDialog(this, "Registrasi berhasil, silakan login");
                parent.showScene("login");
            } else {
                JOptionPane.showMessageDialog(this, "Username sudah digunakan");
            }
        });
        backBtn.addActionListener(e -> parent.showScene("login"));

    }
}
