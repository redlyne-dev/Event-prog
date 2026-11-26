import java.awt.*;
import javax.swing.*;

public class RegistrationForm extends JFrame {

    // ---- UI Components ----
    private JLabel titleLabel;
    private JTextField nameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JRadioButton maleRadio, femaleRadio, otherRadio;
    private ButtonGroup genderGroup;
    private JCheckBox sportsCheck, musicCheck, readingCheck;
    private JComboBox<String> countryBox;
    private JTextArea commentsArea;
    private JButton submitButton, clearButton, exitButton;
    private JLabel statusLabel;

    public RegistrationForm() {
        setTitle("Registration Form");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 600);
        setLocationRelativeTo(null);

        // Main vertical container
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        // ---- Title ----
        titleLabel = new JLabel("Registration Form");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(10));

        // ---- Name ----
        nameField = new JTextField(30);
        mainPanel.add(makeRow(new JLabel("Full Name:"), nameField));

        // ---- Email ----
        emailField = new JTextField(30);
        mainPanel.add(makeRow(new JLabel("Email:"), emailField));

        // ---- Password ----
        passwordField = new JPasswordField(30);
        mainPanel.add(makeRow(new JLabel("Password:"), passwordField));

        // ---- Gender ----
        maleRadio = new JRadioButton("Male");
        femaleRadio = new JRadioButton("Female");
        otherRadio = new JRadioButton("Other");
        genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        genderGroup.add(otherRadio);

        JPanel genderRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        genderRow.add(new JLabel("Gender:"));
        genderRow.add(maleRadio);
        genderRow.add(femaleRadio);
        genderRow.add(otherRadio);
        genderRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(genderRow);

        // ---- Interests ----
        sportsCheck = new JCheckBox("Sports");
        musicCheck = new JCheckBox("Music");
        readingCheck = new JCheckBox("Reading");

        JPanel interestsRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        interestsRow.add(new JLabel("Interests:"));
        interestsRow.add(sportsCheck);
        interestsRow.add(musicCheck);
        interestsRow.add(readingCheck);
        interestsRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(interestsRow);

        // ---- Country ----
        countryBox = new JComboBox<>(new String[]{"Kenya", "Tanzania", "Uganda", "Rwanda"});
        mainPanel.add(makeRow(new JLabel("Country:"), countryBox));

        // ---- Comments ----
        commentsArea = new JTextArea(3, 30);
        commentsArea.setLineWrap(true);
        commentsArea.setWrapStyleWord(true);
        JScrollPane commentsScroll = new JScrollPane(commentsArea);

        JPanel commentsRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        commentsRow.add(new JLabel("Comments:"));
        commentsRow.add(commentsScroll);
        commentsRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(commentsRow);

        mainPanel.add(Box.createVerticalStrut(10));

        // ---- Buttons ----
        submitButton = new JButton("Submit");
        submitButton.setBackground(new Color(0, 150, 0));
        submitButton.setForeground(Color.WHITE);
        submitButton.setOpaque(true);

        clearButton = new JButton("Clear");

        exitButton = new JButton("Exit");
        exitButton.setBackground(new Color(200, 0, 0));
        exitButton.setForeground(Color.WHITE);
        exitButton.setOpaque(true);

        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonRow.add(submitButton);
        buttonRow.add(clearButton);
        buttonRow.add(exitButton);
        buttonRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(buttonRow);

        mainPanel.add(Box.createVerticalStrut(10));

        // ---- Status ----
        statusLabel = new JLabel("Status: Ready");
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(statusLabel);

        add(mainPanel);

        // ---- Event Handlers ----
        submitButton.addActionListener(e -> handleSubmit());
        clearButton.addActionListener(e -> handleClear());
        exitButton.addActionListener(e -> handleExit());

        setVisible(true);
    }

    // Helper: builds a label+field row
    private JPanel makeRow(JComponent label, JComponent field) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        row.add(label);
        row.add(field);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        return row;
    }

    private void handleSubmit() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());

        // Validation
        if (name.isEmpty()) {
            statusLabel.setText("Error: Please enter your name");
            statusLabel.setForeground(Color.RED);
            return;
        }

        if (email.isEmpty() || !email.contains("@")) {
            statusLabel.setText("Error: Please enter a valid email");
            statusLabel.setForeground(Color.RED);
            return;
        }

        if (password.length() < 6) {
            statusLabel.setText("Error: Password must be at least 6 characters");
            statusLabel.setForeground(Color.RED);
            return;
        }

        // Gather gender
        String gender = "Not specified";
        if (maleRadio.isSelected()) gender = "Male";
        else if (femaleRadio.isSelected()) gender = "Female";
        else if (otherRadio.isSelected()) gender = "Other";

        // Gather interests
        StringBuilder interests = new StringBuilder();
        if (sportsCheck.isSelected()) interests.append("Sports ");
        if (musicCheck.isSelected()) interests.append("Music ");
        if (readingCheck.isSelected()) interests.append("Reading ");

        String country = (String) countryBox.getSelectedItem();
        String comments = commentsArea.getText().trim();

        // Show confirmation
        String message = "Registration Successful!\n\n" +
                "Name: " + name + "\n" +
                "Email: " + email + "\n" +
                "Gender: " + gender + "\n" +
                "Interests: " + (interests.length() > 0 ? interests.toString() : "None") + "\n" +
                "Country: " + country + "\n" +
                "Comments: " + (comments.isEmpty() ? "None" : comments);

        JOptionPane.showMessageDialog(this, message,
                "Registration Complete",
                JOptionPane.INFORMATION_MESSAGE);

        statusLabel.setText("Registration submitted successfully!");
        statusLabel.setForeground(new Color(0, 128, 0));
    }

    private void handleClear() {
        nameField.setText("");
        emailField.setText("");
        passwordField.setText("");
        genderGroup.clearSelection();
        sportsCheck.setSelected(false);
        musicCheck.setSelected(false);
        readingCheck.setSelected(false);
        countryBox.setSelectedIndex(0);
        commentsArea.setText("");
        statusLabel.setText("Status: Form cleared");
        statusLabel.setForeground(Color.BLACK);
    }

    private void handleExit() {
        int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to exit?",
                "Confirm Exit",
                JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(RegistrationForm::new);
    }
}