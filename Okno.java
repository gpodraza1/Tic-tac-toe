import java.awt.*;
import javax.swing.*;


public class Okno {
    JFrame glowneokno = new JFrame("Kółko i krzyżyk");
    
    Bottom b = new Bottom();
    TopBar t = new TopBar(b);
    
    public void oknoglowne() {
        glowneokno.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        glowneokno.setPreferredSize(new Dimension(600, 600));

        // Ustawienie layoutu dla głównego okna
        glowneokno.setLayout(new BorderLayout());

        // Dodanie TopBar do górnej części okna
        glowneokno.add(t.top, BorderLayout.NORTH);

        // Dodanie Bottom do środkowej części okna
        b.bottomt(); // Tworzenie przycisków
        glowneokno.add(b.bottom, BorderLayout.CENTER);

        glowneokno.pack();
        glowneokno.setVisible(true);
    }

    
}