package keanusuikergameoflife.utils;

import javax.swing.JFrame;
import keanusuikergameoflife.Model.GameKlok;
import keanusuikergameoflife.Model.SpeelVeld;
import keanusuikergameoflife.View.SpeelVeldView;
import keanusuikergameoflife.View.TickCounter;
import keanusuikergameoflife.Controller.StartKnop;
import keanusuikergameoflife.Controller.PauzeKnop;
import keanusuikergameoflife.Controller.ResetKnop;
import keanusuikergameoflife.Controller.VertraagKnop;
import keanusuikergameoflife.Controller.VersnelKnop;
import keanusuikergameoflife.Controller.HorizontaleScrollBar;
import keanusuikergameoflife.Controller.VerticaleScrollBar;

public class Connect {
    
    public Connect() {
        JFrame frame = new JFrame("Game of Life");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 800);
        frame.setLayout(null);
        
        GameKlok klok = new GameKlok();
        SpeelVeld veld = new SpeelVeld(klok);
        
        HorizontaleScrollBar hScroll = new HorizontaleScrollBar();
        VerticaleScrollBar vScroll = new VerticaleScrollBar();
        
        SpeelVeldView speelVeldView = new SpeelVeldView(veld, klok, hScroll, vScroll);
        
        hScroll.addAdjustmentListener(e -> speelVeldView.updateView());
        vScroll.addAdjustmentListener(e -> speelVeldView.updateView());

        TickCounter tickCounter = new TickCounter(klok);
        StartKnop start = new StartKnop(klok);
        PauzeKnop pauze = new PauzeKnop(klok);
        ResetKnop reset = new ResetKnop(klok);
        VertraagKnop vertraag = new VertraagKnop(klok);
        VersnelKnop versnel = new VersnelKnop(klok);
        
        frame.add(start);
        frame.add(pauze);
        frame.add(reset);
        frame.add(vertraag);
        frame.add(versnel);
        frame.add(hScroll);
        frame.add(vScroll);
        
        frame.add(tickCounter);
        frame.add(speelVeldView);
        speelVeldView.teken();
        tickCounter.teken();
        frame.setVisible(true);
    }
}