package structuralPatterns.bridge;

public abstract class Transmission {
    protected Engine engine; // Мост к реализации

    public Transmission(Engine engine) {
        this.engine = engine;
    }

    public abstract void shiftGear(int gear);
    public abstract void drive();

    public void startCar() {
        engine.start();
        System.out.println("Автомобиль заведен");
    }

    public void stopCar() {
        engine.stop();
        System.out.println("Автомобиль остановлен");
    }
}
