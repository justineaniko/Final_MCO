package view;
import javax.swing.*;
import java.awt.*;


public class MainView
{
    JFrame frame = new JFrame();
    OpeningPanel op = new OpeningPanel(this);
    EmployeeLogin login = new EmployeeLogin(this);
    EmployeeSelection operations = new EmployeeSelection(this);

    public MainView() {

        frame.setSize(1200, 800);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        op.setBounds(0, 0, 1200, 800);
        frame.add(op);

        frame.setVisible(true);
    }

    public void showOpeningPanel() {
        frame.getContentPane().removeAll();
        op.setBounds(0, 0, 1200, 800);
        frame.add(op);
        frame.revalidate();
        frame.repaint();
    }

    public void showEmployeeLogin() {
        frame.getContentPane().removeAll();
        login.setBounds(0, 0, 1200, 800);
        frame.add(login);

        frame.revalidate();
        frame.repaint();
    }

    public void showEmployeeSelection() {
        frame.getContentPane().removeAll();
        // if your constructor needs MainView
        operations.setBounds(0, 0, 1200, 800);
        frame.add(operations);

        frame.revalidate();
        frame.repaint();
    }
}
}



