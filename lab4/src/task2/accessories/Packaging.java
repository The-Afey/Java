package task2.accessories;

public class Packaging extends Accessory{
    public enum PackagingType{
        KRAFT,
        FILM,
        BASKET
    }
    private final PackagingType type;
    private final String color;
    public Packaging(PackagingType type, String color, float price) {
        super(price);
        this.type = type;
        this.color = color;
    }

    @Override
    public String toString() {
        return "Packaging{" +
                "type=" + type +
                ", color='" + color + '\'' +
                '}';
    }
}
