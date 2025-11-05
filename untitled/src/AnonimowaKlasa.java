import javax.swing.*;
import java.awt.event.*;

public class AnonimowaKlasa {
    public static void main(String[] args) {
        JFrame ramka = new JFrame("Przykład 2");
        ramka.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ramka.setSize(300, 150);
        ramka.setLayout(new java.awt.FlowLayout());

        JButton resetBtn = new JButton("Reset");

        resetBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Aplikacja zresetowana!");
            }
        });

        ramka.add(resetBtn);
        ramka.setLocationRelativeTo(null);
        ramka.setVisible(true);
    }
}
