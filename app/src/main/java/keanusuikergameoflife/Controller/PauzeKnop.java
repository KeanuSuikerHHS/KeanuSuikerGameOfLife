package keanusuikergameoflife.Controller;

import javax.swing.JButton;

import keanusuikergameoflife.Model.GameKlok;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;

public class PauzeKnop extends JButton {

    GameKlok gameKlok;

    public PauzeKnop(GameKlok gameKlok) {
        super("Pauze");
        this.gameKlok = gameKlok;
        setBounds(210, 130, 100, 30);
        setBackground(new Color(50, 50, 50));
        setForeground(Color.WHITE);
        setFocusPainted(false);
        setFont(new Font("Arial", Font.BOLD, 12));
        setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        addActionListener(e -> gameKlok.pauzeer());
    }
}