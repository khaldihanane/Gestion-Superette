package presentation;

import util.Theme;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        Theme.appliquer();
        SwingUtilities.invokeLater(() -> new ConnexionFrame().setVisible(true));
    }
}
