package task2.accessories;

public abstract class Accessory {
    private float price;
    public float getPrice() {
        return price;
    }

    public Accessory(float price) {
        this.price = price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Accessory{" +
                "price=" + price +
                '}';
    }
}
