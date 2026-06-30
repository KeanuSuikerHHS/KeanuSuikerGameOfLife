package keanusuikergameoflife;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import keanusuikergameoflife.Model.GameKlok;
import keanusuikergameoflife.Model.TickListener;

class GameKlokTest {

    class TestSubscriber implements TickListener {
        int ontvangenTicks = 0;
        int laatsteTickNummer = 0;

        @Override
        public void onTick(int ticks) {
            ontvangenTicks++;
            laatsteTickNummer = ticks;
        }
    }

    @Test
    void testSubscriberOntvangtTicks() {
        GameKlok klok = new GameKlok();
        TestSubscriber sub = new TestSubscriber();
        
        klok.addSubscriber(sub);
        klok.actionPerformed(null);
        klok.actionPerformed(null);

        assertEquals(2, sub.ontvangenTicks, "De subscriber moet exact 2 ticks ontvangen hebben.");
    }

    @Test
    void testTickNummerWordtVerhoogd() {
        GameKlok klok = new GameKlok();
        TestSubscriber sub = new TestSubscriber();
        
        klok.addSubscriber(sub);
        
        klok.actionPerformed(null);
        assertEquals(1, sub.laatsteTickNummer, "Het ticknummer moet 1 zijn na de eerste tick.");

        klok.actionPerformed(null);
        assertEquals(2, sub.laatsteTickNummer, "Het ticknummer moet verhoogd zijn naar 2 na de tweede tick.");
        
        klok.actionPerformed(null);
        assertEquals(3, sub.laatsteTickNummer, "Het ticknummer moet verhoogd zijn naar 3 na de derde tick.");
    }

    @Test
    void testMeerdereSubscribersOntvangenTicks() {
        GameKlok klok = new GameKlok();
        TestSubscriber sub1 = new TestSubscriber();
        TestSubscriber sub2 = new TestSubscriber();
        
        klok.addSubscriber(sub1);
        klok.addSubscriber(sub2);
        
        klok.actionPerformed(null);

        assertEquals(1, sub1.ontvangenTicks, "Subscriber 1 moet de tick ontvangen.");
        assertEquals(1, sub2.ontvangenTicks, "Subscriber 2 moet de tick ontvangen.");
    }
}