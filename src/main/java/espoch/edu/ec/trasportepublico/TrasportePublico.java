package espoch.edu.ec.trasportepublico;

import vista.LoginWindow;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class TrasportePublico {
    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        

        SwingUtilities.invokeLater(() -> {
            new LoginWindow().setVisible(true);
        });
    }
}