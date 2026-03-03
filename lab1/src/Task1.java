import java.time.LocalDate;
import java.time.LocalTime;

public class Task1 {
    public static void main(String[] args) { // Задание 1
        var d = LocalDate.now();
        var t = LocalTime.now();
        System.out.printf(
        "Фамилия: Андрюшин\nПолучение: 11.02.2026 14:00\nСдача: %s %s", d, t);
    }
}