package ru.university.uis;

/**
 * Участие научного сотрудника в проекте (ассоциативный класс).
 * Хранит количество отработанных часов.
 */
public class Participation {
	private final ResearchAssociate _associate;
	private final Project _project;
	private int _hours;
	public ResearchAssociate _unnamed_ResearchAssociate_;
	private Project _projects;

	public Participation(ResearchAssociate aAssociate, Project aProject, int aHours) {
		throw new UnsupportedOperationException();
	}

	public void setUnnamed_ResearchAssociate_(ResearchAssociate aUnnamed_ResearchAssociate_) {
		this._unnamed_ResearchAssociate_ = aUnnamed_ResearchAssociate_;
	}

	public ResearchAssociate getUnnamed_ResearchAssociate_() {
		return this._unnamed_ResearchAssociate_;
	}

	public void setProjects(Project aProjects) {
		this._projects = aProjects;
	}

	public Project getProjects() {
		return this._projects;
	}

	public ResearchAssociate getAssociate() {
		return this._associate;
	}

	public Project getProject() {
		return this._project;
	}

	public void setHours(int aHours) {
		this._hours = aHours;
	}

	public int getHours() {
		return this._hours;
	}
}