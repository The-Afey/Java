package utils;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 * Вспомогательный класс, содержащий методы для упрощения ввода и вывода
 */
public class IoUtils {

    /**
     * Проверяет поток вывода на наличие целого числа
     * @param sc Сканер, через который осуществляется ввод
     */
    public static void checkNextInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Введите целое число!");
            sc.next();
        }
    }

    /**
     * Проверяет поток ввода на наличие сообщения, соответствующего регулярному выражению. В случае некорректного ввода
     * выводит сообщение и ожидает следующего ввода.
     * @param sc Сканер, через который осуществляется ввод
     * @param pattern Регулярное выражение, которому должна соответствовать введенная строка
     * @param message Сообщение, выводимое в случае некорректного ввода
     */
    public static void checkInput(Scanner sc, String pattern, String message){
        while (!sc.hasNext(pattern)) {
            System.out.println(message);
            sc.next();
        }
    }

    /**
     * Выводит ФИО автора, дату получяения и текущую дату
     */
    public static void printGreeting(){
        System.out.printf("""
                        \nРазработчики: Андрюшин М.А., Гукало Д.Г.
                        Получение: 11.02.2026 14:00
                        Сдача: %s %s""",
                LocalDate.now(), LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm")));
    }
}
