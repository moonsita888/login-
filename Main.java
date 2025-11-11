import util.Conexion;
import view.LoginFrame;

public class Main {
    public static void main(String[] args) {
        Conexion.probarConexion();
        javax.swing.SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
