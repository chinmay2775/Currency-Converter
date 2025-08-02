import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CurrencyConverter extends JFrame implements ActionListener {

    String[] currencies = {"INR", "USD", "EUR", "GBP", "JPY"};
    // Example rates as per 1 USD
    double[] rates = {83.10, 1.0, 0.92, 0.78, 156.99};

    JComboBox<String> fromBox, toBox;
    JTextField amountField, resultField;
    JButton convertButton;

    public CurrencyConverter() {
        setTitle("Colorful Currency Converter");
        setSize(400, 270);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(245, 245, 250));
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.BLUE, 2, true),
            "Currency Converter",
            2, 1, new Font("Arial", Font.BOLD, 18), Color.MAGENTA
        ));
        panel.setLayout(null);

        JLabel fromLabel = new JLabel("From:");
        fromLabel.setBounds(40, 40, 80, 25);
        fromLabel.setForeground(new Color(3, 102, 214));
        fromLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        panel.add(fromLabel);

        fromBox = new JComboBox<>(currencies);
        fromBox.setBounds(120, 40, 90, 25);
        fromBox.setBackground(new Color(230, 245, 250));
        fromBox.setFont(new Font("SansSerif", Font.PLAIN, 14));
        panel.add(fromBox);

        JLabel toLabel = new JLabel("To:");
        toLabel.setBounds(220, 40, 40, 25);
        toLabel.setForeground(new Color(232, 58, 123));
        toLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        panel.add(toLabel);

        toBox = new JComboBox<>(currencies);
        toBox.setBounds(260, 40, 90, 25);
        toBox.setBackground(new Color(244, 232, 255));
        toBox.setFont(new Font("SansSerif", Font.PLAIN, 14));
        panel.add(toBox);

        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(40, 80, 80, 30);
        amountLabel.setForeground(new Color(53, 199, 89));
        amountLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        panel.add(amountLabel);

        amountField = new JTextField();
        amountField.setBounds(120, 80, 230, 30);
        amountField.setFont(new Font("SansSerif", Font.PLAIN, 16));
        amountField.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        panel.add(amountField);

        convertButton = new JButton("Convert");
        convertButton.setBounds(140, 120, 120, 35);
        convertButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        convertButton.setBackground(new Color(255, 193, 7));
        convertButton.setForeground(Color.BLACK);
        convertButton.addActionListener(this);
        convertButton.setFocusPainted(false);
        convertButton.setBorder(BorderFactory.createRaisedBevelBorder());
        panel.add(convertButton);

        JLabel resultLabel = new JLabel("Result:");
        resultLabel.setBounds(40, 170, 80, 25);
        resultLabel.setForeground(new Color(28, 110, 166));
        resultLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        panel.add(resultLabel);

        resultField = new JTextField();
        resultField.setBounds(120, 170, 230, 30);
        resultField.setFont(new Font("SansSerif", Font.PLAIN, 16));
        resultField.setEditable(false);
        resultField.setForeground(new Color(153, 27, 119));
        resultField.setBackground(new Color(232, 241, 255));
        panel.add(resultField);

        add(panel);
        setVisible(true);
    }

    // Conversion logic
    @Override
    public void actionPerformed(ActionEvent e) {
        int from = fromBox.getSelectedIndex();
        int to = toBox.getSelectedIndex();
        String input = amountField.getText().trim();
        try {
            double amt = Double.parseDouble(input);
            double base = amt / rates[from];
            double converted = base * rates[to];
            resultField.setText(String.format("%.2f %s", converted, currencies[to]));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid numeric amount!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        // Use a nicer look and feel for color support
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception ignored) {}
        new CurrencyConverter();
    }
}
