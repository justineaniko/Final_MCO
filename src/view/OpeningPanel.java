package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class OpeningPanel extends JPanel {

    private final JButton customerButton;
    private final JButton employeeButton;
    private final Image backgroundImage;
    private final JTextArea intro;

    public OpeningPanel(MainView MainView) {
        setLayout(null);
        backgroundImage = new ImageIcon("src/grocery_front.jpg").getImage();

        // ---------------------
        // INTRO TEXT BOX
        // ---------------------
        String introText =
                        "===============================================\n" +
                        "                   WELCOME TO\n" +
                        "       'MAJOR SAVINGS PO!' Convenience Store\n" +
                        "                  省大钱啦！便利店\n" +
                        "===============================================";

        intro = new JTextArea(introText);
        intro.setEditable(false);
        intro.setForeground(Color.WHITE);
        intro.setFont(new Font("Monospaced", Font.BOLD, 20));

        intro.setOpaque(true);
        intro.setBackground(new Color(0, 0, 0, 140));

        intro.setBounds(230, 50, 800, 160);
        add(intro);

        customerButton = new JButton("Customer");
        employeeButton = new JButton("Employee");

        Font btnFont = new Font("Arial", Font.BOLD, 16);
        customerButton.setFont(btnFont);
        employeeButton.setFont(btnFont);

        customerButton.setBackground(Color.WHITE);
        employeeButton.setBackground(Color.WHITE);

        customerButton.setSize(140, 45);
        employeeButton.setSize(140, 45);

        add(customerButton);
        add(employeeButton);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);

        int panelW = getWidth();

        int totalWidth = customerButton.getWidth() + 40 + employeeButton.getWidth();

        int startX = (panelW - totalWidth) / 2;
        int posY = 350;

        customerButton.setLocation(startX, posY);
        employeeButton.setLocation(startX + customerButton.getWidth() + 40, posY);
    }

    public JButton getEmployeeButton() {
        return employeeButton;
    }

    employeeButton.addActionListener(e -> MainView.showEmployeeLogin());

}
