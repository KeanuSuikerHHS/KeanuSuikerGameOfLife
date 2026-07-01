package keanusuikergameoflife.Model;

import java.awt.Color;
import java.util.ArrayList;
import keanusuikergameoflife.Controller.CelKnop;

public class SpeelVeld implements TickListener {
    private Cel[][] cellen = new Cel[1000][1000];
    private int[][] nextState = new int[1000][1000];
    private ArrayList<CelKnop> celKnoppen = new ArrayList<CelKnop>();
    private GameKlok gameKlok;

    public SpeelVeld(GameKlok gameKlok) {
        this.gameKlok = gameKlok;
        this.gameKlok.addSubscriber(this);
        for(int i = 0; i < 1000; i++) {
            for(int j = 0; j < 1000; j++) {
                cellen[i][j] = new Cel(i, j, 0);
            }
        }
    }

    public void geefCelKnoppen(ArrayList<CelKnop> celKnoppen) {
        this.celKnoppen = celKnoppen;
    }

    public Cel[][] getCellen() {
        return this.cellen;
    }

    public Cel getCel(int x, int y) {
        if (x >= 0 && x < 1000 && y >= 0 && y < 1000) {
            return cellen[x][y];
        }
        return null;
    }

    public void celLinksAangeklikt(int knopNummer) {
        celKnoppen.get(knopNummer).veranderKleur(Color.BLUE);
        celKnoppen.get(knopNummer).getCel().setCelType(1);
    }

    public void celRechtsAangeklikt(int knopNummer) {
        celKnoppen.get(knopNummer).veranderKleur(Color.GREEN);
        celKnoppen.get(knopNummer).getCel().setCelType(2);
    }

    public void celControlAangeklikt(int knopNummer) {
        celKnoppen.get(knopNummer).veranderKleur(Color.WHITE);
        celKnoppen.get(knopNummer).getCel().setCelType(0);
    }

    @Override
    public void onTick(int ticks) {

        // kijkt naar alle buren van alle cellen en telt het op
        for(int i = 0; i < 1000; i++) {
            for(int j = 0; j < 1000; j++) {
                Cel cel = cellen[i][j];
                nextState[i][j] = cel.getCelType();
                
                int conBuren = 0;
                int altBuren = 0;
                
                for(int x = -1; x <= 1; x++) {
                    for(int y = -1; y <= 1; y++) {
                        if(x == 0 && y == 0) continue;
                        if(i + x >= 0 && i + x < 1000 && j + y >= 0 && j + y < 1000) {
                            int type = cellen[i + x][j + y].getCelType();
                            if (type == 1) conBuren++;
                            else if (type == 2) altBuren++;
                        }
                    }
                }
                
                int totalBuren = conBuren + altBuren;

                // Kijkt welke cellen moeten veranderen
                
                if (cel.getCelType() == 0) {
                    if (conBuren == 3) {
                        nextState[i][j] = 1;
                    } else if (altBuren == 4) {
                        nextState[i][j] = 2;
                    }
                } else if (cel.getCelType() == 1) {
                    if (totalBuren < 2 || totalBuren > 3) {
                        nextState[i][j] = 0;
                    }
                } else if (cel.getCelType() == 2) {
                    if (totalBuren < 2 || totalBuren > 4) {
                        nextState[i][j] = 0;
                    }
                }
            }
        }
        // veranderd alle cellen
        for(int i = 0; i < 1000; i++) {
            for(int j = 0; j < 1000; j++) {
                cellen[i][j].setCelType(nextState[i][j]);
            }
        }
    }

    @Override
    public void onReset() {
        for(int i = 0; i < 1000; i++) {
            for(int j = 0; j < 1000; j++) {
                cellen[i][j].setCelType(0);
            }
        }
    }

    public void changeCel(int x, int y, int celType) {
        if (x >= 0 && x < 1000 && y >= 0 && y < 1000) {
            cellen[x][y].setCelType(celType);
        }
    }
}