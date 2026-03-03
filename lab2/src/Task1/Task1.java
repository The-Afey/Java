package Task1;

import utils.IoUtils;

import java.util.Scanner;

public class Task1 {

    public static void main(String[] args) { // Задание 1

        var sc = new Scanner(System.in);
        System.out.print("Введите кол-во чисел: ");
        IoUtils.checkNextInt(sc); // требует ввести целое число, если не ввели, ругается и требует снова

        var n = sc.nextInt();
        var longest = 0;
        var shortest = -2_147_483_648;

        for (int i = 0; i < n; i++) { // вводим n целых чисел
            System.out.printf("Введите число №%d: \n", i + 1);
            IoUtils.checkNextInt(sc); // требует ввести целое число, если не ввели, ругается и требует снова
            var num = sc.nextInt();
            if (Integer.toString(num).length() < Integer.toString(shortest).length())
                shortest = num;
            if (Integer.toString(num).length() > Integer.toString(longest).length())
                longest = num;
        }
        sc.close();

        System.out.printf("Самое короткое число:  %d, его длина: %d\nСамое длинное: число %d, его длина: %d",
                shortest, Integer.toString(shortest).length(), longest, Integer.toString(longest).length());
        IoUtils.printGreeting(); // выводит информацию о разработчиках и даты получения и сдачи
    }

}
