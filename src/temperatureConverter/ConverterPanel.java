/*
 * ConverterPanel class - builds the graphical interface.
 * Extends JPanel (inheritance) and overrides paintComponent (polymorphism).
 */
package temperatureConverter;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ConverterPanel extends JPanel {

    private JTextField inputField;
    private JComboBox<String> fromBox;
    private JComboBox<String> toBox;
    private JLabel resultLabel;

    // Array of supported units (demonstrates arrays)
    private String[] units = {"Celsius", "Fahrenheit", "Kelvin", "Rankine"};

    // Colors used throughout the UI
    private static final Color PRIMARY = new Color(25, 118, 210);
    private static final Color PRIMARY_DARK = new Color(13, 71, 161);
    private static final Color ACCENT = new Color(255, 152, 0);
    private static final Color CARD = Color.WHITE;
    private static final Color TEXT_DARK = new Color(33, 33, 33);

    public ConverterPanel() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        // Title section (colored header card)
        JPanel titlePanel = new JPanel(new GridLayout(2, 1));
        titlePanel.setOpaque(true);
        titlePanel.setBackground(PRIMARY);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(18, 10, 18, 10));
        JLabel title = new JLabel("Temperature Converter", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        JLabel subtitle = new JLabel("Convert between Celsius, Fahrenheit, Kelvin and Rankine", SwingConstants.CENTER);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(new Color(227, 242, 253));
        titlePanel.add(title);
        titlePanel.add(subtitle);
        add(titlePanel, BorderLayout.NORTH);

        // Form section (white card)
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(true);
        formPanel.setBackground(CARD);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(187, 222, 251), 2, true),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 8, 10, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("SansSerif", Font.BOLD, 14);
        Font fieldFont = new Font("SansSerif", Font.PLAIN, 14);

        // Temperature input
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel inputLabel = new JLabel("Temperature:");
        inputLabel.setFont(labelFont);
        inputLabel.setForeground(TEXT_DARK);
        formPanel.add(inputLabel, gbc);
        gbc.gridx = 1;
        inputField = new JTextField(15);
        inputField.setFont(fieldFont);
        inputField.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(PRIMARY, 1, true),
                BorderFactory.createEmptyBorder(4, 6, 4, 6)));
        formPanel.add(inputField, gbc);

        // Source unit dropdown
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel fromLabel = new JLabel("From:");
        fromLabel.setFont(labelFont);
        fromLabel.setForeground(TEXT_DARK);
        formPanel.add(fromLabel, gbc);
        gbc.gridx = 1;
        fromBox = new JComboBox<String>();
        // Populate using a loop (demonstrates loop + array)
        for (int i = 0; i < units.length; i++) {
            fromBox.addItem(units[i]);
        }
        fromBox.setFont(fieldFont);
        fromBox.setBackground(Color.WHITE);
        formPanel.add(fromBox, gbc);

        // Target unit dropdown
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel toLabel = new JLabel("To:");
        toLabel.setFont(labelFont);
        toLabel.setForeground(TEXT_DARK);
        formPanel.add(toLabel, gbc);
        gbc.gridx = 1;
        toBox = new JComboBox<String>(units);
        toBox.setFont(fieldFont);
        toBox.setBackground(Color.WHITE);
        formPanel.add(toBox, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        buttonPanel.setOpaque(false);
        JButton convertBtn = new JButton("Convert");
        convertBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        convertBtn.setBackground(PRIMARY);
        convertBtn.setForeground(Color.WHITE);
        convertBtn.setFocusPainted(false);
        convertBtn.setBorder(BorderFactory.createEmptyBorder(8, 24, 8, 24));
        JButton clearBtn = new JButton("Clear");
        clearBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        clearBtn.setBackground(ACCENT);
        clearBtn.setForeground(Color.WHITE);
        clearBtn.setFocusPainted(false);
        clearBtn.setBorder(BorderFactory.createEmptyBorder(8, 24, 8, 24));
        buttonPanel.add(convertBtn);
        buttonPanel.add(clearBtn);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        add(formPanel, BorderLayout.CENTER);

        // Result section (colored card)
        JPanel resultPanel = new JPanel(new BorderLayout());
        resultPanel.setOpaque(true);
        resultPanel.setBackground(new Color(227, 242, 253));
        resultPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(PRIMARY, 2, true),
                BorderFactory.createEmptyBorder(14, 10, 14, 10)));
        resultLabel = new JLabel("Result: --", SwingConstants.CENTER);
        resultLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        resultLabel.setForeground(PRIMARY_DARK);
        resultPanel.add(resultLabel, BorderLayout.CENTER);
        add(resultPanel, BorderLayout.SOUTH);

        // Default selections
        fromBox.setSelectedIndex(0);
        toBox.setSelectedIndex(1);

        // Event handling
        convertBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                convert();
            }
        });

        clearBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clear();
            }
        });
    }

    private void convert() {
        String text = inputField.getText().trim();

        // Empty input check
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a temperature value.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double value;
        try {
            value = Double.parseDouble(text);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid number. Please enter a valid numeric value.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // NaN and Infinity check
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            JOptionPane.showMessageDialog(this, "Value must be a finite number (not NaN or Infinity).",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String from = (String) fromBox.getSelectedItem();
        String to = (String) toBox.getSelectedItem();

        try {
            Temperature temp = new Temperature(value, from);
            double result = temp.convertTo(to);
            String symbol = getSymbol(to);
            resultLabel.setText(String.format("Result: %.2f %s", result, symbol));
            resultLabel.setForeground(new Color(27, 94, 32));
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Temperature Error", JOptionPane.ERROR_MESSAGE);
            resultLabel.setForeground(PRIMARY_DARK);
        }
    }

    private void clear() {
        inputField.setText("");
        fromBox.setSelectedIndex(0);
        toBox.setSelectedIndex(1);
        resultLabel.setText("Result: --");
        resultLabel.setForeground(PRIMARY_DARK);
    }

    private String getSymbol(String unit) {
        if (unit.equals("Celsius")) {
            return "°C";
        } else if (unit.equals("Fahrenheit")) {
            return "°F";
        } else if (unit.equals("Kelvin")) {
            return "K";
        } else if (unit.equals("Rankine")) {
            return "°R";
        }
        return "";
    }

    // Polymorphism: override paintComponent to draw a colorful gradient background
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = getWidth();
        int h = getHeight();
        GradientPaint gp = new GradientPaint(0, 0, new Color(227, 242, 253),
                0, h, new Color(187, 222, 251));
        g2.setPaint(gp);
        g2.fillRect(0, 0, w, h);
    }
}
