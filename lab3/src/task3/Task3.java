package task3;

import task2.DoubleWrapper;
import task2.Fraction;
import task2.IntWrapper;

import java.util.ArrayList;
import java.util.List;

public class Task3 {
    public static void main(String[] args) {

        var fracPolynomials = List.of(
                new Polynomial<>(List.of(
                        new Fraction(-12, 3))),
                new Polynomial<>(List.of(
                        new Fraction(1, 11),
                        new Fraction(1, 64),
                        new Fraction(6, -5),
                        new Fraction(3, 7))),
                new Polynomial<>(List.of(
                        new Fraction(2, 5),
                        new Fraction(6, 7),
                        new Fraction(0, 9))),
                new Polynomial<>(List.of(
                        new Fraction(1, 2),
                        new Fraction(16, 47))),
                new Polynomial<>(List.of(
                        new Fraction(7, 54),
                        new Fraction(6, 7),
                        new Fraction(-5, 9))),
                new Polynomial<>(List.of(
                        new Fraction(1, 45),
                        new Fraction(1, 11)))
        );

        var intPolynomials = List.of(
                new Polynomial<>(List.of(
                        new IntWrapper(1),
                        new IntWrapper(5),
                        new IntWrapper(2))),
                new Polynomial<>(List.of(
                        new IntWrapper(92),
                        new IntWrapper(1))),
                new Polynomial<>(List.of(
                        new IntWrapper(0),
                        new IntWrapper(4))));

        var doublePolynomials = List.of(
                new Polynomial<>(List.of(
                        new DoubleWrapper(1.5),
                        new DoubleWrapper(5.0),
                        new DoubleWrapper(2.25)
                )),
                new Polynomial<>(List.of(
                        new DoubleWrapper(92.75),
                        new DoubleWrapper(1.1)
                )),
                new Polynomial<>(List.of(
                        new DoubleWrapper(0.0),
                        new DoubleWrapper(4.5)
                ))
        );


        /*ArrayList<Polynomial> fracPolynomials = new ArrayList<>();
        var sc = new Scanner(System.in);
        System.out.print("Введите кол-во полиномов: ");
        IoUtils.checkNextInt(sc);
        var polyCount = sc.nextInt();
        for (var i = 0; i < polyCount; i++){
            System.out.print("Введите степень " + (i+1) + "-го полинома: ");
            IoUtils.checkNextInt(sc);

            var k = sc.nextInt();
            ArrayList<Fraction> factors = new ArrayList<>(k);
            for (int j = 0; j < k; j++) {
                System.out.printf("Введите числитель к-та при x^%d: ", j);
                IoUtils.checkNextInt(sc);
                var m = sc.nextInt();
                System.out.printf("Введите знаменатель к-та при x^%d: ", j);
                IoUtils.checkNextInt(sc);
                factors.add( new Fraction(m, sc.nextInt()));
            }
            fracPolynomials.add(new Polynomial(factors));
        }*/

        System.out.println("Исходные полиномы: ");
        fracPolynomials.forEach(System.out::println);
        System.out.println("\nСумма полиномов: ");
        Polynomial<Fraction> sum = new Polynomial<>();
        for (Polynomial<Fraction> polynomial : fracPolynomials) {
            sum = sum.sum(polynomial);
        }
        System.out.println(sum);

    }
}

