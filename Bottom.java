import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.*;

public class Bottom {
    JPanel bottom = new JPanel(new GridLayout(3, 3, 5, 5)); // Panel z siatką 3x3
    boolean round = true;
    
    public void bottomt() {
        for (int i = 1; i <= 9; i++) {
            JButton button = new JButton(""); // Tworzenie przycisku
            bottom.add(button); // Dodanie przycisku do panelu
            button.addActionListener((ActionEvent e) -> {
                // Obsługa zdarzenia po kliknięciu przycisku
                JButton clickedButton = (JButton) e.getSource();
                if(round == true){
                    clickedButton.setText("X");
                    round=false;
                }
                else{
                    clickedButton.setText("O");
                    round=true;
                }
                clickedButton.setEnabled(false); // Blokowanie przycisku po kliknięciu
                checkWin(); // Sprawdzenie, czy ktoś wygrał
            });
        }
    }
    // Metoda resetująca stan gry
    public void resetGame() {
        Component[] components = bottom.getComponents(); // Pobierz wszystkie komponenty z panelu
        for (Component component : components) {
            if (component instanceof JButton button) { // Sprawdź, czy komponent jest przyciskiem
                button.setText(""); // Wyczyść tekst przycisku
                button.setEnabled(true); // Odblokuj przycisk
            }
        }
        round = true; // Zresetuj turę do gracza "X"
    }
    
    private void checkWin() {
        String[] board = new String[9]; // Tablica przechowująca stan planszy
        for (int i = 0; i < 9; i++) {
            JButton button = (JButton) bottom.getComponent(i);
            board[i] = button.getText(); // Pobierz tekst z przycisku
        }

        // Sprawdzenie wierszy
        for (int i = 0; i < 9; i += 3) {
            if (!board[i].isEmpty() && board[i].equals(board[i + 1]) && board[i].equals(board[i + 2])) {
                showWinMessage(board[i]); // Wyświetl komunikat o wygranej
                return;
            }
        }

        // Sprawdzenie kolumn
        for (int i = 0; i < 3; i++) {
            if (!board[i].isEmpty() && board[i].equals(board[i + 3]) && board[i].equals(board[i + 6])) {
                showWinMessage(board[i]); // Wyświetl komunikat o wygranej
                return;
            }
        }

        // Sprawdzenie przekątnych
        if (!board[0].isEmpty() && board[0].equals(board[4]) && board[0].equals(board[8])) {
            showWinMessage(board[0]); // Wyświetl komunikat o wygranej
            return;
        }
        if (!board[2].isEmpty() && board[2].equals(board[4]) && board[2].equals(board[6])) {
            showWinMessage(board[2]); // Wyświetl komunikat o wygranej
            return;
        }

        // Sprawdzenie remisu
        boolean isDraw = true;
        for (int i = 0; i < 9; i++) {
            if (board[i].isEmpty()) {
                isDraw = false;
                break;
            }
        }
        if (isDraw) {
            JOptionPane.showMessageDialog(null, "Remis!");
            resetGame(); // Zresetuj grę w przypadku remisu
        }
    }

    // Metoda wyświetlająca komunikat o wygranej
    private void showWinMessage(String winner) {
        JOptionPane.showMessageDialog(null, "Gracz " + winner + " wygrał!");
        resetGame(); // Zresetuj grę po wygranej
    }

}
