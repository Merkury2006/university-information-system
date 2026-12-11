package ru.university.uis;

/**
 * Сотрудник университета. Абстрактный класс: конкретные категории
 * сотрудников задаются подклассами.
 */
public abstract class Employee {

    /** Счётчик созданных сотрудников (используется для генерации табельного номера). */
    private static int counter = 0;

    private final int ssNo;
    private String name;
    private String email;

    protected Employee(String name, String email) {
        this.ssNo = ++counter;
        this.name = name;
        this.email = email;
    }

    public int getSsNo() {
        return ssNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /** Должность сотрудника — определяется в подклассах. */
    public abstract String getRole();
}
