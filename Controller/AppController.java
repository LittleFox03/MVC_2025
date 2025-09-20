package Controller;

import Model.*;
import Controller.ProjectService;
import View.*;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.ListSelectionEvent;

public class AppController {

    private List<Project> allProjects;
    private List<User> allUsers;
    private List<Category> allCategories;
    private List<Pledge> allPledges;
    private List<RewardTier> allRewardTiers;
    private User currentUser;
    private Project currentProject;
    private int rejectedPledgeCount = 0;
    
    private final DataLoader dataLoader;
    private final MainFrame mainFrame;
    private final ProjectService projectService;
    private final LoginView loginView;
    private final ProjectListView projectListView;
    private final ProjectDetailView projectDetailView;
    private final StatisticsView statisticsView;

    public static final String LOGIN_VIEW = "Login";
    public static final String PROJECT_LIST_VIEW = "ProjectList";
    public static final String PROJECT_DETAIL_VIEW = "ProjectDetail";
    public static final String STATISTICS_VIEW = "Statistics";

    public AppController(DataLoader dL, MainFrame mF, LoginView lV, ProjectListView pLV, ProjectDetailView pDV, StatisticsView sV) {
        this.dataLoader = dL;
        this.mainFrame = mF;
        this.loginView = lV;
        this.projectListView = pLV;
        this.projectDetailView = pDV;
        this.statisticsView = sV;
        this.projectService = new ProjectService();
    }

    public List<Project> getAllProjects() { return allProjects; }
    public List<RewardTier> getAllRewardTiers() { return allRewardTiers; }
    public List<Pledge> getAllPledges() { return allPledges; }
    
    public void run() {
        loadData();
        setupViews();
        attachListeners();
        mainFrame.showView(LOGIN_VIEW);
        mainFrame.setVisible(true);
    }
    
    private void loadData() {
        allProjects = dataLoader.getProjects();
        allUsers = dataLoader.getUsers();
        allCategories = dataLoader.getCategories();
        allPledges = dataLoader.getPledges();
        allRewardTiers = dataLoader.getRewardTiers();
    }
    
    private void setupViews() {
        mainFrame.addView(loginView, LOGIN_VIEW);
        mainFrame.addView(projectListView, PROJECT_LIST_VIEW);
        mainFrame.addView(projectDetailView, PROJECT_DETAIL_VIEW);
        mainFrame.addView(statisticsView, STATISTICS_VIEW);
        projectListView.setCategoryFilterOptions(allCategories);
    }

    private void updateProjectListView() {
        String sText = (String) projectListView.getSearchField().getText();
        String sCat = (String) projectListView.getCategoryFilter().getSelectedItem();
        int sIdx = projectListView.getSortOptions().getSelectedIndex();
        List<Project> filtered = projectService.filterAndSortProjects(allProjects, sText, sCat, sIdx, allCategories);
        projectListView.setProjectList(filtered);
    }

    private void handleProjectSelection(ListSelectionEvent event) {
        if (!event.getValueIsAdjusting()) {
            currentProject = projectListView.getJList().getSelectedValue();
            if (currentProject != null) {
                projectDetailView.displayProjectDetails(currentProject);
                mainFrame.showView(PROJECT_DETAIL_VIEW);
            }
        }
    }

    private void handlePledge() {
        if (currentProject == null) return;
        List<RewardTier> tiers = allRewardTiers.stream()
            .filter(t -> t.getProjectId().equals(currentProject.getId()) && t.getQuantity() > 0)
            .collect(Collectors.toList());
            
        if (tiers.isEmpty()) {
            JOptionPane.showMessageDialog(mainFrame, "This project has no available rewards.");
            return;
        }

        JComboBox<RewardTier> cb = new JComboBox<>(tiers.toArray(new RewardTier[0]));
        JTextField amtFld = new JTextField("0.00");
        int opt = JOptionPane.showConfirmDialog(mainFrame, new Object[]{"Reward:", cb, "Amount:", amtFld}, "Pledge", JOptionPane.OK_CANCEL_OPTION);
        
        if (opt == JOptionPane.OK_OPTION) {
            try {
                double pAmt = Double.parseDouble(amtFld.getText());
                RewardTier sTier = (RewardTier) cb.getSelectedItem();
                
                if (pAmt < sTier.getPledgeAmount()) {
                    JOptionPane.showMessageDialog(mainFrame, "Amount is less than minimum pledge.", "Rejected", JOptionPane.ERROR_MESSAGE);
                    rejectedPledgeCount++;
                    return;
                }
                currentProject.addFunding(pAmt);
                sTier.decrementQuantity();
                allPledges.add(new Pledge(allPledges.size() + 1, pAmt, currentUser.getId(), currentProject.getId()));
                projectDetailView.displayProjectDetails(currentProject);
                JOptionPane.showMessageDialog(mainFrame, "Pledge successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(mainFrame, "Invalid amount.", "Error", JOptionPane.ERROR_MESSAGE);
                rejectedPledgeCount++;
            }
        }
    }
    
    private void showStatisticsView() {
        statisticsView.updateStatistics(allPledges.size(), rejectedPledgeCount);
        mainFrame.showView(STATISTICS_VIEW);
    }
    
    private void handleLogin() {
        currentUser = allUsers.stream()
            .filter(u -> u.getUsername().equalsIgnoreCase(loginView.getUsername()))
            .findFirst()
            .orElse(null);
            
        if (currentUser != null) {
            updateProjectListView();
            mainFrame.showView(PROJECT_LIST_VIEW);
        } else {
            JOptionPane.showMessageDialog(mainFrame, "User not found.", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void attachListeners() {
        loginView.getLoginButton().addActionListener(e -> handleLogin());
        projectListView.getJList().addListSelectionListener(this::handleProjectSelection);
        projectDetailView.getBackButton().addActionListener(e -> mainFrame.showView(PROJECT_LIST_VIEW));
        projectDetailView.getPledgeButton().addActionListener(e -> handlePledge());
        projectListView.getViewStatsButton().addActionListener(e -> showStatisticsView());
        statisticsView.getBackButton().addActionListener(e -> mainFrame.showView(PROJECT_LIST_VIEW));
        projectListView.getCategoryFilter().addActionListener(e -> updateProjectListView());
        projectListView.getSortOptions().addActionListener(e -> updateProjectListView());
        projectListView.getSearchField().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { updateProjectListView(); }
            public void removeUpdate(DocumentEvent e) { updateProjectListView(); }
            public void changedUpdate(DocumentEvent e) { updateProjectListView(); }
        });
    }
}