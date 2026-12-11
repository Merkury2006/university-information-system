package ru.university.uis;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

/**
 * Консольное приложение «Университетская информационная система».
 * Демонстрирует работу объектной модели: структуру университета,
 * сотрудников, курсы, проекты и учёт часов участия в проектах.
 */
public class UniversityApp {

    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private final University university;
    private final List<Course> courses = new ArrayList<>();
    private final List<Project> projects = new ArrayList<>();
    private final Scanner scanner;

    public UniversityApp() {
        this.university = new University("Воронежский государственный университет");
        this.scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        createDemoData();
    }

    public static void main(String[] args) {
        new UniversityApp().run();
    }

    private void run() {
        printHeader();
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> showStructure();
                case "2" -> showEmployees();
                case "3" -> showCourses();
                case "4" -> showProjects();
                case "5" -> recordParticipation();
                case "0" -> running = false;
                default -> System.out.println("Неизвестный пункт меню. Повторите ввод.");
            }
            System.out.println();
        }
        System.out.println("Работа программы завершена.");
    }

    private void printHeader() {
        System.out.println("==============================================================");
        System.out.println("   УНИВЕРСИТЕТСКАЯ ИНФОРМАЦИОННАЯ СИСТЕМА");
        System.out.println("   " + university.getName());
        System.out.println("==============================================================");
    }

    private void printMenu() {
        System.out.println("Меню:");
        System.out.println("  1 - структура университета");
        System.out.println("  2 - список сотрудников");
        System.out.println("  3 - учебные курсы");
        System.out.println("  4 - проекты и участие сотрудников");
        System.out.println("  5 - учесть часы участия в проекте");
        System.out.println("  0 - выход");
        System.out.print("Выберите пункт: ");
    }

    private void showStructure() {
        System.out.println("--- Структура университета ---");
        for (Faculty faculty : university.getFaculties()) {
            System.out.println("Факультет: " + faculty.getName());
            Employee dean = faculty.getDean();
            System.out.println("  Декан: " + (dean == null ? "не назначен" : dean.getName()));
            System.out.println("  Кафедры:");
            for (Institute institute : faculty.getInstitutes()) {
                System.out.printf("    - %s (%s), сотрудников: %d%n",
                        institute.getName(), institute.getAddress(), institute.getEmployees().size());
            }
        }
    }

    private void showEmployees() {
        System.out.println("--- Сотрудники университета (научно-педагогический состав) ---");
        System.out.printf("%-4s %-32s %-32s %s%n", "№", "ФИО", "Должность", "Область исследований");
        for (Employee employee : university.getAllEmployees()) {
            String field = employee instanceof ResearchAssociate associate
                    ? associate.getFieldOfStudy()
                    : "—";
            System.out.printf("%-4d %-32s %-32s %s%n",
                    employee.getSsNo(), employee.getName(), employee.getRole(), field);
        }
    }

    private void showCourses() {
        System.out.println("--- Учебные курсы ---");
        System.out.printf("%-5s %-34s %-12s %s%n", "ID", "Название", "Часов/нед", "Преподаватели");
        for (Course course : courses) {
            String lecturers = course.getLecturers().isEmpty()
                    ? "—"
                    : course.getLecturers().stream()
                            .map(Employee::getName)
                            .collect(Collectors.joining(", "));
            System.out.printf("%-5d %-34s %-12.1f %s%n",
                    course.getId(), course.getName(), course.getHours(), lecturers);
        }
    }

    private void showProjects() {
        System.out.println("--- Проекты и участие сотрудников ---");
        int index = 1;
        for (Project project : projects) {
            System.out.printf("%d. %s (%s — %s)%n", index++, project.getName(),
                    DATE.format(project.getStart()), DATE.format(project.getEnd()));
            if (project.getParticipations().isEmpty()) {
                System.out.println("   участников нет");
            }
            for (Participation participation : project.getParticipations()) {
                System.out.printf("   %-34s %4d ч%n",
                        participation.getAssociate().getName(), participation.getHours());
            }
            System.out.printf("   Итого по проекту: %d ч%n%n", project.getTotalHours());
        }
    }

    private void recordParticipation() {
        System.out.println("--- Учёт часов участия в проекте ---");

        System.out.println("Научные сотрудники:");
        for (Employee employee : university.getAllEmployees()) {
            if (employee instanceof ResearchAssociate associate) {
                System.out.printf("  %-4d %-32s %s%n",
                        associate.getSsNo(), associate.getName(), associate.getFieldOfStudy());
            }
        }

        System.out.print("Введите табельный номер сотрудника: ");
        Integer ssNo = readInt();
        if (ssNo == null) {
            return;
        }
        ResearchAssociate associate = university.findResearchAssociate(ssNo);
        if (associate == null) {
            System.out.println("Сотрудник с таким номером не найден.");
            return;
        }

        System.out.println("Проекты:");
        for (int i = 0; i < projects.size(); i++) {
            System.out.printf("  %d - %s%n", i + 1, projects.get(i).getName());
        }
        System.out.print("Введите номер проекта: ");
        Integer number = readInt();
        if (number == null) {
            return;
        }
        if (number < 1 || number > projects.size()) {
            System.out.println("Проекта с таким номером не существует.");
            return;
        }
        Project project = projects.get(number - 1);

        System.out.print("Введите количество часов: ");
        Integer hours = readInt();
        if (hours == null) {
            return;
        }
        if (hours <= 0) {
            System.out.println("Количество часов должно быть положительным.");
            return;
        }

        university.recordParticipation(associate, project, hours);
        System.out.printf("Часы учтены: %s, проект «%s», +%d ч (всего по проекту: %d ч).%n",
                associate.getName(), project.getName(), hours, project.getTotalHours());
    }

    private Integer readInt() {
        String line = scanner.nextLine().trim();
        try {
            return Integer.valueOf(line);
        } catch (NumberFormatException e) {
            System.out.println("Ожидалось целое число.");
            return null;
        }
    }

    private void createDemoData() {
        Faculty fkn = new Faculty("Факультет компьютерных наук");
        Faculty pmm = new Faculty("Факультет прикладной математики и механики");

        Institute isp = new Institute("Кафедра системного программирования",
                "г. Воронеж, Университетская пл., 1");
        Institute iit = new Institute("Кафедра информационных технологий",
                "г. Воронеж, Университетская пл., 1");
        Institute pm = new Institute("Кафедра прикладной математики",
                "г. Воронеж, Университетская пл., 1");

        fkn.addInstitute(isp);
        fkn.addInstitute(iit);
        pmm.addInstitute(pm);
        university.addFaculty(fkn);
        university.addFaculty(pmm);

        AdministrativeEmployee ivanov = new AdministrativeEmployee(
                "Иванов Иван Иванович", "ivanov@univ.ru");
        AdministrativeEmployee smirnov = new AdministrativeEmployee(
                "Смирнов Олег Дмитриевич", "smirnov@univ.ru");
        fkn.setDean(ivanov);
        pmm.setDean(smirnov);

        Lecturer petrova = new Lecturer("Петрова Анна Сергеевна",
                "petrova@univ.ru", "Искусственный интеллект");
        Lecturer sidorov = new Lecturer("Сидоров Пётр Алексеевич",
                "sidorov@univ.ru", "Системное программирование");
        Lecturer kuznetsova = new Lecturer("Кузнецова Мария Викторовна",
                "kuznetsova@univ.ru", "Базы данных");
        ResearchAssociate volkova = new ResearchAssociate("Волкова Елена Игоревна",
                "volkova@univ.ru", "Численные методы");

        isp.addEmployee(petrova);
        isp.addEmployee(sidorov);
        iit.addEmployee(kuznetsova);
        pm.addEmployee(volkova);

        Course java = new Course(101, "Программирование на Java", 4.0f);
        Course databases = new Course(102, "Базы данных", 3.0f);
        Course machineLearning = new Course(103, "Машинное обучение", 3.5f);
        java.addLecturer(sidorov);
        databases.addLecturer(kuznetsova);
        machineLearning.addLecturer(petrova);
        courses.add(java);
        courses.add(databases);
        courses.add(machineLearning);

        Project universityProject = new Project("Разработка университетской ИС",
                LocalDate.of(2025, 2, 1), LocalDate.of(2025, 12, 31));
        universityProject.addParticipation(petrova, 120);
        universityProject.addParticipation(sidorov, 80);

        Project aiProject = new Project("Методы ИИ в образовании",
                LocalDate.of(2025, 3, 1), LocalDate.of(2026, 2, 28));
        aiProject.addParticipation(volkova, 200);

        projects.add(universityProject);
        projects.add(aiProject);
    }
}
