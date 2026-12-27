import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class Main {
	private static final Scanner in = new Scanner(System.in);
	private static final SimpleDateFormat DF = new SimpleDateFormat("yyyy-MM-dd");

	private static final University uni = new University();
	private static final List<Employee> employees = new ArrayList<Employee>();
	private static final List<Project> projects = new ArrayList<Project>();
	private static final List<Course> courses = new ArrayList<Course>();

	public static void main(String[] args) {
		while (true) {
			System.out.println("\n=== Университетская информационная система ===");
			System.out.println("1  Добавить факультет");
			System.out.println("2  Добавить кафедру на факультет");
			System.out.println("3  Зарегистрировать сотрудника");
			System.out.println("4  Назначить декана");
			System.out.println("5  Прикрепить научного сотрудника к кафедре");
			System.out.println("6  Создать проект");
			System.out.println("7  Привлечь сотрудника к проекту");
			System.out.println("8  Создать курс");
			System.out.println("9  Назначить преподавателю курс");
			System.out.println("10 Показать информацию");
			System.out.println("0  Выход");
			System.out.print("> ");
			String cmd = in.nextLine().trim();
			try {
				switch (cmd) {
					case "1": addFaculty(); break;
					case "2": addInstitute(); break;
					case "3": addEmployee(); break;
					case "4": assignDean(); break;
					case "5": attachToInstitute(); break;
					case "6": createProject(); break;
					case "7": joinProject(); break;
					case "8": createCourse(); break;
					case "9": assignCourse(); break;
					case "10": printInfo(); break;
					case "0": return;
					default: System.out.println("Неизвестная команда");
				}
			} catch (Exception e) {
				System.out.println("Ошибка: " + e.getMessage());
			}
		}
	}

	private static String ask(String prompt) {
		System.out.print(prompt + ": ");
		return in.nextLine().trim();
	}

	private static int askInt(String prompt) {
		return Integer.parseInt(ask(prompt));
	}

	private static Faculty pickFaculty() {
		for (int i = 0; i < uni._unnamed_Faculty_.size(); i++)
			System.out.println("  " + i + ": " + uni._unnamed_Faculty_.get(i).getName());
		return uni._unnamed_Faculty_.get(askInt("Номер факультета"));
	}

	private static Institute pickInstitute() {
		List<Institute> all = new ArrayList<Institute>();
		for (Faculty f : uni._unnamed_Faculty_) all.addAll(f._unnamed_Institute_);
		for (int i = 0; i < all.size(); i++)
			System.out.println("  " + i + ": " + all.get(i).getName());
		return all.get(askInt("Номер кафедры"));
	}

	private static Employee pickEmployee(boolean researchOnly, boolean lecturerOnly) {
		List<Employee> list = new ArrayList<Employee>();
		for (Employee e : employees) {
			if (lecturerOnly && !(e instanceof Lecturer)) continue;
			if (researchOnly && !(e instanceof ResearchAssociate)) continue;
			list.add(e);
		}
		for (int i = 0; i < list.size(); i++)
			System.out.println("  " + i + ": " + list.get(i).getName());
		return list.get(askInt("Номер сотрудника"));
	}

	private static void addFaculty() {
		uni.addFaculty(new Faculty(ask("Название факультета")));
		System.out.println("Факультет добавлен");
	}

	private static void addInstitute() {
		Faculty f = pickFaculty();
		f.addInstitute(new Institute(ask("Название кафедры"), ask("Адрес")));
		System.out.println("Кафедра добавлена");
	}

	private static void addEmployee() {
		String type = ask("Тип (1 - административный, 2 - научный, 3 - преподаватель)");
		int ssNo = askInt("Социальный код");
		String name = ask("Имя");
		String email = ask("E-mail");
		Employee e;
		if (type.equals("1")) {
			e = new AdministrativeEmployee(ssNo, name, email);
		} else if (type.equals("2")) {
			e = new ResearchAssociate(ssNo, name, email, ask("Область исследований"));
		} else if (type.equals("3")) {
			e = new Lecturer(ssNo, name, email, ask("Область исследований"));
		} else {
			throw new IllegalArgumentException("Неизвестный тип");
		}
		employees.add(e);
		uni.addEmployee(e);
		System.out.println("Сотрудник зарегистрирован");
	}

	private static void assignDean() {
		Faculty f = pickFaculty();
		f.setDean(pickEmployee(false, false));
		System.out.println("Декан назначен");
	}

	private static void attachToInstitute() {
		Institute i = pickInstitute();
		i.addResearcher((ResearchAssociate) pickEmployee(true, false));
		System.out.println("Сотрудник прикреплён к кафедре");
	}

	private static void createProject() throws Exception {
		String name = ask("Название проекта");
		Date start = DF.parse(ask("Дата начала (гггг-мм-дд)"));
		Date end = DF.parse(ask("Дата окончания (гггг-мм-дд)"));
		if (end.before(start)) throw new Exception("Дата окончания раньше даты начала");
		projects.add(new Project(name, start, end));
		System.out.println("Проект создан");
	}

	private static void joinProject() {
		ResearchAssociate r = (ResearchAssociate) pickEmployee(true, false);
		for (int i = 0; i < projects.size(); i++)
			System.out.println("  " + i + ": " + projects.get(i).getName());
		Project p = projects.get(askInt("Номер проекта"));
		r.joinProject(p, askInt("Часов"));
		System.out.println("Сотрудник привлечён к проекту");
	}

	private static void createCourse() {
		courses.add(new Course(askInt("ID курса"), ask("Название"), Float.parseFloat(ask("Часов в неделю"))));
		System.out.println("Курс создан");
	}

	private static void assignCourse() {
		Lecturer l = (Lecturer) pickEmployee(true, true);
		for (int i = 0; i < courses.size(); i++)
			System.out.println("  " + i + ": " + courses.get(i).getInfo());
		l.teach(courses.get(askInt("Номер курса")));
		System.out.println("Курс назначен");
	}

	private static void printInfo() {
		System.out.println("Сотрудников: " + uni.getNumberOfEmployees());
		for (Faculty f : uni._unnamed_Faculty_) {
			System.out.println("Факультет " + f.getName()
					+ ", декан: " + (f.getDean() == null ? "не назначен" : f.getDean().getName()));
			for (Institute i : f._unnamed_Institute_) {
				System.out.println("  Кафедра " + i.getName() + " (" + i.getAddress() + ")");
				for (ResearchAssociate r : i._unnamed_ResearchAssociate_)
					System.out.println("    " + r.getName() + ", " + r.getFieldOfStudy());
			}
		}
		for (Project p : projects) {
			System.out.println("Проект " + p.getName() + " " + DF.format(p.getStartDate()) + " - " + DF.format(p.getEndDate()));
			for (Participation part : p._unnamed_Participation_)
				System.out.println("  " + part._unnamed_ResearchAssociate_.getName() + ": " + part.getHours() + " ч");
		}
		for (Employee e : employees) {
			if (e instanceof Lecturer) {
				Lecturer l = (Lecturer) e;
				for (Course c : l._teaches)
					System.out.println("Преподаватель " + l.getName() + " ведёт: " + c.getInfo());
			}
		}
	}
}
