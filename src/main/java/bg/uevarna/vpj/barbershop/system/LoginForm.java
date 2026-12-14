package bg.uevarna.vpj.barbershop.system;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class LoginForm extends JFrame {

    public LoginForm() {
        setTitle("Barber Shop 'Royal Cut' - Вход в системата");
        setSize(450, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(new Color(30, 30, 35));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 40, 25, 40));

        JLabel logoLabel = new JLabel();
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        URL logoUrl = getClass().getResource("/logo.png");
        if (logoUrl != null) {
            ImageIcon icon = new ImageIcon(logoUrl);
            Image scaled = icon.getImage().getScaledInstance(90, 90, Image.SCALE_SMOOTH);
            logoLabel.setIcon(new ImageIcon(scaled));
        } else {
            logoLabel.setText("✂ ROYAL CUT BARBERSHOP ✂");
            logoLabel.setForeground(new Color(218, 165, 32));
            logoLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        }

        JLabel titleLabel = new JLabel("Добре дошли в Royal Cut");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subLabel = new JLabel("Изберете режим на работа:");
        subLabel.setForeground(Color.LIGHT_GRAY);
        subLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton clientBtn = createStyledButton("Вход като Клиент (Запиши час)", new Color(46, 139, 87));
        clientBtn.addActionListener(e -> {
            new ClientForm().setVisible(true);
            dispose();
        });

        JButton adminBtn = createStyledButton("Вход като Администратор", new Color(178, 34, 34));
        adminBtn.addActionListener(e -> {
            String pass = JOptionPane.showInputDialog(this, "Въведете админ парола (1234):", "Админ вход", JOptionPane.QUESTION_MESSAGE);
            if ("1234".equals(pass)) {
                new AdminForm().setVisible(true);
                dispose();
            } else if (pass != null) {
                JOptionPane.showMessageDialog(this, "Грешна парола!", "Грешка", JOptionPane.ERROR_MESSAGE);
            }
        });

        mainPanel.add(logoLabel);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(5));
        mainPanel.add(subLabel);
        mainPanel.add(Box.createVerticalStrut(25));
        mainPanel.add(clientBtn);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(adminBtn);

        add(mainPanel);
    }

    private JButton createStyledButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(320, 45));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}
