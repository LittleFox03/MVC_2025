import Controller.AppController;
import Model.DataLoader;
import Model.DataWriter;
import View.*;
import javax.swing.SwingUtilities;

public class CrowdfundingApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DataLoader dataLoader = new DataLoader();
            MainFrame mainFrame = new MainFrame();
            LoginView loginView = new LoginView();
            ProjectListView projectListView = new ProjectListView();
            ProjectDetailView projectDetailView = new ProjectDetailView();
            StatisticsView statisticsView = new StatisticsView();

            AppController appController = new AppController(dataLoader, mainFrame, loginView,
                    projectListView, projectDetailView, statisticsView);
            
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                System.out.println("Saving data...");
                DataWriter dataWriter = new DataWriter();
                dataWriter.writeProjects(appController.getAllProjects());
                dataWriter.writeRewardTiers(appController.getAllRewardTiers());
                dataWriter.writePledges(appController.getAllPledges());
                System.out.println("Data saved successfully.");
            }));

            appController.run();
        });
    }
}