package view;

import javax.swing.*;
import java.awt.*;

public class EmployeeLogin extends JPanel {

    private JPasswordField passwordField;
    private JButton submitButton;
    private JButton cancelButton;
    private MainView mainView;

    private static final String EMPLOYEE_PASSWORD = "PoMajor24";

    public EmployeePasswordPanel(MainView mainView) {
        this.mainView = mainView;
        setLayout(null);

        JLabel label = new JLabel("Enter Employee Password:");
        label.setBounds(450, 250, 300, 30);

        passwordField = new JPasswordField();
        passwordField.setBounds(450, 280, 300, 30);

        submitButton = new JButton("Submit");
        submitButton.setBounds(450, 330, 120, 35);

        cancelButton = new JButton("Cancel");
        cancelButton.setBounds(630, 330, 120, 35);

        add(label);
        add(passwordField);
        add(submitButton);
        add(cancelButton);

        // When user clicks submit: check password
        submitButton.addActionListener(e -> {
            String entered = new String(passwordField.getPassword());
            if (entered.equals(EMPLOYEE_PASSWORD)) {
                // password correct → go to employee page
                mainView.showEmployeeSelection();
            } else {
                // wrong → show error + go back to home
                JOptionPane.showMessageDialog(this,
                        "Incorrect password.",
                        "Access Denied",
                        JOptionPane.ERROR_MESSAGE);
                mainView.showOpeningPanel();
            }
        });

        // If they press cancel → go back
        cancelButton.addActionListener(e -> mainView.showOpeningPanel());
    }
}
