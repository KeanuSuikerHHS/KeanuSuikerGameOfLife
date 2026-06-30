package keanusuikergameoflife.Controller;

import javax.swing.JScrollBar;

public class HorizontaleScrollBar extends JScrollBar {

    public HorizontaleScrollBar() {
        super(JScrollBar.HORIZONTAL, 0, 1, 0, 1001);
        setBounds(200, 440, 400, 30);
    }
}