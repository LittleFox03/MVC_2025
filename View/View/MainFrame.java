package View;

import javax.swing.*;
import java.awt.*;


public class MainFrame extends JFrame {
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel mainPanel = new JPanel(cardLayout);

    public MainFrame() {
        setTitle("Crowdfunding CS Camp");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null); // Center the frame on the screen
        add(mainPanel);
    }


    public void addView(JPanel view, String name) {
        mainPanel.add(view, name);
    }

    public void showView(String name) {
        cardLayout.show(mainPanel, name);
    }
}