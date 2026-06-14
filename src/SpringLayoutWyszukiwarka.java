import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SpringLayoutWyszukiwarka extends JFrame {
    // Deklaracja komponentów
    private JLabel lblSzukaj;
    private JTextField txtSzukaj;
    private JLabel lblKategoria;
    private JTextField txtKategoria;
    private JButton btnSzukaj;
    private JButton btnReset;
    private JLabel lblWynik;

    public SpringLayoutWyszukiwarka() {
        // Ustawienia okna
        setTitle("Wyszukiwarka (SpringLayout)");
        setSize(450, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        SpringLayout layout = new SpringLayout();
        panel.setLayout(layout);

        lblSzukaj = new JLabel("Szukaj:  ");
        txtSzukaj = new JTextField(18);
        lblKategoria = new JLabel("Kategoria:");
        txtKategoria = new JTextField(18);
        btnSzukaj = new JButton("Szukaj");
        btnReset = new JButton("Resetuj");
        lblWynik = new JLabel("Wpisz frazę i kliknij Szukaj");
        lblWynik.setForeground(Color.GRAY);

        panel.add(lblSzukaj);panel.add(txtSzukaj);panel.add(lblKategoria);panel.add(txtKategoria);panel.add(btnSzukaj);panel.add(btnReset);panel.add(lblWynik);

        layout.putConstraint(SpringLayout.WEST, lblSzukaj, 15, SpringLayout.WEST, panel);
        layout.putConstraint(SpringLayout.NORTH, lblSzukaj, 15, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, txtSzukaj, 10, SpringLayout.EAST, lblSzukaj);
        layout.putConstraint(SpringLayout.NORTH, txtSzukaj, 0, SpringLayout.NORTH, lblSzukaj);
        layout.putConstraint(SpringLayout.EAST, txtSzukaj, -15, SpringLayout.EAST, panel);
        layout.putConstraint(SpringLayout.WEST, lblKategoria, 15, SpringLayout.WEST, panel);
        layout.putConstraint(SpringLayout.NORTH, lblKategoria, 15, SpringLayout.SOUTH, txtSzukaj);
        layout.putConstraint(SpringLayout.WEST, txtKategoria, 0, SpringLayout.WEST, txtSzukaj);
        layout.putConstraint(SpringLayout.NORTH, txtKategoria, 0, SpringLayout.NORTH, lblKategoria);
        layout.putConstraint(SpringLayout.EAST, txtKategoria, -15, SpringLayout.EAST, panel);
        layout.putConstraint(SpringLayout.WEST, btnSzukaj, 0, SpringLayout.WEST, txtKategoria);
        layout.putConstraint(SpringLayout.NORTH, btnSzukaj, 15, SpringLayout.SOUTH, txtKategoria);
        layout.putConstraint(SpringLayout.WEST, btnReset, 10, SpringLayout.EAST, btnSzukaj);
        layout.putConstraint(SpringLayout.NORTH, btnReset, 0, SpringLayout.NORTH, btnSzukaj);
        layout.putConstraint(SpringLayout.WEST, lblWynik, 15, SpringLayout.WEST, panel);
        layout.putConstraint(SpringLayout.NORTH, lblWynik, 15, SpringLayout.SOUTH, btnSzukaj);

        add(panel);
        btnSzukaj.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) {
                String wyrazenie = txtSzukaj.getText().trim();
                String kategoria = txtKategoria.getText().trim();
                if (wyrazenie.isEmpty()) {lblWynik.setForeground(Color.RED);lblWynik.setText("Podaj frazę wyszukiwania!");}
                else {lblWynik.setForeground(new Color(0,0,180));String katInfo = kategoria.isEmpty() ? "wszystkie" : kategoria;lblWynik.setText("Szukam: \"" + wyrazenie + "\" w kategorii: " + katInfo);}
            }}
        );
        btnReset.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) {txtSzukaj.setText("");txtKategoria.setText("");lblWynik.setForeground(Color.GRAY);lblWynik.setText("Wpisz frazę i kliknij Szukaj");}
        });
        setVisible(true);
    }

    public static void main(String[] args) {new SpringLayoutWyszukiwarka();}
}