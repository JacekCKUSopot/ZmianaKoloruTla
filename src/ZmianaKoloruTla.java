import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ZmianaKoloruTla {
    public static void main(String[] args) {
        // Tworzenie głównego okna aplikacji
        JFrame frame = new JFrame("Prosty Komunikat");
        frame.setSize(300, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null); // Centrowanie okna

        // Tworzenie panelu i komponentów
        JPanel panel = new JPanel();
        JLabel label = new JLabel("Kliknij przycisk...");
        JButton button = new JButton("Kliknij mnie");
        JButton button2 = new JButton("Zmień tło");

        // Dodanie komponentów do panelu
        panel.add(label);
        panel.add(button);
        panel.add(button2);
        frame.add(panel);

        // Rejestracja jednego słuchacza zdarzeń dla przycisków
        ActionListener sluchacz = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Object zrodlo = e.getSource();
                if (zrodlo == button) {
                    label.setText("Przycisk został kliknięty!");
                } else if (zrodlo == button2) {
                    Color aktualnyKolor = panel.getBackground();
                    Color zielonyKolor = Color.GREEN;
                    if (zielonyKolor.equals(aktualnyKolor)) {
                        panel.setBackground(null);
                    } else  {
                        panel.setBackground(zielonyKolor);
                    }
                }
            }
        };

        // jeden słuchacz obsługuje oba przyciski
        button.addActionListener(sluchacz);
        button2.addActionListener(sluchacz);

        // Wyświetlenie okna
        frame.setVisible(true);
    }
}
