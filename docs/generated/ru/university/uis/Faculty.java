package ru.university.uis;

import java.util.List;

/**
 * Факультет. Состоит из кафедр, во главе стоит декан.
 */
public class Faculty {
	private final String _name;
	private Employee _dean;
	private final java.util.Vector<Institute> _institutes;

	public Faculty(String aName) {
		throw new UnsupportedOperationException();
	}

	public void addInstitute(Institute aInstitute) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<Institute> getInstitutes() {
		throw new UnsupportedOperationException();
	}

	public String getName() {
		return this._name;
	}

	public void setDean(Employee aDean) {
		this._dean = aDean;
	}

	public Employee getDean() {
		return this._dean;
	}
}