package keanusuikergameoflife.View;

import javax.swing.JLabel;
import java.awt.Color;
import javax.swing.SwingConstants;
import keanusuikergameoflife.Model.GameKlok;
import keanusuikergameoflife.Model.TickListener;

public class TickCounter extends JLabel implements TickListener {
    GameKlok gameKlok;

    public TickCounter(GameKlok gameKlok) {
        this.gameKlok = gameKlok;
        setBounds(200, 80, 100, 30);
        setOpaque(true);
        setBackground(Color.BLACK);
        setForeground(Color.WHITE);
        setHorizontalAlignment(SwingConstants.CENTER);
        gameKlok.addSubscriber(this);
    }

    public void teken() {
        setText("Ticks 0");
    }

    @Override
    public void onTick(int ticks) {
        setText("Ticks " + Integer.toString(ticks));
    }

    @Override
    public void onReset() {
        setText("Ticks 0");
    }
}