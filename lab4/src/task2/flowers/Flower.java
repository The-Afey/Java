package task2.flowers;

import java.time.LocalDate;

public abstract class Flower {
    private final String name;
    private final LocalDate pluckDate; // Дата срезание
    private final float stemLength; // длина стебля
    private float price;

    protected Flower(String name, LocalDate pluckDate, float stemLength, float price) {
        this.name = name;
        this.pluckDate = pluckDate;
        this.stemLength = stemLength;
        this.price = price;
    }


    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public float getStemLength() {
        return stemLength;
    }

    public LocalDate getPluckDate() {
        return pluckDate;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Flower{" +
                "name='" + name + '\'' +
                ", pluckDate=" + pluckDate +
                ", stemLength=" + stemLength +
                ", price=" + price +
                '}';
    }
}
