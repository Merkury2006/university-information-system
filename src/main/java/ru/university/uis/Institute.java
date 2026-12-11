package ru.university.uis;

import java.util.ArrayList;
import java.util.List;

/**
 * Кафедра. Имеет название и адрес, за ней закреплены научные сотрудники.
 */
public class Institute {

    private final String name;
    private final String address;
    private final List<ResearchAssociate> employees = new ArrayList<>();

    public Institute(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public void addEmployee(ResearchAssociate employee) {
        if (employee != null && !employees.contains(employee)) {
            employees.add(employee);
            employee.addInstitute(this);
        }
    }

    public List<ResearchAssociate> getEmployees() {
        return List.copyOf(employees);
    }
}
