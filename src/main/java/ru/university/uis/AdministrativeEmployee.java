package ru.university.uis;

/**
 * Административный сотрудник университета.
 */
public class AdministrativeEmployee extends Employee {

    public AdministrativeEmployee(String name, String email) {
        super(name, email);
    }

    @Override
    public String getRole() {
        return "Административный сотрудник";
    }
}
