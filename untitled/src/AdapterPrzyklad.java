import javax.swing.*;
import java.awt.event.*;

public class AdapterPrzyklad {
    public static void main(String[] args) {
        JFrame ramka = new JFrame("Przykład MouseAdapter");
        ramka.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ramka.setSize(300, 200);

        ramka.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                System.out.println("Kliknięcie w punkcie: " + e.getX() + ", " + e.getY());
            }
        });

        ramka.setLocationRelativeTo(null);
        ramka.setVisible(true);
    }
}
