package ru.university.uis;

import java.util.List;

/**
 * Кафедра. �?меет название и адрес, за ней закреплены научные сотрудники.
 */
public class Institute {
	private final String _name;
	private final String _address;
	private final java.util.Vector<ResearchAssociate> _employees;

	public Institute(String aName, String aAddress) {
		throw new UnsupportedOperationException();
	}

	public void addEmployee(ResearchAssociate aEmployee) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<ResearchAssociate> getEmployees() {
		throw new UnsupportedOperationException();
	}

	public String getName() {
		return this._name;
	}

	public String getAddress() {
		return this._address;
	}
}