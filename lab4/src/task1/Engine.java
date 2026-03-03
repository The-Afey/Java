package task1;

import java.util.Objects;

public class Engine { // TODO: переписать на record
    private final String model;
    private final float power;
    private final float fuelConsumption;
    private final float capacity;
    private final float maxTorque;

    public Engine(String model, float power, float fuelConsumption, float capacity,
                  float maxTorque) {
        this.model = model; // Название модели
        this.power = power; // Мощность в лошадиных силах
        this.fuelConsumption = fuelConsumption; // Расход топлива (л/ 100км)
        this.capacity = capacity; // Рабочий объём в см^3
        this.maxTorque = maxTorque; // Максимальный крутящий момент (Н/м)
    }

    public void start(){
        System.out.println("Двигатель запустился.");
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Engine engine = (Engine) o;
        return Float.compare(power, engine.power) == 0 &&
                Float.compare(fuelConsumption, engine.fuelConsumption) == 0 &&
                Float.compare(capacity, engine.capacity) == 0 &&
                Float.compare(maxTorque, engine.maxTorque) == 0 &&
                Objects.equals(model, engine.model);
    }

    @Override
    public int hashCode() {
        return Objects.hash(model, power, fuelConsumption, capacity, maxTorque);
    }

    @Override
    public String toString() {
        return "Engine{" +
                "model='" + model + '\'' +
                ", power=" + power +
                ", fuelConsumption=" + fuelConsumption +
                ", capacity=" + capacity +
                ", maxTorque=" + maxTorque +
                '}';
    }
}
