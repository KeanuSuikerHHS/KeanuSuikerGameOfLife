package keanusuikergameoflife.View;

import java.awt.Color;
import java.util.ArrayList;
import javax.swing.JPanel;
import keanusuikergameoflife.Controller.CelKnop;
import keanusuikergameoflife.Controller.HorizontaleScrollBar;
import keanusuikergameoflife.Controller.VerticaleScrollBar;
import keanusuikergameoflife.Model.Cel;
import keanusuikergameoflife.Model.GameKlok;
import keanusuikergameoflife.Model.SpeelVeld;
import keanusuikergameoflife.Model.TickListener;

public class SpeelVeldView extends JPanel implements TickListener {
    SpeelVeld speelVeld;
    ArrayList<CelKnop> celKnoppen = new ArrayList<CelKnop>();
    VerticaleScrollBar verticaleScrollBar;
    HorizontaleScrollBar horizontaleScrollBar;
    GameKlok gameKlok;

    public SpeelVeldView(SpeelVeld speelVeld, GameKlok gameKlok, HorizontaleScrollBar hScroll, VerticaleScrollBar vScroll) {
        this.gameKlok = gameKlok;
        this.gameKlok.addSubscriber(this);
        setLayout(null);
        setBounds(0, 0, 800, 600);
        this.speelVeld = speelVeld;
        this.speelVeld.geefCelKnoppen(celKnoppen);
        this.horizontaleScrollBar = hScroll;
        this.verticaleScrollBar = vScroll;
    }

    public void teken() {
        int startX = 200;
        int startY = 180;
        int celGrootte = 40;
        int knopTeller = 0;
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 10; j++) {
                CelKnop cel = new CelKnop(speelVeld, knopTeller);
                celKnoppen.add(cel);
                cel.setBounds(startX + (j * celGrootte), startY + (i * celGrootte), celGrootte, celGrootte);
                add(cel);
                knopTeller++;
            }
        }
        repaint();
    }

    public void updateView() {
        int x = horizontaleScrollBar.getValue();
        int y = verticaleScrollBar.getValue();
        int knopNummer = 0;

        for(int i = y; i < y + 6; i++) {
            for(int j = x; j < x + 10; j++) {
                Cel cel = speelVeld.getCel(j, i);
                if (cel != null && knopNummer < celKnoppen.size()) {
                    CelKnop knop = celKnoppen.get(knopNummer);
                    knop.setCel(cel);
                    switch (cel.getCelType()) {
                        case 1:
                            knop.veranderKleur(Color.BLUE);
                            break;
                        case 2:
                            knop.veranderKleur(Color.GREEN);
                            break;
                        default:
                            knop.veranderKleur(Color.WHITE);
                            break;
                    }
                }
                knopNummer++;
            }
        }
    }

    @Override
    public void onTick(int ticks) {
        updateView();
    }

    @Override
    public void onReset() {
        updateView();
    }
}