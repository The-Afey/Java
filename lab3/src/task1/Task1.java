package task1;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import utils.IoUtils;

enum Menu {
    FACULTY(1),
    FACULTY_COURSE(2),
    YEAR(3),
    GROUP(4);

    private final int num;

    Menu(int num) {
        this.num = num;
    }

    public static Menu getMenuOptionFromInt(int num) {
        for (Menu menu : Menu.values()) {
            if (menu.num == num) {
                return menu;
            }
        }
    throw new IllegalArgumentException("У меню нет пункта с номером" + num);
    }
}

public class Task1 {
    public static void main(String[] args) {
        var students = getStudents();
        var sc = new Scanner(System.in);
        System.out.println("""
                Какую информацию требуется вывести:
                1) список студентов заданного факультета
                2) списки студентов для каждого факультета и курса
                3) список студентов, родившихся после заданного года
                4) список учебной группы""");

        IoUtils.checkInput(sc, "[1-4]", "Введите один из указанных пунктов!");
        List<Student> selectedStudents;
        var menu = Menu.getMenuOptionFromInt(sc.nextInt());

        switch (menu) {
            case FACULTY: // список студентов заданного факультета
                System.out.println("""
                        Выберите факультет:
                        1) ФРТ
                        2) ФЭ
                        3) ФАИТУ
                        4) ФВТ""");
                IoUtils.checkInput(sc, "[1-4]", "Введите один из указанных пунктов!");
                selectedStudents = selectStudentsByFaculty(students,
                        switch (sc.next()) {
                            case "1" -> "ФРТ";
                            case "2" -> "ФЭ";
                            case "3" -> "ФАИТУ";
                            case "4" -> "ФВТ";
                            default -> "";
                        });
                if (selectedStudents.isEmpty())
                    System.out.println("На этом факультете нет студентов!");
                else
                    selectedStudents.forEach(System.out::println);
                break;

            case FACULTY_COURSE: // списки студентов для каждого факультета и курса
                final String[] FACULTIES = {"ФРТ", "ФЭ", "ФАИТУ", "ФВТ"};
                for (String faculty : FACULTIES) {
                    System.out.println("\n======= " + faculty + " =======");
                    selectedStudents = selectStudentsByFaculty(students, faculty);
                    for (int course = 1; course < 5; course++) {
                        System.out.println(course + " Курс");
                        selectStudentsByCourse(selectedStudents, course).forEach(System.out::println);
                    }
                }
                break;

            case YEAR: // список студентов, родившихся после заданного года
                System.out.print("Введите год: ");
                IoUtils.checkInput(sc, "\\d{1,4}", "Введите год в формате: ГГГГ");
                if ((selectedStudents = selectStudentsByYear(students, sc.nextInt())).isEmpty())
                    System.out.println("Таких студентов нет!");
                else
                    selectedStudents.forEach(System.out::println);
                break;

            case GROUP: // список учебной группы
                System.out.print("Введите номер группы: ");
                IoUtils.checkInput(sc, "\\d{3,4}М?", "Некорректный номер группы");
                if ((selectedStudents = selectStudentsByGroup(students, sc.next())).isEmpty())
                    System.out.println("В этой группе нет студентов!");
                else
                    selectedStudents.forEach(System.out::println);
                break;
            default:
                System.out.println("Выбран неверный пункт меню!");
        }
    }
    private static List<Student> selectStudentsByFaculty(List<Student> students, String faculty) {
        return students.stream()
                .filter(s -> s.getFaculty().equals(faculty))
                .collect(Collectors.toList());
    }
    private static List<Student> selectStudentsByGroup(List<Student> students, String group) {
        return students.stream()
                .filter(s -> s.getGroup().equals(group))
                .collect(Collectors.toList());
    }
    private static List<Student> selectStudentsByYear(List<Student> students, int year) {
        return students.stream()
                .filter(s -> s.getBirthDate().getYear() > year)
                .collect(Collectors.toList());
    }
    private static List<Student> selectStudentsByCourse(List<Student> students, int course) {
//        var selectedStudents = new ArrayList<task1.Student>();
//        for (task1.Student s : students) {
//            if (s.getCourse() == course) {
//                selectedStudents.add(s);
//            }
//        }
//        return selectedStudents;
        return students.stream()
                .filter(s -> s.getCourse() == course)
                .collect(Collectors.toList());
    }

    private static List<Student> getStudents(){
        return List.of(

                new Student(1, "Максим", "Андрюшин", "Андреевич",
                        LocalDate.of(2005, 12, 6),
                        "г. Рязань, ул. 4-линия, д. 2/1 кв. 137",
                        "+79805622455",
                        "ФВТ", 2, "445"),

                new Student(2, "Алексей", "Смирнов", "Игоревич",
                        LocalDate.of(2003, 10, 3),
                        "г. Москва, ул. Гагарина, 45",
                        "+79001000002",
                        "ФРТ", 3, "315"),

                new Student(3, "Дмитрий", "Кузнецов", "Андреевич",
                        LocalDate.of(2005, 3, 21),
                        "г. Тула, ул. Советская, 8",
                        "+79001000003",
                        "ФАИТУ", 4, "135"),

                new Student(4, "Максим", "Попов", "Владимирович",
                        LocalDate.of(2002, 6, 11),
                        "г. Калуга, ул. Победы, 17",
                        "+79001000004",
                        "ФЭ", 4, "125"),

                new Student(5, "Артем", "Соколов", "Романович",
                        LocalDate.of(2004, 4, 5),
                        "г. Рязань, ул. Новая, 23",
                        "+79001000005",
                        "ФРТ", 2, "415"),

                new Student(6, "Никита", "Лебедев", "Олегович",
                        LocalDate.of(2003, 8, 19),
                        "г. Владимир, ул. Мира, 10",
                        "+79001000006",
                        "ФВТ", 3, "345"),

                new Student(7, "Кирилл", "Новиков", "Павлович",
                        LocalDate.of(2005, 1, 7),
                        "г. Москва, ул. Центральная, 56",
                        "+79001000007",
                        "ФРТ", 1, "515"),

                new Student(8, "Егор", "Морозов", "Денисович",
                        LocalDate.of(2004, 3, 30),
                        "г. Рязань, ул. Полевая, 78",
                        "+79001000008",
                        "ФАИТУ", 2, "435"),

                new Student(9, "Илья", "Волков", "Максимович",
                        LocalDate.of(2002, 9, 12),
                        "г. Тверь, ул. Школьная, 14",
                        "+79001000009",
                        "ФЭ", 4, "125"),

                new Student(10, "Роман", "Федоров", "Алексеевич",
                        LocalDate.of(2003, 11, 1),
                        "г. Рязань, ул. Южная, 3",
                        "+79001000010",
                        "ФАИТУ", 3, "335"),

                new Student(11, "Денис", "Гукало", "Геннадьевич",
                        LocalDate.of(2005, 12, 1),
                        "г. Рыбное, ул. 2-я Заводская, 9",
                        "+79105628156",
                        "ФВТ", 2, "445"),

                new Student(12, "Тимофей", "Белов", "Ильич",
                        LocalDate.of(2004, 7, 22),
                        "г. Калуга, ул. Зеленая, 6",
                        "+79001000012",
                        "ФВТ", 1, "545"),

                new Student(13, "Степан", "Комаров", "Артемович",
                        LocalDate.of(2002, 4, 9),
                        "г. Тула, ул. Лесная, 41",
                        "+79001000013",
                        "ФАИТУ", 4, "135"),

                new Student(14, "Глеб", "Андреев", "Михайлович",
                        LocalDate.of(2003, 2, 27),
                        "г. Рязань, ул. Парковая, 19",
                        "+79001000014",
                        "ФЭ", 3, "325"),

                new Student(15, "Даниил", "Николаев", "Олегович",
                        LocalDate.of(2005, 6, 14),
                        "г. Владимир, ул. Строителей, 28",
                        "+79001000015",
                        "ФЭ", 1, "525")
        );
    }
}


