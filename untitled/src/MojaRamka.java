import java.awt.event.*;
import javax.swing.*;

class MojaRamka extends JFrame {
    private JLabel etykieta;

    public MojaRamka() {
        super("Przykład 1");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 150);
        setLayout(new java.awt.FlowLayout());

        JButton przycisk = new JButton("Zmień tekst");
        etykieta = new JLabel("Początkowy tekst.");
        przycisk.addActionListener(new KliknijSluchacz());

        add(etykieta);
        add(przycisk);

        setLocationRelativeTo(null);
        setVisible(true);
    }


    class KliknijSluchacz implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            etykieta.setText("Tekst zmieniony przez Inner Class!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MojaRamka::new);
    }
}
