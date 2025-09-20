package View;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class StatisticsView extends JPanel {

    private JLabel successfulPledgesLabel;
    private JLabel rejectedPledgesLabel;
    private JButton backButton;

    public StatisticsView() {
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Pledge Statistics", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        add(titleLabel, BorderLayout.NORTH);

        JPanel statsPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        
        successfulPledgesLabel = new JLabel("0", SwingConstants.CENTER);
        successfulPledgesLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        
        rejectedPledgesLabel = new JLabel("0", SwingConstants.CENTER);
        rejectedPledgesLabel.setFont(new Font("Arial", Font.PLAIN, 20));

        statsPanel.add(new JLabel("Successful Pledges:", SwingConstants.RIGHT));
        statsPanel.add(successfulPledgesLabel);
        statsPanel.add(new JLabel("Rejected Pledges:", SwingConstants.RIGHT));
        statsPanel.add(rejectedPledgesLabel);

        add(statsPanel, BorderLayout.CENTER);

        backButton = new JButton("Back to Project List");
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }
    
    public void updateStatistics(int successfulCount, int rejectedCount) {
        successfulPledgesLabel.setText(String.valueOf(successfulCount));
        rejectedPledgesLabel.setText(String.valueOf(rejectedCount));
    }

    public JButton getBackButton() {
        return backButton;
    }
}