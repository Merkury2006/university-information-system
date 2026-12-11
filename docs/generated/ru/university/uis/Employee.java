package ru.university.uis;

/**
 * Сотрудник университета. Абстрактный класс: конкретные категории
 * сотрудников задаются подклассами.
 */
public abstract class Employee {
	/**
	 * Счётчик созданных сотрудников (используется для генерации табельного номера).
	 */
	private static int _counter = 0;
	private final int _ssNo;
	private String _name;
	private String _email;

	protected Employee(String aName, String aEmail) {
		throw new UnsupportedOperationException();
	}

	/**
	 * Должность сотрудника — определяется в подклассах.
	 */
	public abstract String getRole();

	public int getSsNo() {
		return this._ssNo;
	}

	public void setName(String aName) {
		this._name = aName;
	}

	public String getName() {
		return this._name;
	}

	public void setEmail(String aEmail) {
		this._email = aEmail;
	}

	public String getEmail() {
		return this._email;
	}
}