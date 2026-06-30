package keanusuikergameoflife.Controller;

import javax.swing.JScrollBar;

public class VerticaleScrollBar extends JScrollBar {

    public VerticaleScrollBar() {
        super(JScrollBar.VERTICAL, 0, 1, 0, 1001);
        setBounds(620, 180, 30, 240);
    }
}