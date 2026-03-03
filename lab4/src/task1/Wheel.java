package task1;

import java.util.Objects;

public class Wheel { // TODO: переписать на record
    private final float width; // Ширина в миллиметрах
    private final float height; // Высота профиля — отношение высоты боковины к ширине
    private final float diameter; // Посадочный диаметр диска в дюймах

    public Wheel(float width, float height, float diameter) {
        this.width = width;
        this.height = height;
        this.diameter = diameter;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Wheel wheel = (Wheel) o;
        return Float.compare(width, wheel.width) == 0
                && Float.compare(height, wheel.height) == 0
                && Float.compare(diameter, wheel.diameter) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(width, height, diameter);
    }

    @Override
    public String toString() {
        return "Wheel{" +
                "width=" + width +
                ", height=" + height +
                ", diameter=" + diameter +
                '}';
    }
}
