package miniCalculator;

import java.awt.*;
import java.awt.event.*;

public class MiniAWTCalculator extends Frame implements ActionListener {

    private final TextField tfA = new TextField();
    private final TextField tfB = new TextField();
    private final Choice opChoice = new Choice();
    private final Button btnCalc = new Button("calculate");
    private final TextField tfResult = new TextField();

    private final Label lblStatus = new Label(" "); // pentru erori

    public MiniAWTCalculator() {
        super("mini AWT calculator");

        setSize(560, 260);
        setResizable(false);
        setLayout(new GridBagLayout());

        // operatiile disponibile
        opChoice.add("+");
        opChoice.add("-");
        opChoice.add("*");
        opChoice.add("/");

        // rezultatul read-only
        tfResult.setEditable(false);

        btnCalc.addActionListener(this);

        // inchiderea ferestei
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        // crearea layout-ului
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 10, 8, 10);
        c.fill = GridBagConstraints.HORIZONTAL;

        // Row 0
        addRow(c, 0, new Label("enter first number"), tfA);

        // Row 1
        addRow(c, 1, new Label("choose operation"), opChoice);

        // Row 2
        addRow(c, 2, new Label("enter second number"), tfB);

        // Row 3 (button spans right column)
        c.gridx = 0; c.gridy = 3; c.weightx = 0;
        add(new Label(""), c);
        c.gridx = 1; c.gridy = 3; c.weightx = 1;
        add(btnCalc, c);

        // Row 4 (result)
        addRow(c, 4, new Label("result is"), tfResult);

        // Row 5 (status message spans both columns)
        c.gridx = 0; c.gridy = 5; c.gridwidth = 2; c.weightx = 1;
        lblStatus.setForeground(Color.RED);
        add(lblStatus, c);

        setVisible(true);
    }

    private void addRow(GridBagConstraints c, int row, Component left, Component right) {
        c.gridwidth = 1;

        c.gridx = 0; c.gridy = row; c.weightx = 0.35;
        add(left, c);

        c.gridx = 1; c.gridy = row; c.weightx = 0.65;
        add(right, c);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        lblStatus.setText(" ");
        tfResult.setText("");

        double a, b;

        try {
            a = parseDoubleStrict(tfA.getText());
            b = parseDoubleStrict(tfB.getText());
        } catch (NumberFormatException ex) {
            lblStatus.setText("Input invalid: introdu numere reale (ex: 12, 3.5, -7).");
            return;
        }

        String op = opChoice.getSelectedItem();
        double res;

        switch (op) {
            case "+" -> res = a + b;
            case "-" -> res = a - b;
            case "*" -> res = a * b;
            case "/" -> {
                if (b == 0.0) {
                    lblStatus.setText("Eroare: împărțirea la 0 nu este permisă.");
                    return;
                }
                res = a / b;
            }
            default -> {
                lblStatus.setText("Eroare internă: operație necunoscută.");
                return;
            }
        }

        // Afișare frumoasă: dacă e întreg, îl arăt ca întreg; altfel cu zecimale normale
        tfResult.setText(formatNumber(res));
    }

    private double parseDoubleStrict(String s) {
        if (s == null) throw new NumberFormatException();
        s = s.trim();
        if (s.isEmpty()) throw new NumberFormatException();
        // Acceptă și virgula ca separator zecimal (util în RO)
        s = s.replace(',', '.');
        return Double.parseDouble(s);
    }

    private String formatNumber(double x) {
        // daca avem un rezultat de ex 5.0 il afiseaza direct 5
        if (x == Math.rint(x)) {
            long asLong = (long) x;
            return Long.toString(asLong);
        }
        return Double.toString(x);
    }

    public static void main(String[] args) {
        new MiniAWTCalculator();
    }
}
