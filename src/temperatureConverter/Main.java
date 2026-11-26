/*
 * Main class - entry point of the application.
 */
package temperatureConverter;

import javax.swing.SwingUtilities;
import javax.swing.JFrame;

public class Main {

    public static void main(String[] args) {
        // Build and show the GUI on the Event Dispatch Thread
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                JFrame frame = new JFrame("Temperature Converter");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(500, 550);
                frame.setLocationRelativeTo(null); // center window
                frame.add(new ConverterPanel());
                frame.setVisible(true);
            }
        });
    }
}
