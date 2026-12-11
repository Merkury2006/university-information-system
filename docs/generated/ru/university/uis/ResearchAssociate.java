package ru.university.uis;

import java.util.List;

/**
 * Научный сотрудник. Прикреплён к одной или нескольким кафедрам
 * и может участвовать в проектах.
 */
public class ResearchAssociate extends Employee {
	private String _fieldOfStudy;
	private final java.util.Vector<Institute> _institutes;
	private final java.util.Vector<Project> _projects;

	public ResearchAssociate(String aName, String aEmail, String aFieldOfStudy) {
		throw new UnsupportedOperationException();
	}

	public void addInstitute(Institute aInstitute) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<Institute> getInstitutes() {
		throw new UnsupportedOperationException();
	}

	/**
	 * Вызывается из {@link Project#addParticipation(ResearchAssociate, int)}.
	 */
	public void addProject(Project aProject) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<Project> getProjects() {
		throw new UnsupportedOperationException();
	}

	public String getRole() {
		throw new UnsupportedOperationException();
	}

	public void setFieldOfStudy(String aFieldOfStudy) {
		this._fieldOfStudy = aFieldOfStudy;
	}

	public String getFieldOfStudy() {
		return this._fieldOfStudy;
	}

	/**
	 * /**
	 *  * Должность сотрудника — определяется в подклассах.
	 *  * /
	 */
	public String getRole() {
		throw new UnsupportedOperationException();
	}
}