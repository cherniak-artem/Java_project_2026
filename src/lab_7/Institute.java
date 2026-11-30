package lab_7;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Institute {

    private String name;
    private Set<Faculty> faculties;

    public Institute(String name) {
        this.name = name;
        this.faculties = new HashSet<>();
    }

    public String getName() {
        return name;
    }

    public Set<Faculty> getFaculties() {
        return faculties;
    }

    public void addFaculty(Faculty faculty) {
        faculties.add(faculty);
    }

    // Формування статистики кількості студентів на кожному факультеті за допомогою Map.
    public Map<String, Integer> getFacultyStatistics() {

        Map<String, Integer> statistics = new HashMap<>();

        for (Faculty faculty : faculties) {

            statistics.put(
                    faculty.getName(),
                    faculty.getStudents().size()
            );
        }

        return statistics;
    }
}