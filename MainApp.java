import javax.swing.*;

public class MainApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("🌋 Info Gunung Jawa");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(650, 700);

            JTabbedPane tabPane = new JTabbedPane();

            tabPane.addTab("Semeru", new GunungSemeru().panelInfo());
            tabPane.addTab("Slamet", new GunungSlamet().panelInfo());
            tabPane.addTab("Bromo", new GunungBromo().panelInfo());

            frame.add(tabPane);
            frame.setVisible(true);
        });
    }
}
