package car.factory;

import car.Car;
import engine.ElectricEngine;
import engine.GasEngine;
import engine.HybridEngine;
import engine.constants.EngineType;
import engine.interfaces.Engine;

public class CarFactory {

    public Car createCar(EngineType type) {
        Engine engine = switch (type) {
            case GAS -> new GasEngine();
            case ELECTRIC -> new ElectricEngine();
            case HYBRID -> new HybridEngine();
            default -> throw new IllegalArgumentException("Unsupported engine type");
        };

        return new Car(engine);
    }
}
