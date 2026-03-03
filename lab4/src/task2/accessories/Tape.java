package task2.accessories;

public class Tape extends Accessory {
    private final float width;
    private final String color;

    public Tape(float width, String color, float price) {
        super(price);
        this.width = width;
        this.color = color;
    }


    @Override
    public String toString() {
        return "Tape{" +
                "width=" + width +
                ", color='" + color + '\'' +
                '}';
    }
}
