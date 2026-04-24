package car;

import engine.interfaces.Engine;

public class Car {
    public Engine engine;
    public int speed;
    public boolean status = false;
    private static final int MAX_SPEED = 200;
    private static final int ACCELERATION_UNIT = 20;

    public Car(Engine engine) {
        this.engine = engine;
    }

    public Car start() {
        this.speed = 0;
        this.status = true;
        System.out.println("Engine started.");
        return this;
    }

    public void stop() {
        if (this.speed == 0) {
            this.status = false;
            System.out.println("Engine stopped.");
        } else {
            System.out.println("Can't stop! Speed must be 0 first.");
        }
    }

    public Car accelerate() {
        if (!status) return this;

        for (int i = 0; i < Car.ACCELERATION_UNIT; i++) {
            if (this.speed == Car.MAX_SPEED) {
                break;
            }
            this.speed = this.engine.increaseSpeed(this.speed);
        }
        return this;
    }

    public Car brake() {
        if (!status) return this;

        for (int i = 0; i < Car.ACCELERATION_UNIT; i++) {
            if (this.speed == 0) {
                break;
            }
            this.speed = this.engine.decreaseSpeed(this.speed);
        }
        return this;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }


}
