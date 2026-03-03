package task2;

import utils.IoUtils;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {

        var sc = new Scanner(System.in);
        System.out.print("Введите кол-во дробей: ");
        IoUtils.checkNextInt(sc);
        var k = sc.nextInt();

        // region Создание массива дробей
        Fraction[] fractions = new Fraction[k];
        for (int i = 0; i < k; i++) {
            System.out.printf("Введите числитель %d дроби: ", i + 1);
            IoUtils.checkNextInt(sc);
            var m = sc.nextInt();
            System.out.printf("Введите знаменатель %d дроби: ", i + 1);
            IoUtils.checkNextInt(sc);
            fractions[i] =  new Fraction(m, sc.nextInt());
        }
        // endregion

        System.out.print("Введённый массив дробей: ");
        for (Fraction f : fractions)
            System.out.print(f + " ");
        sumWithNext(fractions);

        System.out.print("\nОбновлённый массив дробей: ");
        for (Fraction f : fractions)
            System.out.print(f + " ");

    }

    /**
     * Изменяет каждый элемент массива дробей с четным индексом путем добавления следующего за ним элемента
     * @param fractions Массив дробей, который будет изменён
     */
    public static void sumWithNext(Fraction[] fractions) {
        for (int i = 0; i < fractions.length-1; i+=2)
            fractions[i] = fractions[i].sum(fractions[i+1]);
    }
}

