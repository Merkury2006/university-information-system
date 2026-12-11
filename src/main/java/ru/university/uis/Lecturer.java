package ru.university.uis;

import java.util.ArrayList;
import java.util.List;

/**
 * Преподаватель: научный сотрудник, который ведёт учебные курсы.
 */
public class Lecturer extends ResearchAssociate {

    private final List<Course> courses = new ArrayList<>();

    public Lecturer(String name, String email, String fieldOfStudy) {
        super(name, email, fieldOfStudy);
    }

    public void addCourse(Course course) {
        if (course != null && !courses.contains(course)) {
            courses.add(course);
        }
    }

    public List<Course> getCourses() {
        return List.copyOf(courses);
    }

    @Override
    public String getRole() {
        return "Преподаватель";
    }
}
