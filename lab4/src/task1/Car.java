package task1;

import java.util.Arrays;
import java.util.Objects;

public class Car {
    private final String model;
    private final Engine engine;
    private final Wheel[] wheels;
    public Car(String model, Engine engine, Wheel[] wheels) {
        this.engine = engine;
        this.wheels = wheels;
        this.model = model;
    }

    public void drive(){
        engine.start();
        System.out.println("Едем.");
    }

    public void refuel(){
        System.out.println("Заправились.");
    }

    public void changeWheel(int wheelIndex, Wheel wheel){
        this.wheels[wheelIndex] = wheel;
        System.out.println("Поменяли колесо.");
    }

    public void printModel(){
        System.out.println("Марка автомобиля: " + model);
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return Objects.equals(model, car.model) && Objects.equals(engine, car.engine)
                && Objects.deepEquals(wheels, car.wheels);
    }

    @Override
    public int hashCode() {
        return Objects.hash(model, engine, Arrays.hashCode(wheels));
    }

    @Override
    public String toString() {
        return "Car{" +
                "\nmodel='" + model + '\'' +
                "\nengine=" + engine +
                "\nwheels=" + Arrays.toString(wheels) +
                "\n}";
    }
}
