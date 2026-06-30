package keanusuikergameoflife;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import keanusuikergameoflife.Model.GameKlok;
import keanusuikergameoflife.Model.SpeelVeld;

class SpeelVeldBasisTest {

    private SpeelVeld veld;
    private GameKlok klok;

    @BeforeEach
    void setUp() {
        klok = new GameKlok();
        veld = new SpeelVeld(klok);
    }

    @Test
    void testCelToevoegen() {
        veld.changeCel(10, 10, 1);
        assertEquals(1, veld.getCel(10, 10).getCelType(), "Cel moet toegevoegd zijn als CelType 1.");
    }

    @Test
    void testCelVerwijderen() {
        veld.changeCel(10, 10, 2);
        
        veld.changeCel(10, 10, 0);
        assertEquals(0, veld.getCel(10, 10).getCelType(), "Cel moet verwijderd zijn (CelType 0).");
    }

    @Test
    void testBuurcellenWordenCorrectGeteld() {

        veld.changeCel(5, 5, 0);
        veld.changeCel(4, 4, 1);
        veld.changeCel(4, 5, 1);
        veld.changeCel(5, 4, 1);

        veld.onTick(1);

        assertEquals(1, veld.getCel(5, 5).getCelType(), "Cel is type 1 geworden omdat hij 3 buren heeft geteld.");
    }
}