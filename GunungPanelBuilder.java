import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.net.URI;

public class GunungPanelBuilder {
    public static JPanel createPanel(Gunung g, String mapsUrl, String funFact, int rating) {
        // Panel dengan background gradasi
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics gr) {
                super.paintComponent(gr);
                Graphics2D g2d = (Graphics2D) gr;
                GradientPaint gp = new GradientPaint(0, 0, new Color(70, 130, 180),
                                                     0, getHeight(), new Color(25, 25, 112));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Judul
        JLabel title = new JLabel("🏔 " + g.getNama() + " (" + g.getKetinggian() + " mdpl)");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Gambar gunung
        JLabel pic;
        try {
            ImageIcon img = new ImageIcon(new java.net.URL(g.getFotoUrl()));
            Image scaled = img.getImage().getScaledInstance(500, 300, Image.SCALE_SMOOTH);
            pic = new JLabel(new ImageIcon(scaled));
        } catch (Exception e) {
            pic = new JLabel("[Gagal memuat gambar]");
            pic.setForeground(Color.WHITE);
        }
        pic.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Deskripsi
        JTextArea desc = new JTextArea(g.getDeskripsi());
        desc.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        desc.setLineWrap(true);
        desc.setWrapStyleWord(true);
        desc.setEditable(false);
        desc.setForeground(Color.WHITE);
        desc.setBackground(new Color(0, 0, 0, 0));

        JScrollPane scroll = new JScrollPane(desc);
        scroll.setPreferredSize(new Dimension(500, 80));
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);

        // Fun fact
        JLabel factLabel = new JLabel("📌 " + funFact);
        factLabel.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        factLabel.setForeground(Color.YELLOW);
        factLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Rating bintang
        StringBuilder stars = new StringBuilder();
        for (int i = 0; i < rating; i++) stars.append("⭐");
        JLabel ratingLabel = new JLabel(stars.toString());
        ratingLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        ratingLabel.setForeground(Color.ORANGE);
        ratingLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Tombol Google Maps
        JButton mapsBtn = new JButton("🗺️ Lihat di Google Maps");
        mapsBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        mapsBtn.addActionListener((ActionEvent e) -> {
            try {
                Desktop.getDesktop().browse(new URI(mapsUrl));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(panel, "Gagal membuka Maps: " + ex.getMessage());
            }
        });

        // Tambahkan semua komponen
        panel.add(title);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(pic);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(scroll);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(factLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(ratingLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(mapsBtn);

        return panel;
    }
}
