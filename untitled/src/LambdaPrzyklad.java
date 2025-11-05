import javax.swing.*;

public class LambdaPrzyklad {
    public static void main(String[] args) {
        JFrame ramka = new JFrame("Przykład Lambda Expression");
        ramka.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ramka.setSize(300, 150);
        ramka.setLayout(new java.awt.FlowLayout());

        JButton exitBtn = new JButton("Wyjdź");

        exitBtn.addActionListener(e -> {
            System.exit(0);
        });

        ramka.add(exitBtn);
        ramka.setLocationRelativeTo(null);
        ramka.setVisible(true);
    }
}
