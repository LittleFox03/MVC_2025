package Model;

public class RewardTier {
    private final int id;
    private final String projectId;
    private final double pledgeAmount;
    private final String description;
    private int quantity;

    public RewardTier(int id, String pId, double pAmt, String desc, int quantity) {
        this.id = id;
        this.projectId = pId;
        this.pledgeAmount = pAmt;
        this.description = desc;
        this.quantity = quantity;
    }
    
    public int getId() { return id; }
    public String getProjectId() { return projectId; }
    public double getPledgeAmount() { return pledgeAmount; }
    public String getDescription() { return description; }
    public int getQuantity() { return quantity; }

    public void decrementQuantity() {
        if (this.quantity > 0) {
            this.quantity--;
        }
    }

    @Override
    public String toString() {
        return String.format("%s (Min: %.2f, Left: %d)", description, pledgeAmount, quantity);
    }
}