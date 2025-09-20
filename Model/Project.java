package Model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Project {
    private final String id, name, deadline;
    private final double fundingGoal;
    private double currentFunding;
    private final int categoryId, creatorId;
    private LocalDate deadlineDate;

    public Project(String id, String name, double fGoal, String deadln, double cFund, int catId, int creatId) {
        this.id = id; this.name = name; this.fundingGoal = fGoal; this.deadline = deadln;
        this.currentFunding = cFund; this.categoryId = catId; this.creatorId = creatId;
        parseDeadline();
    }
    private void parseDeadline(){ try{ this.deadlineDate = LocalDate.parse(this.deadline, DateTimeFormatter.ISO_LOCAL_DATE); } catch(DateTimeParseException e){ this.deadlineDate = null; } }
    public String getId() { return id; }
    public String getName() { return name; }
    public double getFundingGoal() { return fundingGoal; }
    public String getDeadline() { return deadline; }
    public LocalDate getDeadlineAsDate() { return deadlineDate; }
    public double getCurrentFunding() { return currentFunding; }
    public int getCategoryId() { return categoryId; }
    public int getCreatorId() { return creatorId; }
    public void addFunding(double amount) { if(amount > 0) this.currentFunding += amount; }
    public boolean isProjectActive() { return deadlineDate != null && deadlineDate.isAfter(LocalDate.now()); }
    @Override public String toString() { return this.getName(); }
}