// ui/Main.java
package ui;

import config.DatabaseConfig;
import javax.swing.*;
import ui.views.LoginView;

public class Main {
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Verificar conexión a BD
                DatabaseConfig.getConnection().close();
                System.out.println("✅ Conexión a BD exitosa");
                
                // Iniciar login
                new LoginView();
                
            } catch (Exception e) {
                System.err.println("❌ Error: " + e.getMessage());
                JOptionPane.showMessageDialog(null, 
                    "Error de conexión a la base de datos:\n" + e.getMessage(),
                    "Error Fatal",
                    JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
        });
    }
}