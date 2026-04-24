import car.Car;
import car.factory.CarFactory;
import engine.constants.EngineType;

public class Main {
    public static void main(String[] args) {
        CarFactory factory = new CarFactory();
        EngineType[] types = {EngineType.GAS, EngineType.ELECTRIC, EngineType.HYBRID};

        for (EngineType type : types) {
            System.out.println("--- Testing: " + type + " ---");
            Car car = factory.createCar(type);

            car.start();
            System.out.println("Engine status: " + (car.status ? "start" : "stop"));

            car.accelerate();
            System.out.println("Speed after acceleration: " + car.speed);

            car.brake();
            System.out.println("Speed after braking: " + car.speed);

            car.stop();
            System.out.println("Engine status: " + (car.status ? "start" : "stop"));
        }
    }
}