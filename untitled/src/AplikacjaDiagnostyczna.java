import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class AplikacjaDiagnostyczna extends JFrame {
    private JTextArea logArea;
    private HashMap<Character, Integer> mapaZnakow = new HashMap<>();

    public AplikacjaDiagnostyczna() {
        super("Aplikacja Diagnostyczna Zdarzeń");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setSize(500, 400);
        setLayout(new BorderLayout());

        logArea = new JTextArea();
        logArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(logArea);

        JButton wyczyscBtn = new JButton("Wyczyść logi");
        JButton zamknijBtn = new JButton("Zamknij");

        JPanel panel = new JPanel();
        panel.add(wyczyscBtn);
        panel.add(zamknijBtn);

        add(scrollPane, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        wyczyscBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                logArea.setText("");
                mapaZnakow.clear();
            }
        });


        logArea.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                log("MYSZ: Kliknięcie w: [" + e.getX() + ", " + e.getY() + "]");
            }
        });


        logArea.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char znak = e.getKeyChar();
                mapaZnakow.put(znak, mapaZnakow.getOrDefault(znak, 0) + 1);
                log("KLAWISZ: '" + znak + "' (liczba wystąpień: " + mapaZnakow.get(znak) + ")");
            }
        });


        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int decyzja = JOptionPane.showConfirmDialog(
                        AplikacjaDiagnostyczna.this,
                        "Czy na pewno chcesz zamknąć aplikację?",
                        "Potwierdzenie zamknięcia",
                        JOptionPane.YES_NO_OPTION
                );
                if (decyzja == JOptionPane.YES_OPTION) {
                    dispose();
                }
            }
        });
        
        zamknijBtn.addActionListener(e -> {
            dispatchEvent(new WindowEvent(this, WindowEvent.WINDOW_CLOSING));
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void log(String tekst) {
        logArea.append(tekst + "\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AplikacjaDiagnostyczna::new);
    }
}
