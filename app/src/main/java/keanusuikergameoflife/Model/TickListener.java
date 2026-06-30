package keanusuikergameoflife.Model;

public interface TickListener {
    
    public default void onTick(int ticks) {
    }

    public default void onReset() {
    }
}