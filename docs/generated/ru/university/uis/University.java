package ru.university.uis;

import java.util.List;

/**
 * Университет: корневой агрегат системы, объединяет факультеты.
 */
public class University {
	private final String _name;
	private final java.util.Vector<Faculty> _faculties;

	public University(String aName) {
		throw new UnsupportedOperationException();
	}

	public void addFaculty(Faculty aFaculty) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<Faculty> getFaculties() {
		throw new UnsupportedOperationException();
	}

	/**
	 * Все сотрудники университета (деканы и сотрудники кафедр).
	 */
	public java.util.List<Employee> getAllEmployees() {
		throw new UnsupportedOperationException();
	}

	public int getEmployeeCount() {
		throw new UnsupportedOperationException();
	}

	public ResearchAssociate findResearchAssociate(int aSsNo) {
		throw new UnsupportedOperationException();
	}

	/**
	 * Учитывает часы участия сотрудника в проекте.
	 * @return созданная запись об участии
	 */
	public Participation recordParticipation(ResearchAssociate aAssociate, Project aProject, int aHours) {
		throw new UnsupportedOperationException();
	}

	public String getName() {
		return this._name;
	}
}