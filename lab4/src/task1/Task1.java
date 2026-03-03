package task1;

public class Task1 {
    public static void main(String[] args) {
        var car = new Car("Lada Kalina",
                new Engine("ВАЗ-11194",89, 7, 1390, 127),
                new Wheel[] {
                        new Wheel(175, 70, 14),
                        new Wheel(175, 70, 14),
                        new Wheel(175, 70, 14),
                        new Wheel(175, 70, 14)
                });

        var car2 = new Car("Toyota Corolla",
                new Engine("1ZR-FE", 122, 6.7f, 1598, 153),
                new Wheel[] {
                        new Wheel(205, 55, 16),
                        new Wheel(205, 55, 16),
                        new Wheel(205, 55, 16),
                        new Wheel(205, 55, 16)
                });
        var car3 = new Car("BMW 320i",
                new Engine("N46B20", 150, 7.4f, 1995, 200),
                new Wheel[] {
                        new Wheel(225, 45, 17),
                        new Wheel(225, 45, 17),
                        new Wheel(225, 45, 17),
                        new Wheel(225, 45, 17)
                });
        System.out.println(car3 + "\n");
        car3.drive();
        car3.refuel();
        car3.printModel();
        car3.changeWheel(0, new Wheel(235, 45, 17));
        car3.changeWheel(1, new Wheel(235, 45, 17));
        car3.changeWheel(2, new Wheel(235, 45, 17));
        car3.changeWheel(3, new Wheel(235, 45, 17));
        System.out.println(car3);

        System.out.println(car2 + "\n");
        car2.drive();
        car2.refuel();
        car2.printModel();
        car2.changeWheel(0, new Wheel(215, 50, 16));
        car2.changeWheel(1, new Wheel(215, 50, 16));
        car2.changeWheel(2, new Wheel(215, 50, 16));
        car2.changeWheel(3, new Wheel(215, 50, 16));
        System.out.println(car2);

//        System.out.println(car + "\n");
//        car.drive();
//        car.refuel();
//        car.printModel();
//        car.changeWheel(0, new Wheel(185, 60, 14));
//        car.changeWheel(1, new Wheel(185, 60, 14));
//        car.changeWheel(2, new Wheel(185, 60, 14));
//        car.changeWheel(3, new Wheel(185, 60, 14));
//        System.out.println(car);
    }
}
