package Model;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class DataWriter {
    public void writeProjects(List<Project> projects) {
        StringBuilder sb = new StringBuilder("project_id,project_name,funding_goal,deadline,current_funding,category_id,creator_id\n");
        for (Project p : projects) {
            sb.append(String.format("%s,%s,%.2f,%s,%.2f,%d,%d\n",
                    p.getId(), p.getName(), p.getFundingGoal(), p.getDeadline(), p.getCurrentFunding(), p.getCategoryId(), p.getCreatorId()));
        }
        writeToFile("Model/Project.csv", sb.toString());
    }

    public void writeRewardTiers(List<RewardTier> tiers) {
        StringBuilder sb = new StringBuilder("id,projectId,pledgeAmount,description,quantity\n");
        for (RewardTier t : tiers) {
            sb.append(String.format("%d,%s,%.2f,%s,%d\n",
                    t.getId(), t.getProjectId(), t.getPledgeAmount(), t.getDescription(), t.getQuantity()));
        }
        writeToFile("Model/RewardTier.csv", sb.toString());
    }
    
    public void writePledges(List<Pledge> pledges) {
         StringBuilder sb = new StringBuilder("id,amount,backerId,projectId\n");
         for (Pledge p : pledges) {
            sb.append(String.format("%d,%.2f,%d,%s\n",
                    p.getId(), p.getAmount(), p.getBackerId(), p.getProjectId()));
         }
         writeToFile("Model/Pledge.csv", sb.toString());
    }

    private void writeToFile(String filePath, String data) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, false))) {
            writer.write(data);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}