package View;

import Model.Category;
import Model.Project;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;

public class ProjectListView extends JPanel {

    private JList<Project> projectList;
    private DefaultListModel<Project> listModel;
    private JTextField searchField;
    private JComboBox<String> categoryFilter;
    private JComboBox<String> sortOptions;
    private JButton viewStatsButton;

    public ProjectListView() {
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        searchField = new JTextField(15);
        categoryFilter = new JComboBox<>();
        sortOptions = new JComboBox<>(new String[]{"Sort by: Newest", "Ending Soon", "Most Funded"});
        viewStatsButton = new JButton("View Statistics");

        controlPanel.add(new JLabel("Search:"));
        controlPanel.add(searchField);
        controlPanel.add(new JLabel("Category:"));
        controlPanel.add(categoryFilter);
        controlPanel.add(sortOptions);
        controlPanel.add(viewStatsButton);

        add(controlPanel, BorderLayout.NORTH);

        listModel = new DefaultListModel<>();
        projectList = new JList<>(listModel);
        
        projectList.setCellRenderer(new ProjectListCellRenderer());
        projectList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(new JScrollPane(projectList), BorderLayout.CENTER);
    }

    public void setProjectList(List<Project> projects) {
        listModel.clear();
        for (Project p : projects) {
            listModel.addElement(p);
        }
    }

    public void setCategoryFilterOptions(List<Category> categories) {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        model.addElement("All Categories");
        for (Category category : categories) {
            model.addElement(category.getName());
        }
        categoryFilter.setModel(model);
    }

    public JList<Project> getJList() { return projectList; }
    public JTextField getSearchField() { return searchField; }
    public JComboBox<String> getCategoryFilter() { return categoryFilter; }
    public JComboBox<String> getSortOptions() { return sortOptions; }
    public JButton getViewStatsButton() { return viewStatsButton; }
}

class ProjectListCellRenderer extends javax.swing.DefaultListCellRenderer {
    @Override
    public java.awt.Component getListCellRendererComponent(javax.swing.JList<?> list,
            Object value, int index, boolean isSelected, boolean cellHasFocus) {
        super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
        if (value instanceof Project) {
            Project project = (Project) value;
            setText(project.getName());
        }
        return this;
    }
}