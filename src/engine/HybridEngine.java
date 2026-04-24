package engine;

import engine.interfaces.Engine;

public class HybridEngine implements Engine {

    private static final GasEngine GAS = new GasEngine();
    private static final ElectricEngine ELECTRIC = new ElectricEngine();

    @Override
    public int increaseSpeed(int speed) {
        return (speed < 50)
                ? HybridEngine.ELECTRIC.increaseSpeed(speed)
                : HybridEngine.GAS.increaseSpeed(speed);
    }

    @Override
    public int decreaseSpeed(int speed) {
        return (speed < 50)
                ? HybridEngine.ELECTRIC.decreaseSpeed(speed)
                : HybridEngine.GAS.decreaseSpeed(speed);
    }
}
