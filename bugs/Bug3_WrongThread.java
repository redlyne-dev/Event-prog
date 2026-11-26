import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class Bug3_WrongThread extends JFrame {

    private JLabel timeLabel;
    private JButton startButton;

    // NOTE: `volatile` is required here because this field is written by
    // the EDT (button click) and read by a background thread (the clock loop).
    // Without it, the background thread may cache a stale value and never
    // see the update, so the loop could keep running after stop.
    private volatile boolean running = false;

    public Bug3_WrongThread() {
        setTitle("Bug 3 - Wrong Thread (FIXED)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        timeLabel = new JLabel("Time: ");
        timeLabel.setFont(new Font("Arial", Font.BOLD, 16));

        startButton = new JButton("Start Clock");

        startButton.addActionListener(e -> {
            running = true;
            startButton.setEnabled(false); // prevent spawning multiple clocks

            new Thread(() -> {
                while (running) {

                    // ------------------------------------------------------------
                    // BUG (original): GUI updated directly from a background thread.
                    // Swing components must ONLY be touched on the Event Dispatch
                    // Thread (EDT). This line was the violation:
                    //
                    //     timeLabel.setText("Time: " + new Date());
                    //
                    // It often "works" because setText on a JLabel is a tiny
                    // operation and the 1-second interval rarely collides with
                    // an EDT paint. But it is still a race condition and can
                    // produce flicker, frozen labels, missed repaints, or
                    // exceptions deep inside Swing (RepaintManager, EventQueue).
                    // ------------------------------------------------------------

                    // FIX: compute the value on the background thread...
                    final String now = "Time: " + new Date();

                    // ...then hand the GUI update back to the EDT.
                    SwingUtilities.invokeLater(() -> timeLabel.setText(now));

                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException ex) {
                        ex.printStackTrace();
                    }
                }
            }).start();
        });

        add(timeLabel);
        add(startButton);
        setSize(350, 150);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        // Correct: create and show the GUI on the EDT.
        SwingUtilities.invokeLater(() -> {
            new Bug3_WrongThread().setVisible(true);
        });
    }
}