import java.awt.*;
import javax.swing.*;

public class TopBar {
    JPanel top = new JPanel(new GridBagLayout()); // Użyj GridBagLayout
    JButton resetButton = new JButton("Reset"); // Przycisk resetujący grę

    public TopBar(Bottom bottom) { // Przekaż obiekt Bottom do TopBar
        GridBagConstraints gbc = new GridBagConstraints();

        // Dodanie napisu "Kółko i krzyżyk" na środku
        JLabel titleLabel = new JLabel("Kółko i krzyżyk");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0; // Napis zajmuje całą dostępną przestrzeń
        gbc.anchor = GridBagConstraints.CENTER; // Wyśrodkuj napis
        top.add(titleLabel, gbc);

        // Dodanie przycisku "Reset" po prawej stronie
        resetButton.addActionListener(e -> bottom.resetGame()); // Wywołanie metody resetGame()
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.0; // Przycisk nie rozciąga się
        gbc.anchor = GridBagConstraints.EAST; // Wyrównaj przycisk do prawej
        top.add(resetButton, gbc);
    }
}
