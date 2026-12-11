package ru.university.uis;

import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 * Консольное приложение «Университетская информационная система».
 * Демонстрирует работу объектной модели: структуру университета,
 * сотрудников, курсы, проекты и учёт часов участия в проектах.
 */
public class UniversityApp {
	private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd.MM.yyyy");
	private final University _university;
	private final java.util.Vector<Course> _courses = new ArrayList<>();
	private final java.util.Vector<Project> _projects = new ArrayList<>();
	private final Scanner _scanner;

	public UniversityApp() {
		throw new UnsupportedOperationException();
	}

	public static void main(String[] aArgs) {
		throw new UnsupportedOperationException();
	}

	private void run() {
		throw new UnsupportedOperationException();
	}

	private void printHeader() {
		throw new UnsupportedOperationException();
	}

	private void printMenu() {
		throw new UnsupportedOperationException();
	}

	private void showStructure() {
		throw new UnsupportedOperationException();
	}

	private void showEmployees() {
		throw new UnsupportedOperationException();
	}

	private void showCourses() {
		throw new UnsupportedOperationException();
	}

	private void showProjects() {
		throw new UnsupportedOperationException();
	}

	private void recordParticipation() {
		throw new UnsupportedOperationException();
	}

	private Integer readInt() {
		throw new UnsupportedOperationException();
	}

	private void createDemoData() {
		throw new UnsupportedOperationException();
	}
}