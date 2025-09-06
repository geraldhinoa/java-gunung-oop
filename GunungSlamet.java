import javax.swing.*;

class GunungSlamet extends Gunung {
    public GunungSlamet() {
        super("Gunung Slamet", 3428,
              "Gunung berapi terbesar di Jawa Tengah, terkenal dengan jalur pendakian yang menantang.",
              "https://asset.kompas.com/crops/P3SAGRLhjvFmFYkrCD7tIk0Bfw4=/0x0:748x499/1200x800/data/photo/2023/10/29/653e41bf56708.jpg");
    }

    @Override
    public JPanel panelInfo() {
        return GunungPanelBuilder.createPanel(
            this,
            "https://goo.gl/maps/jYtHqWmnEu52",   // Google Maps Slamet
            "Medannya dikenal paling berat di Jawa Tengah 🧗",
            4
        );
    }
}
