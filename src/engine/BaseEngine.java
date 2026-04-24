package engine;

import engine.interfaces.Engine;

public abstract class BaseEngine implements Engine {

    protected static final int ACCELERATOR_UNIT = 1;

    @Override
    public int increaseSpeed(int speed) {
        return speed + ACCELERATOR_UNIT;
    }

    @Override
    public int decreaseSpeed(int speed) {
        return (speed > 0) ? speed - ACCELERATOR_UNIT : 0;
    }
}