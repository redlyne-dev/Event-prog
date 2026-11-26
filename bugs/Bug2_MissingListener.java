import java.awt.*;
import javax.swing.*;

public class Bug2_MissingListener extends JFrame {

    private JLabel countLabel;
    private JButton incrementButton;
    private int count = 0;

    public Bug2_MissingListener() {
        setTitle("Bug 2 - Missing Listener");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        countLabel = new JLabel("Count: 0");
        countLabel.setFont(new Font("Arial", Font.BOLD, 20));

        incrementButton = new JButton("Increment");

        // BUG: No ActionListener added to the button!
        // The button does nothing when clicked.
        //
        // OBSERVATION INTENT:
        // 1. Run the program.
        // 2. Click the "Increment" button repeatedly.
        // 3. Notice that the label still says "Count: 0".
        // 4. Notice that the button visually presses down and releases,
        //    so the click IS being registered by Swing.
        // 5. Nothing is broken visually or thrown as an exception —
        //    the button simply has no listener wired up to react.
        // 6. This shows that a JButton can exist and be clicked
        //    without any handler; it just silently does nothing.
        //
        // FIX (for reference, not applied here):
           incrementButton.addActionListener(e -> {
               count++;
               countLabel.setText("Count: " + count);
           });

        add(countLabel);
        add(incrementButton);
        setSize(300, 150);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Bug2_MissingListener().setVisible(true);
        });
    }
}