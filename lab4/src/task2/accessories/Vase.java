package task2.accessories;

public class Vase extends Accessory {
    private final String material;
    private final String color;

    public Vase(String material, String color, float price) {
        super(price);
        this.material = material;
        this.color = color;
    }

    @Override
    public String toString() {
        return "Vase{" +
                "material='" + material + '\'' +
                ", color='" + color + '\'' +
                '}';
    }
}
