package ru.university.uis;

import java.util.List;

/**
 * Преподаватель: научный сотрудник, который ведёт учебные курсы.
 */
public class Lecturer extends ResearchAssociate {
	private final java.util.Vector<Course> _courses = new ArrayList<>();

	public Lecturer(String aName, String aEmail, String aFieldOfStudy) {
		throw new UnsupportedOperationException();
	}

	public void addCourse(Course aCourse) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<Course> getCourses() {
		throw new UnsupportedOperationException();
	}

	public String getRole() {
		throw new UnsupportedOperationException();
	}
}