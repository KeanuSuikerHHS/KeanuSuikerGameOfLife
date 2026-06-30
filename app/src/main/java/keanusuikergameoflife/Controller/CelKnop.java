package keanusuikergameoflife.Controller;

import javax.swing.JButton;
import javax.swing.BorderFactory;
import javax.swing.SwingUtilities;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import keanusuikergameoflife.Model.Cel;
import keanusuikergameoflife.Model.SpeelVeld;

public class CelKnop extends JButton {
    int knopNummer;
    Cel cel;
    SpeelVeld speelVeld;

    public CelKnop(SpeelVeld speelVeld, int knopNummer) {
        super();
        this.knopNummer = knopNummer;
        this.speelVeld = speelVeld;
        setBackground(Color.WHITE);
        setOpaque(true);
        setFocusPainted(false);
        setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (SwingUtilities.isRightMouseButton(e)) {
                    onRightClick();
                } else if (SwingUtilities.isLeftMouseButton(e)) {
                    if (e.isControlDown()) {
                        onCtrlLeftClick();
                    } else {
                        onLeftClick();
                    }
                }
            }
        });
    }

    public void veranderKleur(Color kleur){
        setBackground(kleur);
    }

    public void onLeftClick() {
        speelVeld.celLinksAangeklikt(knopNummer);
    }

    public void onRightClick() {
        speelVeld.celRechtsAangeklikt(knopNummer);
    }

    public void onCtrlLeftClick() {
        speelVeld.celControlAangeklikt(knopNummer);
    }

    public void setCel(Cel cel){
        this.cel = cel;
    }

    public Cel getCel(){
        return this.cel;
    }
}