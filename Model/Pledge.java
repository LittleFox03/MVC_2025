package Model;

public class Pledge {
    private final int id;
    private final double amount;
    private final int backerId;
    private final String projectId;

    public Pledge(int id, double amount, int backerId, String projectId) {
        this.id = id;
        this.amount = amount;
        this.backerId = backerId;
        this.projectId = projectId;
    }

    public int getId() { return id; }
    public double getAmount() { return amount; }
    public int getBackerId() { return backerId; }
    public String getProjectId() { return projectId; }
}