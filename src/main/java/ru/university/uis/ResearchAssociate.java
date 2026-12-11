package ru.university.uis;

import java.util.ArrayList;
import java.util.List;

/**
 * Научный сотрудник. Прикреплён к одной или нескольким кафедрам
 * и может участвовать в проектах.
 */
public class ResearchAssociate extends Employee {

    private String fieldOfStudy;
    private final List<Institute> institutes = new ArrayList<>();
    private final List<Project> projects = new ArrayList<>();

    public ResearchAssociate(String name, String email, String fieldOfStudy) {
        super(name, email);
        this.fieldOfStudy = fieldOfStudy;
    }

    public String getFieldOfStudy() {
        return fieldOfStudy;
    }

    public void setFieldOfStudy(String fieldOfStudy) {
        this.fieldOfStudy = fieldOfStudy;
    }

    public void addInstitute(Institute institute) {
        if (institute != null && !institutes.contains(institute)) {
            institutes.add(institute);
        }
    }

    public List<Institute> getInstitutes() {
        return List.copyOf(institutes);
    }

    /** Вызывается из {@link Project#addParticipation(ResearchAssociate, int)}. */
    public void addProject(Project project) {
        if (project != null && !projects.contains(project)) {
            projects.add(project);
        }
    }

    public List<Project> getProjects() {
        return List.copyOf(projects);
    }

    @Override
    public String getRole() {
        return "Научный сотрудник";
    }
}
