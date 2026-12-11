package ru.university.uis;

import java.util.ArrayList;
import java.util.List;

/**
 * Факультет. Состоит из кафедр, во главе стоит декан.
 */
public class Faculty {

    private final String name;
    private Employee dean;
    private final List<Institute> institutes = new ArrayList<>();

    public Faculty(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Employee getDean() {
        return dean;
    }

    public void setDean(Employee dean) {
        this.dean = dean;
    }

    public void addInstitute(Institute institute) {
        if (institute != null && !institutes.contains(institute)) {
            institutes.add(institute);
        }
    }

    public List<Institute> getInstitutes() {
        return List.copyOf(institutes);
    }
}
