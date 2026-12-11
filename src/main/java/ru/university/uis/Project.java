package ru.university.uis;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Проект: название, даты начала и окончания, участие сотрудников.
 */
public class Project {

    private final String name;
    private final LocalDate start;
    private final LocalDate end;
    private final List<Participation> participations = new ArrayList<>();

    public Project(String name, LocalDate start, LocalDate end) {
        this.name = name;
        this.start = start;
        this.end = end;
    }

    public String getName() {
        return name;
    }

    public LocalDate getStart() {
        return start;
    }

    public LocalDate getEnd() {
        return end;
    }

    /**
     * Регистрирует участие научного сотрудника в проекте.
     *
     * @return созданная запись об участии
     */
    public Participation addParticipation(ResearchAssociate associate, int hours) {
        Participation participation = new Participation(associate, this, hours);
        participations.add(participation);
        associate.addProject(this);
        return participation;
    }

    public List<Participation> getParticipations() {
        return List.copyOf(participations);
    }

    /** Суммарное количество часов участия всех сотрудников. */
    public int getTotalHours() {
        int total = 0;
        for (Participation participation : participations) {
            total += participation.getHours();
        }
        return total;
    }
}
