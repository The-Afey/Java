package task2;

import task3.PolynomialFactor;

public class DoubleWrapper implements PolynomialFactor<DoubleWrapper> {
    private final double value;
    public DoubleWrapper(final double value) {
        this.value = value;
    }

    public double getValue() {
        return value;
    }

    public String toString() { return Double.toString(value); }

    @Override
    public DoubleWrapper sum(DoubleWrapper other) {
        return new DoubleWrapper(this.value + other.value);
    }

    @Override
    public DoubleWrapper sub(DoubleWrapper other) {
        return new DoubleWrapper(this.value - other.value);
    }

    @Override
    public DoubleWrapper mul(DoubleWrapper other) {
        return new DoubleWrapper(this.value * other.value);
    }

    @Override
    public DoubleWrapper div(DoubleWrapper other) {
        return new DoubleWrapper(this.value / other.value);
    }
}
