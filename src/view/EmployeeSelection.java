package view;

import javax.swing.*;
import java.awt.*;
import java.lang.*;

public class EmployeeSelection extends JPanel {
    private final JButton option1;
    private final JButton option2;
    private final JButton option3;
    private final JButton option4;
    private final JButton option5;
    private final JButton option6;

    public EmployeeSelection(MainView MainView) {
        option1 = new JButton("Add to Inventory");
        option2 = new JButton("View Inventory");
        option3 = new JButton("Update Product Quantity");
        option4 = new JButton("Load Transactions");
        option5 = new JButton("Check Low Stock");
        option6 = new JButton("Quit");

        option1.setBounds(300, 400, 120, 40);
        option1.setBackground(Color.WHITE);

        option2.setBounds(300, 400, 120, 40);
        option2.setBackground(Color.WHITE);

        option3.setBounds(300, 400, 120, 40);
        option3.setBackground(Color.WHITE);

        option4.setBounds(300, 400, 120, 40);
        option4.setBackground(Color.WHITE);

        option5.setBounds(300, 400, 120, 40);
        option5.setBackground(Color.WHITE);

        option6.setBounds(300, 400, 120, 40);
        option6.setBackground(Color.WHITE);


        String welcomeText =
                        "===============================================\n" +
                        "              Welcome Employee\n" +
                        "===============================================";

        JTextArea employeeWc = new JTextArea(welcomeText);
        employeeWc.setEditable(false);
        employeeWc.setOpaque(false);
        employeeWc.setForeground(Color.WHITE);
        employeeWc.setFont(new Font("Monospaced", Font.BOLD, 20)); // makes alignment look clean
        employeeWc.setBounds(150, 80, 800, 200);


        add(employeeWc);
        add(option1);
        add(option2);
        add(option3);
        add(option4);
        add(option5);
        add(option6);
        setBackground(Color.DARK_GRAY);
        setLayout(null);
    }
}
