package ru.university.uis;

import java.time.LocalDate;
import java.util.List;

/**
 * Проект: название, даты начала и окончания, участие сотрудников.
 */
public class Project {
	private final String _name;
	private final LocalDate _start;
	private final LocalDate _end;
	private final java.util.Vector<Participation> _participations = new ArrayList<>();

	public Project(String aName, LocalDate aStart, LocalDate aEnd) {
		throw new UnsupportedOperationException();
	}

	/**
	 * Регистрирует участие научного сотрудника в проекте.
	 * @return созданная запись об участии
	 */
	public Participation addParticipation(ResearchAssociate aAssociate, int aHours) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<Participation> getParticipations() {
		throw new UnsupportedOperationException();
	}

	/**
	 * Суммарное количество часов участия всех сотрудников.
	 */
	public int getTotalHours() {
		throw new UnsupportedOperationException();
	}

	public String getName() {
		return this._name;
	}

	public LocalDate getStart() {
		return this._start;
	}

	public LocalDate getEnd() {
		return this._end;
	}
}