package keanusuikergameoflife.Model;

import java.util.ArrayList;
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameKlok implements ActionListener {
    private int ticks = 0;
    private int ticksPerSeconde = 1;
    private ArrayList<TickListener> subscribers = new ArrayList<TickListener>();
    private Timer tick = new Timer(1000/ticksPerSeconde, this);

    public void start() {
        tick.start();
    }

    public void pauzeer() {
        tick.stop();
    }

    public void reset() {
        tick.stop();
        ticks = 0;
        ticksPerSeconde = 1;
        tick.setDelay(1000/ticksPerSeconde);
        for(TickListener subs : subscribers) {
            subs.onReset();
        }
    }

    public void versnel() {
        if (ticksPerSeconde < 10) {
            ticksPerSeconde++;
            tick.setDelay(1000/ticksPerSeconde);
        }
    }

    public void vertraag() {
        if (ticksPerSeconde > 1) {
            ticksPerSeconde--;
            tick.setDelay(1000/ticksPerSeconde);
        }
    }

    public void addSubscriber(TickListener sub) {
        subscribers.add(sub);
    }

    public void removeSubscriber(TickListener sub) {
        subscribers.remove(sub);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ticks++;
        for(TickListener subs : subscribers) {
            subs.onTick(ticks);
        }
    }
}