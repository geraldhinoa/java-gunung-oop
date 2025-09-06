import javax.swing.*;

class GunungBromo extends Gunung {
    public GunungBromo() {
        super("Gunung Bromo", 2329,
              "Gunung berapi aktif di Jawa Timur yang terkenal dengan lautan pasir dan pemandangan matahari terbitnya.",
              "https://ameg.disway.id/upload/7f301e6f6c1d724b7ad0220aa00af268.jpeg");
    }

    @Override
    public JPanel panelInfo() {
        return GunungPanelBuilder.createPanel(
            this,
            "https://goo.gl/maps/VbXfZZQ4LhQ2",   // Google Maps Bromo
            "Salah satu spot sunrise terbaik di dunia 🌅",
            5
        );
    }
}
