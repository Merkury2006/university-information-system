package ru.university.uis;

import java.util.ArrayList;
import java.util.List;

/**
 * Учебный курс: уникальный номер, название и недельная нагрузка.
 */
public class Course {

    private final int id;
    private final String name;
    private final float hours;
    private final List<Lecturer> lecturers = new ArrayList<>();

    public Course(int id, String name, float hours) {
        this.id = id;
        this.name = name;
        this.hours = hours;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    /** Количество часов в неделю. */
    public float getHours() {
        return hours;
    }

    public void addLecturer(Lecturer lecturer) {
        if (lecturer != null && !lecturers.contains(lecturer)) {
            lecturers.add(lecturer);
            lecturer.addCourse(this);
        }
    }

    public List<Lecturer> getLecturers() {
        return List.copyOf(lecturers);
    }
}
