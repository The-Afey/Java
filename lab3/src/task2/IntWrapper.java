package task2;

import task3.PolynomialFactor;

public class IntWrapper implements PolynomialFactor<IntWrapper> {
    private final int value;
    public IntWrapper(final int value) {
        this.value = value;
    }
    public int getValue() {
        return value;
    }
    public String toString() { return Integer.toString(value); }

    @Override
    public IntWrapper sum(IntWrapper other) {
        return new IntWrapper(this.value + other.value);
    }

    @Override
    public IntWrapper sub(IntWrapper other) {
        return new IntWrapper(this.value - other.value);
    }

    @Override
    public IntWrapper mul(IntWrapper other) {
        return new IntWrapper(this.value * other.value);
    }

    @Override
    public IntWrapper div(IntWrapper other) {
        return new IntWrapper(this.value / other.value);
    }

}
