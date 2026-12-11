package ru.university.uis;

import java.util.List;

/**
 * Учебный курс: уникальный номер, название и недельная нагрузка.
 */
public class Course {
	private final int _id;
	private final String _name;
	private final float _hours;
	private final java.util.Vector<Lecturer> _lecturers;

	public Course(int aId, String aName, float aHours) {
		throw new UnsupportedOperationException();
	}

	public void addLecturer(Lecturer aLecturer) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<Lecturer> getLecturers() {
		throw new UnsupportedOperationException();
	}

	public int getId() {
		return this._id;
	}

	public String getName() {
		return this._name;
	}

	public float getHours() {
		return this._hours;
	}
}