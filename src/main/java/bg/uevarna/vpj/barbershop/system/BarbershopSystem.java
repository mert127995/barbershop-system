package bg.uevarna.vpj.barbershop.system;

import javax.swing.SwingUtilities;

public class BarbershopSystem {
    public static void main(String[] args) {
        
        DatabaseManager.initializeDatabase();

        SwingUtilities.invokeLater(() -> {
            new LoginForm().setVisible(true);
        });
    }
}
