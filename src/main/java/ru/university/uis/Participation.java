package ru.university.uis;

/**
 * Участие научного сотрудника в проекте (ассоциативный класс).
 * Хранит количество отработанных часов.
 */
public class Participation {

    private final ResearchAssociate associate;
    private final Project project;
    private int hours;

    public Participation(ResearchAssociate associate, Project project, int hours) {
        if (associate == null || project == null) {
            throw new IllegalArgumentException("Сотрудник и проект должны быть заданы");
        }
        if (hours <= 0) {
            throw new IllegalArgumentException("Количество часов должно быть положительным");
        }
        this.associate = associate;
        this.project = project;
        this.hours = hours;
    }

    public ResearchAssociate getAssociate() {
        return associate;
    }

    public Project getProject() {
        return project;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Количество часов должно быть положительным");
        }
        this.hours = hours;
    }
}
