package Model;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class ProjectWithStretchGoals extends Project {

    private final Map<Double, String> stretchGoals = new TreeMap<>();

    public ProjectWithStretchGoals(String id, String name, double fundingGoal, String deadline, double currentFunding, int categoryId, int creatorId) {
        super(id, name, fundingGoal, deadline, currentFunding, categoryId, creatorId);
    }

    public void addStretchGoal(double amount, String description) {
        if (amount <= getFundingGoal()) {
            throw new IllegalArgumentException("Stretch goal amount must be greater than the main funding goal.");
        }
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Stretch goal description cannot be null or empty.");
        }
        stretchGoals.put(amount, description);
    }

    public List<String> getUnlockedStretchGoals() {
        return stretchGoals.entrySet()
                .stream()
                .filter(entry -> getCurrentFunding() >= entry.getKey())
                .map(Map.Entry::getValue)
                .collect(Collectors.toList());
    }

    public Map<Double, String> getAllStretchGoals() {
        return Collections.unmodifiableMap(stretchGoals);
    }
}