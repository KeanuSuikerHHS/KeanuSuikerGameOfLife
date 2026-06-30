package keanusuikergameoflife;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import keanusuikergameoflife.Model.GameKlok;
import keanusuikergameoflife.Model.SpeelVeld;

class SpeelVeldCelType1Test {

    private SpeelVeld veld;
    private GameKlok klok;

    @BeforeEach
    void setUp() {
        klok = new GameKlok();
        veld = new SpeelVeld(klok);
    }

    @Test
    void testGeboorteCelType1() {
        veld.changeCel(4, 5, 1);
        veld.changeCel(6, 5, 1);
        veld.changeCel(5, 4, 1);
        
        veld.onTick(1);

        assertEquals(1, veld.getCel(5, 5).getCelType(), "CelType 1 moet geboren worden bij 3 buren.");
    }

    @Test
    void testOverlevenCelType1() {
        veld.changeCel(5, 5, 1);
        veld.changeCel(4, 5, 1);
        veld.changeCel(6, 5, 1);

        veld.onTick(1);

        assertEquals(1, veld.getCel(5, 5).getCelType(), "CelType 1 moet overleven bij 2 buren.");
    }

    @Test
    void testSterfteDoorOnderbevolkingCelType1() {
        veld.changeCel(5, 5, 1);
        veld.changeCel(4, 5, 1);

        veld.onTick(1);

        assertEquals(0, veld.getCel(5, 5).getCelType(), "CelType 1 moet sterven door onderbevolking (< 2 buren).");
    }

    @Test
    void testSterfteDoorOverbevolkingCelType1() {
        veld.changeCel(5, 5, 1);
        veld.changeCel(4, 5, 1);
        veld.changeCel(6, 5, 1);
        veld.changeCel(5, 4, 1);
        veld.changeCel(5, 6, 1);

        veld.onTick(1);

        assertEquals(0, veld.getCel(5, 5).getCelType(), "CelType 1 moet sterven door overbevolking (> 3 buren).");
    }
}