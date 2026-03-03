package task2;

import task2.accessories.Packaging;

import task2.accessories.Tape;
import task2.accessories.Vase;
import task2.flowers.Chrysanthemum;
import task2.flowers.Flower;
import task2.flowers.Pion;
import task2.flowers.Rose;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task2 {
    public static void main(String[] args) {
        var bouquet = new Bouquet(
                new ArrayList<>(Arrays.asList( // ArrayList т.к. нужна мутабельная коллекция
                        new Rose(LocalDate.of(2026, 2, 28), 53, 100),
                        new Rose(LocalDate.of(2026, 2, 27), 50, 100),
                        new Chrysanthemum(LocalDate.of(2026, 2, 25), 45, 70),
                        new Pion(LocalDate.of(2026, 2, 26), 49, 250),
                        new Pion(LocalDate.of(2026, 3, 1), 52, 250)
                )),
                List.of(
                        new Packaging(Packaging.PackagingType.KRAFT, "White", 60),
                        new Tape(20, "розовый", 15),
                        new Vase("стекло", "белый", 400)
                )
        );

        System.out.println("Букет до сортировки:\n" + bouquet);
        bouquet.sortByFreshness();
        System.out.println("Букет после сортировки: " + bouquet);
        System.out.println("Стоимость букета: " + bouquet.getPrice());
        System.out.println("Цветок с длиной стебля от 30 до 40 см: " +
                bouquet.findByStemLength(30, 40).map(Flower::toString)
                .orElse("Такого цветка нет!"));

    var bouquet2 = new Bouquet(
            new ArrayList<>(Arrays.asList(
                    new Rose(LocalDate.of(2026, 3, 2), 60, 120),
                    new Rose(LocalDate.of(2026, 3, 1), 58, 115),
                    new Chrysanthemum(LocalDate.of(2026, 2, 28), 42, 80),
                    new Pion(LocalDate.of(2026, 3, 3), 55, 270),
                    new Chrysanthemum(LocalDate.of(2026, 2, 27), 47, 75)
            )),
            List.of(
                    new Packaging(Packaging.PackagingType.FILM, "Прозрачный", 50),
                    new Tape(25, "сиреневый", 20),
                    new Vase("керамика", "бежевый", 550)
            )
    );

    System.out.println("Букет до сортировки:\n" + bouquet2);
    bouquet2.sortByFreshness();
    System.out.println("Букет после сортировки:\n" + bouquet2);
    System.out.println("Стоимость букета: " + bouquet2.getPrice());
    System.out.println("Цветок с длиной стебля от 50 до 65 см: " +
            bouquet2.findByStemLength(50, 65)
            .map(Flower::toString)
            .orElse("Такого цветка нет!"));

        var bouquet3 = new Bouquet(
                new ArrayList<>(Arrays.asList(
                        new Pion(LocalDate.of(2026, 2, 20), 35, 230),
                        new Pion(LocalDate.of(2026, 2, 22), 38, 240),
                        new Rose(LocalDate.of(2026, 2, 25), 40, 95),
                        new Chrysanthemum(LocalDate.of(2026, 2, 24), 33, 65),
                        new Rose(LocalDate.of(2026, 2, 23), 37, 90)
                )),
                List.of(
                        new Packaging(Packaging.PackagingType.KRAFT, "Коричневый", 70),
                        new Tape(15, "красный", 18),
                        new Vase("пластик", "чёрный", 300)
                )
        );

        System.out.println("Букет до сортировки:\n" + bouquet3);
        bouquet3.sortByFreshness();
        System.out.println("Букет после сортировки:\n" + bouquet3);
        System.out.println("Стоимость букета: " + bouquet3.getPrice());
        System.out.println("Цветок с длиной стебля от 60 до 80 см: " +
                bouquet3.findByStemLength(60, 80)
                .map(Flower::toString)
                .orElse("Такого цветка нет!"));

    }

}
