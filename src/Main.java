import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AutoCareGUI app = new AutoCareGUI();
            app.setVisible(true);
        });
    }
}