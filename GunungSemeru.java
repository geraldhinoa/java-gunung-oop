import javax.swing.*;

class GunungSemeru extends Gunung {
    public GunungSemeru() {
        super("Gunung Semeru", 3676,
              "Gunung tertinggi di Pulau Jawa dengan puncak Mahameru yang legendaris. " +
              "Banyak pendaki menjadikannya tujuan utama untuk menaklukkan atap Jawa.",
              "https://images.bisnis.com/posts/2019/08/12/1135593/semeru21.jpg");
    }

    @Override
    public JPanel panelInfo() {
        return GunungPanelBuilder.createPanel(
            this,
            "https://goo.gl/maps/H1LXj1VTLn82",   // Google Maps Semeru
            "Suhu terdingin di puncak bisa -5°C ❄️",
            5
        );
    }
}
