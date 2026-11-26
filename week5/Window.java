import javax.swing.*;

public class Window {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            createAndShowWindow();
        });
    }

    private static void createAndShowWindow() {
        // main window
        JFrame frame = new JFrame("Swing App");

        // exit
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // window size
        frame.setSize(500, 400);
        frame.setLocationRelativeTo(null);

        // setting window on screen
        frame.setVisible(true);

        System.out.println("Window created: " + Thread.currentThread().getName());
    }
}   