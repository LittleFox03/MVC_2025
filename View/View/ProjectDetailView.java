package View;

import Model.Project;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.border.EmptyBorder;

public class ProjectDetailView extends JPanel {

    private JLabel projectNameLabel, fundingGoalLabel, currentFundingLabel, deadlineLabel;
    private JProgressBar fundingProgressBar;
    private JButton backButton, pledgeButton;

    public ProjectDetailView() {
        setLayout(new BorderLayout()); setBorder(new EmptyBorder(15,15,15,15));
        JPanel detailsPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        projectNameLabel=new JLabel(); fundingGoalLabel=new JLabel();
        currentFundingLabel=new JLabel(); deadlineLabel=new JLabel();
        detailsPanel.add(new JLabel("Project Name:")); detailsPanel.add(projectNameLabel);
        detailsPanel.add(new JLabel("Funding Goal:")); detailsPanel.add(fundingGoalLabel);
        detailsPanel.add(new JLabel("Currently Raised:")); detailsPanel.add(currentFundingLabel);
        detailsPanel.add(new JLabel("Deadline:")); detailsPanel.add(deadlineLabel);
        
        fundingProgressBar=new JProgressBar(0,100); fundingProgressBar.setStringPainted(true);
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        backButton=new JButton("Back to Project List"); pledgeButton=new JButton("Pledge to this Project");
        bottomPanel.add(backButton); bottomPanel.add(pledgeButton);
        
        add(detailsPanel, BorderLayout.NORTH); add(fundingProgressBar, BorderLayout.CENTER); add(bottomPanel, BorderLayout.SOUTH);
    }

    public void displayProjectDetails(Project p) {
        if(p!=null){
            projectNameLabel.setText(p.getName());
            fundingGoalLabel.setText(String.format("%,.2f",p.getFundingGoal()));
            currentFundingLabel.setText(String.format("%,.2f",p.getCurrentFunding()));
            deadlineLabel.setText(p.getDeadline());
            int prog=0;if(p.getFundingGoal()>0){prog=(int)((p.getCurrentFunding()/p.getFundingGoal())*100);}
            fundingProgressBar.setValue(prog);
            pledgeButton.setEnabled(p.isProjectActive());
            if(!p.isProjectActive()) pledgeButton.setText("Project Closed");
            else pledgeButton.setText("Pledge to this Project");
        }
    }
    public JButton getBackButton(){return backButton;}
    public JButton getPledgeButton(){return pledgeButton;}
}