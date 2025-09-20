package Controller;

import Model.Category;
import Model.Project;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ProjectService {

    public List<Project> filterAndSortProjects(List<Project> allProjects, String searchText, 
                                                 String selectedCategoryName, int sortIndex, List<Category> allCategories) {
        
        List<Project> filtered = new ArrayList<>(allProjects);

        if (searchText != null && !searchText.trim().isEmpty()) {
            filtered = filtered.stream()
                .filter(p -> p.getName().toLowerCase().contains(searchText.toLowerCase()))
                .collect(Collectors.toList());
        }

        if (selectedCategoryName != null && !selectedCategoryName.equals("All Categories")) {
            int categoryId = allCategories.stream()
                .filter(c -> c.getName().equals(selectedCategoryName))
                .map(Category::getId)
                .findFirst()
                .orElse(-1);

            if (categoryId != -1) {
                final int finalCatId = categoryId;
                filtered = filtered.stream()
                    .filter(p -> p.getCategoryId() == finalCatId)
                    .collect(Collectors.toList());
            }
        }
        
        switch (sortIndex) {
            case 1: 
                filtered.sort(Comparator.comparing(Project::getDeadlineAsDate));
                break;
            case 2:
                filtered.sort(Comparator.comparingDouble(Project::getCurrentFunding).reversed());
                break;
            default:
                 filtered.sort(Comparator.comparing(Project::getId));
                 break;
        }

        return filtered;
    }
}