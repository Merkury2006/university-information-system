package ru.university.uis;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Университет: корневой агрегат системы, объединяет факультеты.
 */
public class University {

    private final String name;
    private final List<Faculty> faculties = new ArrayList<>();

    public University(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addFaculty(Faculty faculty) {
        if (faculty != null && !faculties.contains(faculty)) {
            faculties.add(faculty);
        }
    }

    public List<Faculty> getFaculties() {
        return List.copyOf(faculties);
    }

    /** Все сотрудники университета (деканы и сотрудники кафедр). */
    public List<Employee> getAllEmployees() {
        Set<Employee> employees = new LinkedHashSet<>();
        for (Faculty faculty : faculties) {
            if (faculty.getDean() != null) {
                employees.add(faculty.getDean());
            }
            for (Institute institute : faculty.getInstitutes()) {
                employees.addAll(institute.getEmployees());
            }
        }
        List<Employee> result = new ArrayList<>(employees);
        result.sort(Comparator.comparingInt(Employee::getSsNo));
        return result;
    }

    public int getEmployeeCount() {
        return getAllEmployees().size();
    }

    public ResearchAssociate findResearchAssociate(int ssNo) {
        for (Employee employee : getAllEmployees()) {
            if (employee instanceof ResearchAssociate associate && associate.getSsNo() == ssNo) {
                return associate;
            }
        }
        return null;
    }

    /**
     * Учитывает часы участия сотрудника в проекте.
     *
     * @return созданная запись об участии
     */
    public Participation recordParticipation(ResearchAssociate associate, Project project, int hours) {
        return project.addParticipation(associate, hours);
    }
}
