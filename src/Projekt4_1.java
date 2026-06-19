import javax.swing.*;
import java.awt.*;
import java.io.*;

public class Projekt4_1 extends JFrame {

    private JTextArea poleTekstowe;
    private JComboBox<String> wyborKodowania;
    private JButton przyciskZapisz;

    public Projekt4_1() {
        // glowne okno
        setTitle("Prosty Edytor Tekstowy");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // pole tekstowe
        poleTekstowe = new JTextArea();
        poleTekstowe.setFont(new Font("Arial", Font.PLAIN, 14));
        add(new JScrollPane(poleTekstowe), BorderLayout.CENTER);

        // panel zeby zapisac z opcjami
        JPanel panelDolny = new JPanel();

        String[] kodowania = {"UTF8", "ISO8859_2", "Cp1250"};
        wyborKodowania = new JComboBox<>(kodowania);

        przyciskZapisz = new JButton("Zapisz do pliku");

        panelDolny.add(new JLabel("Wybierz kodowanie:"));
        panelDolny.add(wyborKodowania);
        panelDolny.add(przyciskZapisz);

        add(panelDolny, BorderLayout.SOUTH);

        przyciskZapisz.addActionListener(e -> zapiszPlik());
    }

    private void zapiszPlik() {
        JFileChooser fileChooser = new JFileChooser();
        int wynik = fileChooser.showSaveDialog(this);

        if (wynik == JFileChooser.APPROVE_OPTION) {
            File plik = fileChooser.getSelectedFile();
            String kodowanie = (String) wyborKodowania.getSelectedItem();

            try (FileOutputStream fos = new FileOutputStream(plik);
                 OutputStreamWriter osw = new OutputStreamWriter(fos, kodowanie)) {

                String tekst = poleTekstowe.getText();
                osw.write(tekst);

                JOptionPane.showMessageDialog(this,
                        "Plik został zapisany pomyślnie z kodowaniem " + kodowanie,
                        "Sukces", JOptionPane.INFORMATION_MESSAGE);

            } catch (UnsupportedEncodingException ex) {
                JOptionPane.showMessageDialog(this,
                        "Wybrane kodowanie nie jest obsługiwane: " + kodowanie,
                        "Błąd kodowania", JOptionPane.ERROR_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this,
                        "Wystąpił błąd podczas zapisu pliku:\n" + ex.getMessage(),
                        "Błąd wejścia/wyjścia", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Projekt4_1 edytor = new Projekt4_1();
            edytor.setVisible(true);
        });
    }
}