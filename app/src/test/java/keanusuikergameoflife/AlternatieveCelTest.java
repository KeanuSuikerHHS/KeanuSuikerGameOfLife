package keanusuikergameoflife;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import keanusuikergameoflife.Model.GameKlok;
import keanusuikergameoflife.Model.SpeelVeld;

class SpeelVeldCelType2Test {

    private SpeelVeld veld;
    private GameKlok klok;

    @BeforeEach
    void setUp() {
        klok = new GameKlok();
        veld = new SpeelVeld(klok);
    }

    @Test
    void testGeboorteCelType2() {
        veld.changeCel(4, 5, 2);
        veld.changeCel(6, 5, 2);
        veld.changeCel(5, 4, 2);
        veld.changeCel(5, 6, 2);
        
        veld.onTick(1);

        assertEquals(2, veld.getCel(5, 5).getCelType(), "CelType 2 moet geboren worden bij 4 buren.");
    }

    @Test
    void testOverlevenCelType2() {
        veld.changeCel(5, 5, 2);
        veld.changeCel(4, 5, 2);
        veld.changeCel(6, 5, 2);
        veld.changeCel(5, 4, 2);
        veld.changeCel(5, 6, 2);

        veld.onTick(1);

        assertEquals(2, veld.getCel(5, 5).getCelType(), "CelType 2 moet overleven bij 4 buren.");
    }

    @Test
    void testSterfteCelType2() {
        veld.changeCel(5, 5, 2);
        veld.changeCel(4, 4, 2);
        veld.changeCel(4, 5, 2);
        veld.changeCel(4, 6, 2);
        veld.changeCel(6, 4, 2);
        veld.changeCel(6, 5, 2);

        veld.onTick(1);

        assertEquals(0, veld.getCel(5, 5).getCelType(), "CelType 2 moet sterven bij meer dan 4 buren.");
    }
}