package task2.flowers;

import java.time.LocalDate;

public class Rose extends Flower{
    public Rose(LocalDate pluckDate, float stemLength, float price) {
        super("Роза", pluckDate, stemLength, price);
    }
}
